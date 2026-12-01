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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mw5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public ag5 c;
    public boolean d;
    public final /* synthetic */ nw5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw5(nw5 nw5Var, Context context) {
        super(context);
        this.e = nw5Var;
        this.b = new ArrayList();
    }

    public final void a(ag5 ag5Var, boolean z) {
        byte b = 1;
        this.d = true;
        nw5 nw5Var = this.e;
        nw5Var.V1.k(ag5Var.getUid(), ag5Var);
        AnimatorSet animatorSet = nw5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            nw5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            nw5Var.T1 = animatorSet2;
            animatorSet2.addListener(new lw5(this, b));
            nw5Var.T1.setDuration(150L);
            nw5Var.T1.setInterpolator(q53.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(ag5Var, (Property<ag5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ag5Var, (Property<ag5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ag5Var, (Property<ag5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(ag5Var);
    }

    public final void b(ag5 ag5Var) {
        this.d = false;
        nw5 nw5Var = this.e;
        nw5Var.V1.l(ag5Var.getUid());
        ag5Var.setOnClickListener(null);
        AnimatorSet animatorSet = nw5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            nw5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        nw5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, ag5Var, (byte) 27));
        nw5Var.T1.setDuration(150L);
        this.c = ag5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<ag5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<ag5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<ag5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        yc9 L;
        AnimatorSet animatorSet;
        xc xcVar;
        int i3;
        nw5 nw5Var = this.e;
        xc xcVar2 = nw5Var.L1;
        b1a b1aVar = nw5Var.j1;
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
            if (childAt instanceof ag5) {
                xcVar = xcVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = mm9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = mm9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = gl.M(13.0f) + i5;
                if (!this.a) {
                    ag5 ag5Var = this.c;
                    if (childAt == ag5Var) {
                        childAt.setTranslationX(gl.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (ag5Var != null) {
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
                    i5 = mm9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = mm9.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                xcVar = xcVar2;
            }
            i4++;
            xcVar2 = xcVar;
        }
        xc xcVar3 = xcVar2;
        int M5 = gl.M(42.0f) + M3;
        final int M6 = gl.M(42.0f) + M2;
        int min = nw5Var.c2 != null ? nw5Var.W1 ? Math.min(nw5Var.i2, M6) : 0 : m00.d(52.0f, Math.min(nw5Var.i2, M6), 0);
        int i7 = nw5Var.k2;
        int M7 = (nw5Var.c2 != null || nw5Var.V1.m() <= 0) ? 0 : gl.M(56.0f);
        nw5Var.k2 = M7;
        if (min != nw5Var.e2 || i7 != M7) {
            nw5Var.e2 = min;
            if (b1aVar.getAdapter() != null && b1aVar.getAdapter().b() > 0 && (L = b1aVar.L(0)) != null) {
                b1aVar.getAdapter().g(0);
                nw5Var.H1.g1(0, L.a.getTop() - b1aVar.getPaddingTop());
                if (b1aVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new me0(this, (byte) 6));
                    ofFloat.setDuration(b1aVar.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(nw5Var.i2, M6);
        int i8 = nw5Var.a2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new dh4((Object) this, (byte) 17));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > nw5Var.i2) {
                final byte b = 0;
                gl.d3(new Runnable(this) { // from class: kw5
                    public final /* synthetic */ mw5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        mw5 mw5Var = this.b;
                        switch (b2) {
                            case 0:
                                nw5 nw5Var2 = mw5Var.e;
                                nw5Var2.L1.smoothScrollTo(0, i9 - nw5Var2.i2);
                                break;
                            default:
                                nw5 nw5Var3 = mw5Var.e;
                                nw5Var3.L1.smoothScrollTo(0, i9 - nw5Var3.i2);
                                break;
                        }
                    }
                });
            }
        } else if (xcVar3.getMeasuredHeight() + xcVar3.getScrollY() > M6) {
            final byte b2 = 1;
            gl.d3(new Runnable(this) { // from class: kw5
                public final /* synthetic */ mw5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    mw5 mw5Var = this.b;
                    switch (b22) {
                        case 0:
                            nw5 nw5Var2 = mw5Var.e;
                            nw5Var2.L1.smoothScrollTo(0, i9 - nw5Var2.i2);
                            break;
                        default:
                            nw5 nw5Var3 = mw5Var.e;
                            nw5Var3.L1.smoothScrollTo(0, i9 - nw5Var3.i2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = nw5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            nw5Var.T1.addListener(new lw5(this, (byte) 0));
            nw5Var.T1.start();
            this.a = true;
        }
        if (nw5Var.T1 == null) {
            nw5Var.a2 = min2;
            nw5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        b1aVar.setTranslationY(0.0f);
    }
}
