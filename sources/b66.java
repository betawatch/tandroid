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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b66 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public cp5 c;
    public boolean d;
    public final /* synthetic */ c66 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b66(c66 c66Var, Context context) {
        super(context);
        this.e = c66Var;
        this.b = new ArrayList();
    }

    public final void a(cp5 cp5Var, boolean z) {
        byte b = 1;
        this.d = true;
        c66 c66Var = this.e;
        c66Var.Y1.k(cp5Var.getUid(), cp5Var);
        AnimatorSet animatorSet = c66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            c66Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            c66Var.W1 = animatorSet2;
            animatorSet2.addListener(new a66(this, b));
            c66Var.W1.setDuration(150L);
            c66Var.W1.setInterpolator(d93.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(cp5Var, (Property<cp5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(cp5Var, (Property<cp5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(cp5Var, (Property<cp5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(cp5Var);
    }

    public final void b(cp5 cp5Var) {
        this.d = false;
        c66 c66Var = this.e;
        c66Var.Y1.l(cp5Var.getUid());
        cp5Var.setOnClickListener(null);
        AnimatorSet animatorSet = c66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            c66Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        c66Var.W1 = animatorSet2;
        animatorSet2.addListener(new v5((Object) this, (Object) cp5Var, (byte) 29));
        c66Var.W1.setDuration(150L);
        this.c = cp5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<cp5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<cp5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<cp5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        pp9 N;
        AnimatorSet animatorSet;
        le leVar;
        int i3;
        c66 c66Var = this.e;
        le leVar2 = c66Var.O1;
        tda tdaVar = c66Var.m1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - an.M(26.0f);
        int M2 = an.M(10.0f);
        int M3 = an.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof cp5) {
                leVar = leVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = de9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = de9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = an.M(13.0f) + i5;
                if (!this.a) {
                    cp5 cp5Var = this.c;
                    if (childAt == cp5Var) {
                        childAt.setTranslationX(an.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (cp5Var != null) {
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
                    i5 = de9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = de9.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                leVar = leVar2;
            }
            i4++;
            leVar2 = leVar;
        }
        le leVar3 = leVar2;
        int M5 = an.M(42.0f) + M3;
        final int M6 = an.M(42.0f) + M2;
        int min = c66Var.f2 != null ? c66Var.Z1 ? Math.min(c66Var.l2, M6) : 0 : w50.d(52.0f, Math.min(c66Var.l2, M6), 0);
        int i7 = c66Var.n2;
        int M7 = (c66Var.f2 != null || c66Var.Y1.m() <= 0) ? 0 : an.M(56.0f);
        c66Var.n2 = M7;
        if (min != c66Var.h2 || i7 != M7) {
            c66Var.h2 = min;
            if (tdaVar.getAdapter() != null && tdaVar.getAdapter().b() > 0 && (N = tdaVar.N(0)) != null) {
                tdaVar.getAdapter().g(0);
                c66Var.K1.g1(0, N.a.getTop() - tdaVar.getPaddingTop());
                if (tdaVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ug0(this, (byte) 5));
                    ofFloat.setDuration(tdaVar.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(c66Var.l2, M6);
        int i8 = c66Var.d2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new gh4((Object) this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > c66Var.l2) {
                final byte b = 0;
                an.h3(new Runnable(this) { // from class: z56
                    public final /* synthetic */ b66 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        b66 b66Var = this.b;
                        switch (b2) {
                            case 0:
                                c66 c66Var2 = b66Var.e;
                                c66Var2.O1.smoothScrollTo(0, i9 - c66Var2.l2);
                                break;
                            default:
                                c66 c66Var3 = b66Var.e;
                                c66Var3.O1.smoothScrollTo(0, i9 - c66Var3.l2);
                                break;
                        }
                    }
                });
            }
        } else if (leVar3.getMeasuredHeight() + leVar3.getScrollY() > M6) {
            final byte b2 = 1;
            an.h3(new Runnable(this) { // from class: z56
                public final /* synthetic */ b66 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    b66 b66Var = this.b;
                    switch (b22) {
                        case 0:
                            c66 c66Var2 = b66Var.e;
                            c66Var2.O1.smoothScrollTo(0, i9 - c66Var2.l2);
                            break;
                        default:
                            c66 c66Var3 = b66Var.e;
                            c66Var3.O1.smoothScrollTo(0, i9 - c66Var3.l2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = c66Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            c66Var.W1.addListener(new a66(this, (byte) 0));
            c66Var.W1.start();
            this.a = true;
        }
        if (c66Var.W1 == null) {
            c66Var.d2 = min2;
            c66Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        tdaVar.setTranslationY(0.0f);
    }
}
