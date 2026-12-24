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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class j06 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public wj5 c;
    public boolean d;
    public final /* synthetic */ k06 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j06(k06 k06Var, Context context) {
        super(context);
        this.e = k06Var;
        this.b = new ArrayList();
    }

    public final void a(wj5 wj5Var, boolean z) {
        byte b = 1;
        this.d = true;
        k06 k06Var = this.e;
        k06Var.V1.k(wj5Var.getUid(), wj5Var);
        AnimatorSet animatorSet = k06Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            k06Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            k06Var.T1 = animatorSet2;
            animatorSet2.addListener(new i06(this, b));
            k06Var.T1.setDuration(150L);
            k06Var.T1.setInterpolator(a73.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(wj5Var, (Property<wj5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(wj5Var, (Property<wj5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(wj5Var, (Property<wj5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(wj5Var);
    }

    public final void b(wj5 wj5Var) {
        this.d = false;
        k06 k06Var = this.e;
        k06Var.V1.l(wj5Var.getUid());
        wj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = k06Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            k06Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        k06Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5((Object) this, (Object) wj5Var, (byte) 29));
        k06Var.T1.setDuration(150L);
        this.c = wj5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<wj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<wj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<wj5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        cj9 N;
        AnimatorSet animatorSet;
        jd jdVar;
        int i3;
        k06 k06Var = this.e;
        jd jdVar2 = k06Var.L1;
        r6a r6aVar = k06Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - bm.M(26.0f);
        int M2 = bm.M(10.0f);
        int M3 = bm.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof wj5) {
                jdVar = jdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = nu9.w(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = nu9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = bm.M(13.0f) + i5;
                if (!this.a) {
                    wj5 wj5Var = this.c;
                    if (childAt == wj5Var) {
                        childAt.setTranslationX(bm.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (wj5Var != null) {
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
                    i5 = nu9.w(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = nu9.w(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                jdVar = jdVar2;
            }
            i4++;
            jdVar2 = jdVar;
        }
        jd jdVar3 = jdVar2;
        int M5 = bm.M(42.0f) + M3;
        final int M6 = bm.M(42.0f) + M2;
        int min = k06Var.c2 != null ? k06Var.W1 ? Math.min(k06Var.i2, M6) : 0 : o40.d(52.0f, Math.min(k06Var.i2, M6), 0);
        int i7 = k06Var.k2;
        int M7 = (k06Var.c2 != null || k06Var.V1.m() <= 0) ? 0 : bm.M(56.0f);
        k06Var.k2 = M7;
        if (min != k06Var.e2 || i7 != M7) {
            k06Var.e2 = min;
            if (r6aVar.getAdapter() != null && r6aVar.getAdapter().b() > 0 && (N = r6aVar.N(0)) != null) {
                r6aVar.getAdapter().g(0);
                k06Var.H1.g1(0, N.a.getTop() - r6aVar.getPaddingTop());
                if (r6aVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new lf0(this, (byte) 5));
                    ofFloat.setDuration(r6aVar.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(k06Var.i2, M6);
        int i8 = k06Var.a2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new kd4((Object) this, (byte) 23));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > k06Var.i2) {
                final byte b = 0;
                bm.g3(new Runnable(this) { // from class: h06
                    public final /* synthetic */ j06 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        j06 j06Var = this.b;
                        switch (b2) {
                            case 0:
                                k06 k06Var2 = j06Var.e;
                                k06Var2.L1.smoothScrollTo(0, i9 - k06Var2.i2);
                                break;
                            default:
                                k06 k06Var3 = j06Var.e;
                                k06Var3.L1.smoothScrollTo(0, i9 - k06Var3.i2);
                                break;
                        }
                    }
                });
            }
        } else if (jdVar3.getMeasuredHeight() + jdVar3.getScrollY() > M6) {
            final byte b2 = 1;
            bm.g3(new Runnable(this) { // from class: h06
                public final /* synthetic */ j06 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    j06 j06Var = this.b;
                    switch (b22) {
                        case 0:
                            k06 k06Var2 = j06Var.e;
                            k06Var2.L1.smoothScrollTo(0, i9 - k06Var2.i2);
                            break;
                        default:
                            k06 k06Var3 = j06Var.e;
                            k06Var3.L1.smoothScrollTo(0, i9 - k06Var3.i2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = k06Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            k06Var.T1.addListener(new i06(this, (byte) 0));
            k06Var.T1.start();
            this.a = true;
        }
        if (k06Var.T1 == null) {
            k06Var.a2 = min2;
            k06Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        r6aVar.setTranslationY(0.0f);
    }
}
