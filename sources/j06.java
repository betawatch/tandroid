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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j06 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public pj5 c;
    public boolean d;
    public final /* synthetic */ k06 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j06(k06 k06Var, Context context) {
        super(context);
        this.e = k06Var;
        this.b = new ArrayList();
    }

    public final void a(pj5 pj5Var, boolean z) {
        byte b = 1;
        this.d = true;
        k06 k06Var = this.e;
        k06Var.Y1.k(pj5Var.getUid(), pj5Var);
        AnimatorSet animatorSet = k06Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            k06Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            k06Var.W1 = animatorSet2;
            animatorSet2.addListener(new i06(this, b));
            k06Var.W1.setDuration(150L);
            k06Var.W1.setInterpolator(h63.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(pj5Var);
    }

    public final void b(pj5 pj5Var) {
        this.d = false;
        k06 k06Var = this.e;
        k06Var.Y1.l(pj5Var.getUid());
        pj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = k06Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            k06Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        k06Var.W1 = animatorSet2;
        animatorSet2.addListener(new u5((Object) this, (Object) pj5Var, (byte) 29));
        k06Var.W1.setDuration(150L);
        this.c = pj5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<pj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<pj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<pj5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        kg9 N;
        AnimatorSet animatorSet;
        he heVar;
        int i3;
        k06 k06Var = this.e;
        he heVar2 = k06Var.O1;
        sc8 sc8Var = k06Var.m1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - nm.M(26.0f);
        int M2 = nm.M(10.0f);
        int M3 = nm.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof pj5) {
                heVar = heVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = g59.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = g59.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = nm.M(13.0f) + i5;
                if (!this.a) {
                    pj5 pj5Var = this.c;
                    if (childAt == pj5Var) {
                        childAt.setTranslationX(nm.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (pj5Var != null) {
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
                    i5 = g59.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = g59.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                heVar = heVar2;
            }
            i4++;
            heVar2 = heVar;
        }
        he heVar3 = heVar2;
        int M5 = nm.M(42.0f) + M3;
        final int M6 = nm.M(42.0f) + M2;
        int min = k06Var.f2 != null ? k06Var.Z1 ? Math.min(k06Var.l2, M6) : 0 : h50.d(52.0f, Math.min(k06Var.l2, M6), 0);
        int i7 = k06Var.n2;
        int M7 = (k06Var.f2 != null || k06Var.Y1.m() <= 0) ? 0 : nm.M(56.0f);
        k06Var.n2 = M7;
        if (min != k06Var.h2 || i7 != M7) {
            k06Var.h2 = min;
            if (sc8Var.getAdapter() != null && sc8Var.getAdapter().b() > 0 && (N = sc8Var.N(0)) != null) {
                sc8Var.getAdapter().g(0);
                k06Var.K1.g1(0, N.a.getTop() - sc8Var.getPaddingTop());
                if (sc8Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new bg0(this, (byte) 5));
                    ofFloat.setDuration(sc8Var.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(k06Var.l2, M6);
        int i8 = k06Var.d2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new nd4((Object) this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > k06Var.l2) {
                final byte b = 0;
                nm.h3(new Runnable(this) { // from class: h06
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
                                k06Var2.O1.smoothScrollTo(0, i9 - k06Var2.l2);
                                break;
                            default:
                                k06 k06Var3 = j06Var.e;
                                k06Var3.O1.smoothScrollTo(0, i9 - k06Var3.l2);
                                break;
                        }
                    }
                });
            }
        } else if (heVar3.getMeasuredHeight() + heVar3.getScrollY() > M6) {
            final byte b2 = 1;
            nm.h3(new Runnable(this) { // from class: h06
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
                            k06Var2.O1.smoothScrollTo(0, i9 - k06Var2.l2);
                            break;
                        default:
                            k06 k06Var3 = j06Var.e;
                            k06Var3.O1.smoothScrollTo(0, i9 - k06Var3.l2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = k06Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            k06Var.W1.addListener(new i06(this, (byte) 0));
            k06Var.W1.start();
            this.a = true;
        }
        if (k06Var.W1 == null) {
            k06Var.d2 = min2;
            k06Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        sc8Var.setTranslationY(0.0f);
    }
}
