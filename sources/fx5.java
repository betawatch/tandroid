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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fx5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public tg5 c;
    public boolean d;
    public final /* synthetic */ gx5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx5(gx5 gx5Var, Context context) {
        super(context);
        this.e = gx5Var;
        this.b = new ArrayList();
    }

    public final void a(tg5 tg5Var, boolean z) {
        byte b = 1;
        this.d = true;
        gx5 gx5Var = this.e;
        gx5Var.V1.k(tg5Var.getUid(), tg5Var);
        AnimatorSet animatorSet = gx5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            gx5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            gx5Var.T1 = animatorSet2;
            animatorSet2.addListener(new ex5(this, b));
            gx5Var.T1.setDuration(150L);
            gx5Var.T1.setInterpolator(j63.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(tg5Var, (Property<tg5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(tg5Var, (Property<tg5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(tg5Var, (Property<tg5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(tg5Var);
    }

    public final void b(tg5 tg5Var) {
        this.d = false;
        gx5 gx5Var = this.e;
        gx5Var.V1.l(tg5Var.getUid());
        tg5Var.setOnClickListener(null);
        AnimatorSet animatorSet = gx5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            gx5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        gx5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, tg5Var, (byte) 27));
        gx5Var.T1.setDuration(150L);
        this.c = tg5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<tg5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<tg5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<tg5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        od9 L;
        AnimatorSet animatorSet;
        fd fdVar;
        int i3;
        gx5 gx5Var = this.e;
        fd fdVar2 = gx5Var.L1;
        r1a r1aVar = gx5Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - ol.M(26.0f);
        int M2 = ol.M(10.0f);
        int M3 = ol.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof tg5) {
                fdVar = fdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = cn9.w(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = cn9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = ol.M(13.0f) + i5;
                if (!this.a) {
                    tg5 tg5Var = this.c;
                    if (childAt == tg5Var) {
                        childAt.setTranslationX(ol.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (tg5Var != null) {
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
                    i5 = cn9.w(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = cn9.w(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                fdVar = fdVar2;
            }
            i4++;
            fdVar2 = fdVar;
        }
        fd fdVar3 = fdVar2;
        int M5 = ol.M(42.0f) + M3;
        final int M6 = ol.M(42.0f) + M2;
        int min = gx5Var.c2 != null ? gx5Var.W1 ? Math.min(gx5Var.i2, M6) : 0 : z00.d(52.0f, Math.min(gx5Var.i2, M6), 0);
        int i7 = gx5Var.k2;
        int M7 = (gx5Var.c2 != null || gx5Var.V1.m() <= 0) ? 0 : ol.M(56.0f);
        gx5Var.k2 = M7;
        if (min != gx5Var.e2 || i7 != M7) {
            gx5Var.e2 = min;
            if (r1aVar.getAdapter() != null && r1aVar.getAdapter().b() > 0 && (L = r1aVar.L(0)) != null) {
                r1aVar.getAdapter().g(0);
                gx5Var.H1.g1(0, L.a.getTop() - r1aVar.getPaddingTop());
                if (r1aVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ze0(this, (byte) 6));
                    ofFloat.setDuration(r1aVar.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(gx5Var.i2, M6);
        int i8 = gx5Var.a2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new xh4((Object) this, (byte) 17));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > gx5Var.i2) {
                final byte b = 0;
                ol.d3(new Runnable(this) { // from class: dx5
                    public final /* synthetic */ fx5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        fx5 fx5Var = this.b;
                        switch (b2) {
                            case 0:
                                gx5 gx5Var2 = fx5Var.e;
                                gx5Var2.L1.smoothScrollTo(0, i9 - gx5Var2.i2);
                                break;
                            default:
                                gx5 gx5Var3 = fx5Var.e;
                                gx5Var3.L1.smoothScrollTo(0, i9 - gx5Var3.i2);
                                break;
                        }
                    }
                });
            }
        } else if (fdVar3.getMeasuredHeight() + fdVar3.getScrollY() > M6) {
            final byte b2 = 1;
            ol.d3(new Runnable(this) { // from class: dx5
                public final /* synthetic */ fx5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    fx5 fx5Var = this.b;
                    switch (b22) {
                        case 0:
                            gx5 gx5Var2 = fx5Var.e;
                            gx5Var2.L1.smoothScrollTo(0, i9 - gx5Var2.i2);
                            break;
                        default:
                            gx5 gx5Var3 = fx5Var.e;
                            gx5Var3.L1.smoothScrollTo(0, i9 - gx5Var3.i2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = gx5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            gx5Var.T1.addListener(new ex5(this, (byte) 0));
            gx5Var.T1.start();
            this.a = true;
        }
        if (gx5Var.T1 == null) {
            gx5Var.a2 = min2;
            gx5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        r1aVar.setTranslationY(0.0f);
    }
}
