// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nv5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public bf5 c;
    public boolean d;
    public final /* synthetic */ ov5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv5(ov5 ov5Var, Context context) {
        super(context);
        this.e = ov5Var;
        this.b = new ArrayList();
    }

    public final void a(bf5 bf5Var, boolean z) {
        byte b = 1;
        this.d = true;
        ov5 ov5Var = this.e;
        ov5Var.Z1.k(bf5Var.getUid(), bf5Var);
        AnimatorSet animatorSet = ov5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ov5Var.X1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            ov5Var.X1 = animatorSet2;
            animatorSet2.addListener(new mv5(this, b));
            ov5Var.X1.setDuration(150L);
            ov5Var.X1.setInterpolator(v43.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(bf5Var, (Property<bf5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(bf5Var, (Property<bf5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(bf5Var, (Property<bf5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(bf5Var);
    }

    public final void b(bf5 bf5Var) {
        this.d = false;
        ov5 ov5Var = this.e;
        ov5Var.Z1.l(bf5Var.getUid());
        bf5Var.setOnClickListener(null);
        AnimatorSet animatorSet = ov5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ov5Var.X1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ov5Var.X1 = animatorSet2;
        animatorSet2.addListener(new v5(this, bf5Var, (byte) 27));
        ov5Var.X1.setDuration(150L);
        this.c = bf5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<bf5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<bf5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<bf5, Float>) View.ALPHA, 1.0f, 0.0f));
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        ub9 L;
        AnimatorSet animatorSet;
        yc ycVar;
        int i3;
        ov5 ov5Var = this.e;
        yc ycVar2 = ov5Var.P1;
        yz9 yz9Var = ov5Var.n1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - hl.M(26.0f);
        int M2 = hl.M(10.0f);
        int M3 = hl.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof bf5) {
                ycVar = ycVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = jl9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = jl9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = hl.M(13.0f) + i5;
                if (!this.a) {
                    bf5 bf5Var = this.c;
                    if (childAt == bf5Var) {
                        childAt.setTranslationX(hl.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (bf5Var != null) {
                        float f = M4;
                        if (childAt.getTranslationX() != f) {
                            i3 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.TRANSLATION_X, f));
                        } else {
                            i3 = 1;
                        }
                        float f2 = M2;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i3];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.TRANSLATION_Y, fArr));
                        }
                    } else {
                        childAt.setTranslationX(M4);
                        childAt.setTranslationY(M2);
                    }
                }
                if (childAt != this.c) {
                    i5 = jl9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = jl9.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                ycVar = ycVar2;
            }
            i4++;
            ycVar2 = ycVar;
        }
        yc ycVar3 = ycVar2;
        int M5 = hl.M(42.0f) + M3;
        final int M6 = hl.M(42.0f) + M2;
        int min = ov5Var.g2 != null ? ov5Var.a2 ? Math.min(ov5Var.m2, M6) : 0 : b00.d(52.0f, Math.min(ov5Var.m2, M6), 0);
        int i7 = ov5Var.o2;
        int M7 = (ov5Var.g2 != null || ov5Var.Z1.m() <= 0) ? 0 : hl.M(56.0f);
        ov5Var.o2 = M7;
        if (min != ov5Var.i2 || i7 != M7) {
            ov5Var.i2 = min;
            if (yz9Var.getAdapter() != null && yz9Var.getAdapter().b() > 0 && (L = yz9Var.L(0)) != null) {
                yz9Var.getAdapter().g(0);
                ov5Var.L1.g1(0, L.a.getTop() - yz9Var.getPaddingTop());
                if (yz9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ce0(this, (byte) 6));
                    ofFloat.setDuration(yz9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(ov5Var.m2, M6);
        int i8 = ov5Var.e2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new gi4((Object) this, (byte) 14));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > ov5Var.m2) {
                final byte b = 0;
                hl.d3(new Runnable(this) { // from class: lv5
                    public final /* synthetic */ nv5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        nv5 nv5Var = this.b;
                        switch (b2) {
                            case 0:
                                ov5 ov5Var2 = nv5Var.e;
                                ov5Var2.P1.smoothScrollTo(0, i9 - ov5Var2.m2);
                                break;
                            default:
                                ov5 ov5Var3 = nv5Var.e;
                                ov5Var3.P1.smoothScrollTo(0, i9 - ov5Var3.m2);
                                break;
                        }
                    }
                });
            }
        } else if (ycVar3.getMeasuredHeight() + ycVar3.getScrollY() > M6) {
            final byte b2 = 1;
            hl.d3(new Runnable(this) { // from class: lv5
                public final /* synthetic */ nv5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    nv5 nv5Var = this.b;
                    switch (b22) {
                        case 0:
                            ov5 ov5Var2 = nv5Var.e;
                            ov5Var2.P1.smoothScrollTo(0, i9 - ov5Var2.m2);
                            break;
                        default:
                            ov5 ov5Var3 = nv5Var.e;
                            ov5Var3.P1.smoothScrollTo(0, i9 - ov5Var3.m2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = ov5Var.X1) != null) {
            animatorSet.playTogether(arrayList);
            ov5Var.X1.addListener(new mv5(this, (byte) 0));
            ov5Var.X1.start();
            this.a = true;
        }
        if (ov5Var.X1 == null) {
            ov5Var.e2 = min2;
            ov5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        yz9Var.setTranslationY(0.0f);
    }
}
