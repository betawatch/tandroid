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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ku5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public xd5 c;
    public boolean d;
    public final /* synthetic */ lu5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku5(lu5 lu5Var, Context context) {
        super(context);
        this.e = lu5Var;
        this.b = new ArrayList();
    }

    public final void a(xd5 xd5Var, boolean z) {
        byte b = 1;
        this.d = true;
        lu5 lu5Var = this.e;
        lu5Var.Z1.k(xd5Var.getUid(), xd5Var);
        AnimatorSet animatorSet = lu5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            lu5Var.X1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            lu5Var.X1 = animatorSet2;
            animatorSet2.addListener(new ju5(this, b));
            lu5Var.X1.setDuration(150L);
            lu5Var.X1.setInterpolator(t43.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(xd5Var, (Property<xd5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(xd5Var, (Property<xd5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(xd5Var, (Property<xd5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(xd5Var);
    }

    public final void b(xd5 xd5Var) {
        this.d = false;
        lu5 lu5Var = this.e;
        lu5Var.Z1.l(xd5Var.getUid());
        xd5Var.setOnClickListener(null);
        AnimatorSet animatorSet = lu5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            lu5Var.X1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        lu5Var.X1 = animatorSet2;
        animatorSet2.addListener(new v5(this, xd5Var, (byte) 27));
        lu5Var.X1.setDuration(150L);
        this.c = xd5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<xd5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<xd5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<xd5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        na9 L;
        AnimatorSet animatorSet;
        xc xcVar;
        int i3;
        lu5 lu5Var = this.e;
        xc xcVar2 = lu5Var.P1;
        ry9 ry9Var = lu5Var.n1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - gl.M(26.0f);
        int M2 = gl.M(10.0f);
        int M3 = gl.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof xd5) {
                xcVar = xcVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = ck9.w(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = ck9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = gl.M(13.0f) + i5;
                if (!this.a) {
                    xd5 xd5Var = this.c;
                    if (childAt == xd5Var) {
                        childAt.setTranslationX(gl.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (xd5Var != null) {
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
                    i5 = ck9.w(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = ck9.w(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                xcVar = xcVar2;
            }
            i4++;
            xcVar2 = xcVar;
        }
        xc xcVar3 = xcVar2;
        int M5 = gl.M(42.0f) + M3;
        final int M6 = gl.M(42.0f) + M2;
        int min = lu5Var.g2 != null ? lu5Var.a2 ? Math.min(lu5Var.m2, M6) : 0 : b00.d(52.0f, Math.min(lu5Var.m2, M6), 0);
        int i7 = lu5Var.o2;
        int M7 = (lu5Var.g2 != null || lu5Var.Z1.m() <= 0) ? 0 : gl.M(56.0f);
        lu5Var.o2 = M7;
        if (min != lu5Var.i2 || i7 != M7) {
            lu5Var.i2 = min;
            if (ry9Var.getAdapter() != null && ry9Var.getAdapter().b() > 0 && (L = ry9Var.L(0)) != null) {
                ry9Var.getAdapter().g(0);
                lu5Var.L1.g1(0, L.a.getTop() - ry9Var.getPaddingTop());
                if (ry9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ce0(this, (byte) 6));
                    ofFloat.setDuration(ry9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(lu5Var.m2, M6);
        int i8 = lu5Var.e2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new zh4((Object) this, (byte) 14));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > lu5Var.m2) {
                final byte b = 0;
                gl.d3(new Runnable(this) { // from class: iu5
                    public final /* synthetic */ ku5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        ku5 ku5Var = this.b;
                        switch (b2) {
                            case 0:
                                lu5 lu5Var2 = ku5Var.e;
                                lu5Var2.P1.smoothScrollTo(0, i9 - lu5Var2.m2);
                                break;
                            default:
                                lu5 lu5Var3 = ku5Var.e;
                                lu5Var3.P1.smoothScrollTo(0, i9 - lu5Var3.m2);
                                break;
                        }
                    }
                });
            }
        } else if (xcVar3.getMeasuredHeight() + xcVar3.getScrollY() > M6) {
            final byte b2 = 1;
            gl.d3(new Runnable(this) { // from class: iu5
                public final /* synthetic */ ku5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    ku5 ku5Var = this.b;
                    switch (b22) {
                        case 0:
                            lu5 lu5Var2 = ku5Var.e;
                            lu5Var2.P1.smoothScrollTo(0, i9 - lu5Var2.m2);
                            break;
                        default:
                            lu5 lu5Var3 = ku5Var.e;
                            lu5Var3.P1.smoothScrollTo(0, i9 - lu5Var3.m2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = lu5Var.X1) != null) {
            animatorSet.playTogether(arrayList);
            lu5Var.X1.addListener(new ju5(this, (byte) 0));
            lu5Var.X1.start();
            this.a = true;
        }
        if (lu5Var.X1 == null) {
            lu5Var.e2 = min2;
            lu5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        ry9Var.setTranslationY(0.0f);
    }
}
