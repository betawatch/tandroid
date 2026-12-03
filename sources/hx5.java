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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hx5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public vg5 c;
    public boolean d;
    public final /* synthetic */ ix5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx5(ix5 ix5Var, Context context) {
        super(context);
        this.e = ix5Var;
        this.b = new ArrayList();
    }

    public final void a(vg5 vg5Var, boolean z) {
        byte b = 1;
        this.d = true;
        ix5 ix5Var = this.e;
        ix5Var.V1.k(vg5Var.getUid(), vg5Var);
        AnimatorSet animatorSet = ix5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ix5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            ix5Var.T1 = animatorSet2;
            animatorSet2.addListener(new gx5(this, b));
            ix5Var.T1.setDuration(150L);
            ix5Var.T1.setInterpolator(k63.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(vg5Var);
    }

    public final void b(vg5 vg5Var) {
        this.d = false;
        ix5 ix5Var = this.e;
        ix5Var.V1.l(vg5Var.getUid());
        vg5Var.setOnClickListener(null);
        AnimatorSet animatorSet = ix5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ix5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ix5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, vg5Var, (byte) 27));
        ix5Var.T1.setDuration(150L);
        this.c = vg5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<vg5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<vg5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<vg5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        pd9 L;
        AnimatorSet animatorSet;
        gd gdVar;
        int i3;
        ix5 ix5Var = this.e;
        gd gdVar2 = ix5Var.L1;
        s1a s1aVar = ix5Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - pl.M(26.0f);
        int M2 = pl.M(10.0f);
        int M3 = pl.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof vg5) {
                gdVar = gdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = ep9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = ep9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = pl.M(13.0f) + i5;
                if (!this.a) {
                    vg5 vg5Var = this.c;
                    if (childAt == vg5Var) {
                        childAt.setTranslationX(pl.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (vg5Var != null) {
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
                    i5 = ep9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = ep9.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                gdVar = gdVar2;
            }
            i4++;
            gdVar2 = gdVar;
        }
        gd gdVar3 = gdVar2;
        int M5 = pl.M(42.0f) + M3;
        final int M6 = pl.M(42.0f) + M2;
        int min = ix5Var.c2 != null ? ix5Var.W1 ? Math.min(ix5Var.i2, M6) : 0 : a10.d(52.0f, Math.min(ix5Var.i2, M6), 0);
        int i7 = ix5Var.k2;
        int M7 = (ix5Var.c2 != null || ix5Var.V1.m() <= 0) ? 0 : pl.M(56.0f);
        ix5Var.k2 = M7;
        if (min != ix5Var.e2 || i7 != M7) {
            ix5Var.e2 = min;
            if (s1aVar.getAdapter() != null && s1aVar.getAdapter().b() > 0 && (L = s1aVar.L(0)) != null) {
                s1aVar.getAdapter().g(0);
                ix5Var.H1.g1(0, L.a.getTop() - s1aVar.getPaddingTop());
                if (s1aVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new af0(this, (byte) 6));
                    ofFloat.setDuration(s1aVar.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(ix5Var.i2, M6);
        int i8 = ix5Var.a2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new yh4((Object) this, (byte) 17));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > ix5Var.i2) {
                final byte b = 0;
                pl.e3(new Runnable(this) { // from class: fx5
                    public final /* synthetic */ hx5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        hx5 hx5Var = this.b;
                        switch (b2) {
                            case 0:
                                ix5 ix5Var2 = hx5Var.e;
                                ix5Var2.L1.smoothScrollTo(0, i9 - ix5Var2.i2);
                                break;
                            default:
                                ix5 ix5Var3 = hx5Var.e;
                                ix5Var3.L1.smoothScrollTo(0, i9 - ix5Var3.i2);
                                break;
                        }
                    }
                });
            }
        } else if (gdVar3.getMeasuredHeight() + gdVar3.getScrollY() > M6) {
            final byte b2 = 1;
            pl.e3(new Runnable(this) { // from class: fx5
                public final /* synthetic */ hx5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    hx5 hx5Var = this.b;
                    switch (b22) {
                        case 0:
                            ix5 ix5Var2 = hx5Var.e;
                            ix5Var2.L1.smoothScrollTo(0, i9 - ix5Var2.i2);
                            break;
                        default:
                            ix5 ix5Var3 = hx5Var.e;
                            ix5Var3.L1.smoothScrollTo(0, i9 - ix5Var3.i2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = ix5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            ix5Var.T1.addListener(new gx5(this, (byte) 0));
            ix5Var.T1.start();
            this.a = true;
        }
        if (ix5Var.T1 == null) {
            ix5Var.a2 = min2;
            ix5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        s1aVar.setTranslationY(0.0f);
    }
}
