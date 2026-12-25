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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g66 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public hp5 c;
    public boolean d;
    public final /* synthetic */ h66 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g66(h66 h66Var, Context context) {
        super(context);
        this.e = h66Var;
        this.b = new ArrayList();
    }

    public final void a(hp5 hp5Var, boolean z) {
        byte b = 1;
        this.d = true;
        h66 h66Var = this.e;
        h66Var.Y1.k(hp5Var.getUid(), hp5Var);
        AnimatorSet animatorSet = h66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            h66Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            h66Var.W1 = animatorSet2;
            animatorSet2.addListener(new f66(this, b));
            h66Var.W1.setDuration(150L);
            h66Var.W1.setInterpolator(k93.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(hp5Var, (Property<hp5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(hp5Var, (Property<hp5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(hp5Var, (Property<hp5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(hp5Var);
    }

    public final void b(hp5 hp5Var) {
        this.d = false;
        h66 h66Var = this.e;
        h66Var.Y1.l(hp5Var.getUid());
        hp5Var.setOnClickListener(null);
        AnimatorSet animatorSet = h66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            h66Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        h66Var.W1 = animatorSet2;
        animatorSet2.addListener(new v5((Object) this, (Object) hp5Var, (byte) 29));
        h66Var.W1.setDuration(150L);
        this.c = hp5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<hp5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<hp5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<hp5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        vo9 N;
        AnimatorSet animatorSet;
        le leVar;
        int i3;
        h66 h66Var = this.e;
        le leVar2 = h66Var.O1;
        bda bdaVar = h66Var.m1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - cn.M(26.0f);
        int M2 = cn.M(10.0f);
        int M3 = cn.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof hp5) {
                leVar = leVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = hd9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = hd9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = cn.M(13.0f) + i5;
                if (!this.a) {
                    hp5 hp5Var = this.c;
                    if (childAt == hp5Var) {
                        childAt.setTranslationX(cn.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (hp5Var != null) {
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
                    i5 = hd9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = hd9.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                leVar = leVar2;
            }
            i4++;
            leVar2 = leVar;
        }
        le leVar3 = leVar2;
        int M5 = cn.M(42.0f) + M3;
        final int M6 = cn.M(42.0f) + M2;
        int min = h66Var.f2 != null ? h66Var.Z1 ? Math.min(h66Var.l2, M6) : 0 : y50.d(52.0f, Math.min(h66Var.l2, M6), 0);
        int i7 = h66Var.n2;
        int M7 = (h66Var.f2 != null || h66Var.Y1.m() <= 0) ? 0 : cn.M(56.0f);
        h66Var.n2 = M7;
        if (min != h66Var.h2 || i7 != M7) {
            h66Var.h2 = min;
            if (bdaVar.getAdapter() != null && bdaVar.getAdapter().b() > 0 && (N = bdaVar.N(0)) != null) {
                bdaVar.getAdapter().g(0);
                h66Var.K1.g1(0, N.a.getTop() - bdaVar.getPaddingTop());
                if (bdaVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new xg0(this, (byte) 5));
                    ofFloat.setDuration(bdaVar.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(h66Var.l2, M6);
        int i8 = h66Var.d2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new lh4((Object) this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > h66Var.l2) {
                final byte b = 0;
                cn.g3(new Runnable(this) { // from class: e66
                    public final /* synthetic */ g66 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        g66 g66Var = this.b;
                        switch (b2) {
                            case 0:
                                h66 h66Var2 = g66Var.e;
                                h66Var2.O1.smoothScrollTo(0, i9 - h66Var2.l2);
                                break;
                            default:
                                h66 h66Var3 = g66Var.e;
                                h66Var3.O1.smoothScrollTo(0, i9 - h66Var3.l2);
                                break;
                        }
                    }
                });
            }
        } else if (leVar3.getMeasuredHeight() + leVar3.getScrollY() > M6) {
            final byte b2 = 1;
            cn.g3(new Runnable(this) { // from class: e66
                public final /* synthetic */ g66 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    g66 g66Var = this.b;
                    switch (b22) {
                        case 0:
                            h66 h66Var2 = g66Var.e;
                            h66Var2.O1.smoothScrollTo(0, i9 - h66Var2.l2);
                            break;
                        default:
                            h66 h66Var3 = g66Var.e;
                            h66Var3.O1.smoothScrollTo(0, i9 - h66Var3.l2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = h66Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            h66Var.W1.addListener(new f66(this, (byte) 0));
            h66Var.W1.start();
            this.a = true;
        }
        if (h66Var.W1 == null) {
            h66Var.d2 = min2;
            h66Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        bdaVar.setTranslationY(0.0f);
    }
}
