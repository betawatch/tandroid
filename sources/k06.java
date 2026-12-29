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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k06 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public rj5 c;
    public boolean d;
    public final /* synthetic */ l06 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k06(l06 l06Var, Context context) {
        super(context);
        this.e = l06Var;
        this.b = new ArrayList();
    }

    public final void a(rj5 rj5Var, boolean z) {
        byte b = 1;
        this.d = true;
        l06 l06Var = this.e;
        l06Var.Y1.k(rj5Var.getUid(), rj5Var);
        AnimatorSet animatorSet = l06Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            l06Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            l06Var.W1 = animatorSet2;
            animatorSet2.addListener(new j06(this, b));
            l06Var.W1.setDuration(150L);
            l06Var.W1.setInterpolator(i63.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(rj5Var);
    }

    public final void b(rj5 rj5Var) {
        this.d = false;
        l06 l06Var = this.e;
        l06Var.Y1.l(rj5Var.getUid());
        rj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = l06Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            l06Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        l06Var.W1 = animatorSet2;
        animatorSet2.addListener(new u5((Object) this, (Object) rj5Var, (byte) 29));
        l06Var.W1.setDuration(150L);
        this.c = rj5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<rj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<rj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<rj5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        ci9 N;
        AnimatorSet animatorSet;
        he heVar;
        int i3;
        l06 l06Var = this.e;
        he heVar2 = l06Var.O1;
        le8 le8Var = l06Var.m1;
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
            if (childAt instanceof rj5) {
                heVar = heVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = y69.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = y69.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = nm.M(13.0f) + i5;
                if (!this.a) {
                    rj5 rj5Var = this.c;
                    if (childAt == rj5Var) {
                        childAt.setTranslationX(nm.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (rj5Var != null) {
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
                    i5 = y69.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = y69.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                heVar = heVar2;
            }
            i4++;
            heVar2 = heVar;
        }
        he heVar3 = heVar2;
        int M5 = nm.M(42.0f) + M3;
        final int M6 = nm.M(42.0f) + M2;
        int min = l06Var.f2 != null ? l06Var.Z1 ? Math.min(l06Var.l2, M6) : 0 : h50.d(52.0f, Math.min(l06Var.l2, M6), 0);
        int i7 = l06Var.n2;
        int M7 = (l06Var.f2 != null || l06Var.Y1.m() <= 0) ? 0 : nm.M(56.0f);
        l06Var.n2 = M7;
        if (min != l06Var.h2 || i7 != M7) {
            l06Var.h2 = min;
            if (le8Var.getAdapter() != null && le8Var.getAdapter().b() > 0 && (N = le8Var.N(0)) != null) {
                le8Var.getAdapter().g(0);
                l06Var.K1.g1(0, N.a.getTop() - le8Var.getPaddingTop());
                if (le8Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new bg0(this, (byte) 5));
                    ofFloat.setDuration(le8Var.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(l06Var.l2, M6);
        int i8 = l06Var.d2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new od4((Object) this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > l06Var.l2) {
                final byte b = 0;
                nm.h3(new Runnable(this) { // from class: i06
                    public final /* synthetic */ k06 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        k06 k06Var = this.b;
                        switch (b2) {
                            case 0:
                                l06 l06Var2 = k06Var.e;
                                l06Var2.O1.smoothScrollTo(0, i9 - l06Var2.l2);
                                break;
                            default:
                                l06 l06Var3 = k06Var.e;
                                l06Var3.O1.smoothScrollTo(0, i9 - l06Var3.l2);
                                break;
                        }
                    }
                });
            }
        } else if (heVar3.getMeasuredHeight() + heVar3.getScrollY() > M6) {
            final byte b2 = 1;
            nm.h3(new Runnable(this) { // from class: i06
                public final /* synthetic */ k06 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    k06 k06Var = this.b;
                    switch (b22) {
                        case 0:
                            l06 l06Var2 = k06Var.e;
                            l06Var2.O1.smoothScrollTo(0, i9 - l06Var2.l2);
                            break;
                        default:
                            l06 l06Var3 = k06Var.e;
                            l06Var3.O1.smoothScrollTo(0, i9 - l06Var3.l2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = l06Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            l06Var.W1.addListener(new j06(this, (byte) 0));
            l06Var.W1.start();
            this.a = true;
        }
        if (l06Var.W1 == null) {
            l06Var.d2 = min2;
            l06Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        le8Var.setTranslationY(0.0f);
    }
}
