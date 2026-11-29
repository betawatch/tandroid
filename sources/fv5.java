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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fv5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public te5 c;
    public boolean d;
    public final /* synthetic */ gv5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv5(gv5 gv5Var, Context context) {
        super(context);
        this.e = gv5Var;
        this.b = new ArrayList();
    }

    public final void a(te5 te5Var, boolean z) {
        byte b = 1;
        this.d = true;
        gv5 gv5Var = this.e;
        gv5Var.Z1.k(te5Var.getUid(), te5Var);
        AnimatorSet animatorSet = gv5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            gv5Var.X1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            gv5Var.X1 = animatorSet2;
            animatorSet2.addListener(new ev5(this, b));
            gv5Var.X1.setDuration(150L);
            gv5Var.X1.setInterpolator(r53.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(te5Var, (Property<te5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(te5Var, (Property<te5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(te5Var, (Property<te5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(te5Var);
    }

    public final void b(te5 te5Var) {
        this.d = false;
        gv5 gv5Var = this.e;
        gv5Var.Z1.l(te5Var.getUid());
        te5Var.setOnClickListener(null);
        AnimatorSet animatorSet = gv5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            gv5Var.X1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        gv5Var.X1 = animatorSet2;
        animatorSet2.addListener(new v5(this, te5Var, (byte) 27));
        gv5Var.X1.setDuration(150L);
        this.c = te5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<te5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<te5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<te5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        xa9 L;
        AnimatorSet animatorSet;
        yd ydVar;
        int i3;
        gv5 gv5Var = this.e;
        yd ydVar2 = gv5Var.P1;
        az9 az9Var = gv5Var.n1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int L2 = size - hm.L(26.0f);
        int L3 = hm.L(10.0f);
        int L4 = hm.L(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof te5) {
                ydVar = ydVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > L2) {
                    L3 = mk9.w(8.0f, childAt.getMeasuredHeight(), L3);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > L2) {
                    L4 = mk9.w(8.0f, childAt.getMeasuredHeight(), L4);
                    i6 = 0;
                }
                int L5 = hm.L(13.0f) + i5;
                if (!this.a) {
                    te5 te5Var = this.c;
                    if (childAt == te5Var) {
                        childAt.setTranslationX(hm.L(13.0f) + i6);
                        childAt.setTranslationY(L4);
                    } else if (te5Var != null) {
                        float f = L5;
                        if (childAt.getTranslationX() != f) {
                            i3 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.TRANSLATION_X, f));
                        } else {
                            i3 = 1;
                        }
                        float f2 = L3;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i3];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.TRANSLATION_Y, fArr));
                        }
                    } else {
                        childAt.setTranslationX(L5);
                        childAt.setTranslationY(L3);
                    }
                }
                if (childAt != this.c) {
                    i5 = mk9.w(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = mk9.w(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                ydVar = ydVar2;
            }
            i4++;
            ydVar2 = ydVar;
        }
        yd ydVar3 = ydVar2;
        int L6 = hm.L(42.0f) + L4;
        final int L7 = hm.L(42.0f) + L3;
        int min = gv5Var.g2 != null ? gv5Var.a2 ? Math.min(gv5Var.m2, L7) : 0 : b10.d(52.0f, Math.min(gv5Var.m2, L7), 0);
        int i7 = gv5Var.o2;
        int L8 = (gv5Var.g2 != null || gv5Var.Z1.m() <= 0) ? 0 : hm.L(56.0f);
        gv5Var.o2 = L8;
        if (min != gv5Var.i2 || i7 != L8) {
            gv5Var.i2 = min;
            if (az9Var.getAdapter() != null && az9Var.getAdapter().b() > 0 && (L = az9Var.L(0)) != null) {
                az9Var.getAdapter().g(0);
                gv5Var.L1.g1(0, L.a.getTop() - az9Var.getPaddingTop());
                if (az9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new cf0(this, (byte) 6));
                    ofFloat.setDuration(az9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(gv5Var.m2, L7);
        int i8 = gv5Var.e2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new ah4(this, (byte) 15));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (L7 > gv5Var.m2) {
                final byte b = 0;
                hm.c3(new Runnable(this) { // from class: dv5
                    public final /* synthetic */ fv5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = L7;
                        fv5 fv5Var = this.b;
                        switch (b2) {
                            case 0:
                                gv5 gv5Var2 = fv5Var.e;
                                gv5Var2.P1.smoothScrollTo(0, i9 - gv5Var2.m2);
                                break;
                            default:
                                gv5 gv5Var3 = fv5Var.e;
                                gv5Var3.P1.smoothScrollTo(0, i9 - gv5Var3.m2);
                                break;
                        }
                    }
                });
            }
        } else if (ydVar3.getMeasuredHeight() + ydVar3.getScrollY() > L7) {
            final byte b2 = 1;
            hm.c3(new Runnable(this) { // from class: dv5
                public final /* synthetic */ fv5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = L7;
                    fv5 fv5Var = this.b;
                    switch (b22) {
                        case 0:
                            gv5 gv5Var2 = fv5Var.e;
                            gv5Var2.P1.smoothScrollTo(0, i9 - gv5Var2.m2);
                            break;
                        default:
                            gv5 gv5Var3 = fv5Var.e;
                            gv5Var3.P1.smoothScrollTo(0, i9 - gv5Var3.m2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = gv5Var.X1) != null) {
            animatorSet.playTogether(arrayList);
            gv5Var.X1.addListener(new ev5(this, (byte) 0));
            gv5Var.X1.start();
            this.a = true;
        }
        if (gv5Var.X1 == null) {
            gv5Var.e2 = min2;
            gv5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(L7, L6));
        az9Var.setTranslationY(0.0f);
    }
}
