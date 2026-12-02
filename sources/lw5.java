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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class lw5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public zf5 c;
    public boolean d;
    public final /* synthetic */ mw5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw5(mw5 mw5Var, Context context) {
        super(context);
        this.e = mw5Var;
        this.b = new ArrayList();
    }

    public final void a(zf5 zf5Var, boolean z) {
        byte b = 1;
        this.d = true;
        mw5 mw5Var = this.e;
        mw5Var.V1.k(zf5Var.getUid(), zf5Var);
        AnimatorSet animatorSet = mw5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            mw5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            mw5Var.T1 = animatorSet2;
            animatorSet2.addListener(new kw5(this, b));
            mw5Var.T1.setDuration(150L);
            mw5Var.T1.setInterpolator(q53.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(zf5Var, (Property<zf5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(zf5Var, (Property<zf5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(zf5Var, (Property<zf5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(zf5Var);
    }

    public final void b(zf5 zf5Var) {
        this.d = false;
        mw5 mw5Var = this.e;
        mw5Var.V1.l(zf5Var.getUid());
        zf5Var.setOnClickListener(null);
        AnimatorSet animatorSet = mw5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            mw5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        mw5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, zf5Var, (byte) 27));
        mw5Var.T1.setDuration(150L);
        this.c = zf5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<zf5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<zf5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<zf5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        zc9 L;
        AnimatorSet animatorSet;
        xc xcVar;
        int i3;
        mw5 mw5Var = this.e;
        xc xcVar2 = mw5Var.L1;
        c1a c1aVar = mw5Var.j1;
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
            if (childAt instanceof zf5) {
                xcVar = xcVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = nm9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = nm9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = gl.M(13.0f) + i5;
                if (!this.a) {
                    zf5 zf5Var = this.c;
                    if (childAt == zf5Var) {
                        childAt.setTranslationX(gl.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (zf5Var != null) {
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
                    i5 = nm9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = nm9.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                xcVar = xcVar2;
            }
            i4++;
            xcVar2 = xcVar;
        }
        xc xcVar3 = xcVar2;
        int M5 = gl.M(42.0f) + M3;
        final int M6 = gl.M(42.0f) + M2;
        int min = mw5Var.c2 != null ? mw5Var.W1 ? Math.min(mw5Var.i2, M6) : 0 : m00.d(52.0f, Math.min(mw5Var.i2, M6), 0);
        int i7 = mw5Var.k2;
        int M7 = (mw5Var.c2 != null || mw5Var.V1.m() <= 0) ? 0 : gl.M(56.0f);
        mw5Var.k2 = M7;
        if (min != mw5Var.e2 || i7 != M7) {
            mw5Var.e2 = min;
            if (c1aVar.getAdapter() != null && c1aVar.getAdapter().b() > 0 && (L = c1aVar.L(0)) != null) {
                c1aVar.getAdapter().g(0);
                mw5Var.H1.g1(0, L.a.getTop() - c1aVar.getPaddingTop());
                if (c1aVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new me0(this, (byte) 6));
                    ofFloat.setDuration(c1aVar.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(mw5Var.i2, M6);
        int i8 = mw5Var.a2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new ch4((Object) this, (byte) 17));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > mw5Var.i2) {
                final byte b = 0;
                gl.d3(new Runnable(this) { // from class: jw5
                    public final /* synthetic */ lw5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        lw5 lw5Var = this.b;
                        switch (b2) {
                            case 0:
                                mw5 mw5Var2 = lw5Var.e;
                                mw5Var2.L1.smoothScrollTo(0, i9 - mw5Var2.i2);
                                break;
                            default:
                                mw5 mw5Var3 = lw5Var.e;
                                mw5Var3.L1.smoothScrollTo(0, i9 - mw5Var3.i2);
                                break;
                        }
                    }
                });
            }
        } else if (xcVar3.getMeasuredHeight() + xcVar3.getScrollY() > M6) {
            final byte b2 = 1;
            gl.d3(new Runnable(this) { // from class: jw5
                public final /* synthetic */ lw5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    lw5 lw5Var = this.b;
                    switch (b22) {
                        case 0:
                            mw5 mw5Var2 = lw5Var.e;
                            mw5Var2.L1.smoothScrollTo(0, i9 - mw5Var2.i2);
                            break;
                        default:
                            mw5 mw5Var3 = lw5Var.e;
                            mw5Var3.L1.smoothScrollTo(0, i9 - mw5Var3.i2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = mw5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            mw5Var.T1.addListener(new kw5(this, (byte) 0));
            mw5Var.T1.start();
            this.a = true;
        }
        if (mw5Var.T1 == null) {
            mw5Var.a2 = min2;
            mw5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        c1aVar.setTranslationY(0.0f);
    }
}
