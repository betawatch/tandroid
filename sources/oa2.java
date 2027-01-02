// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class oa2 extends wb3 {
    public static final q33 V = new q33(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final ku1 F;
    public final a89 G;
    public boolean N;
    public z89 O;
    public q92 P;
    public boolean Q;
    public final ave R;
    public jn1 T;
    public wl1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public oa2(ku1 ku1Var, a89 a89Var, ave aveVar) {
        this.R = aveVar;
        this.F = ku1Var;
        this.G = a89Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(z89 z89Var) {
        View view = z89Var.a;
        if (!(view instanceof nb2)) {
            return false;
        }
        nb2 nb2Var = (nb2) view;
        return (nb2Var.getAdditionalPaddingHeight() <= 0 || nb2Var.getMessageObject() == null || nb2Var.getMessageObject().c4()) ? false : true;
    }

    @Override // wb3
    public final void B(ub3 ub3Var) {
        oa2 oa2Var;
        ub3 ub3Var2;
        z89 z89Var = ub3Var.a;
        View view = z89Var == null ? null : z89Var.a;
        z89 z89Var2 = ub3Var.b;
        View view2 = z89Var2 != null ? z89Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(ub3Var.a);
            duration.translationX(ub3Var.e - ub3Var.c);
            duration.translationY(ub3Var.f - ub3Var.d);
            oa2Var = this;
            ub3Var2 = ub3Var;
            duration.alpha(0.0f).setListener(new la2(oa2Var, ub3Var2, duration, view, (byte) 0)).start();
        } else {
            oa2Var = this;
            ub3Var2 = ub3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(ub3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new la2(oa2Var, ub3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // wb3
    public final void C(z89 z89Var, vb3 vb3Var) {
        S(z89Var, vb3Var, false);
    }

    @Override // wb3
    public final boolean J(ub3 ub3Var, z89 z89Var) {
        nue nueVar;
        if (i21.a) {
            xc4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(z89Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = z89Var.a;
        if (this.K.contains(view) && (nueVar = (nue) this.U.run()) != null) {
            nueVar.a(view);
        }
        if (ub3Var.b == z89Var) {
            ub3Var.b = null;
        } else {
            if (ub3Var.a != z89Var) {
                return false;
            }
            ub3Var.a = null;
        }
        X(view);
        d(z89Var);
        return true;
    }

    @Override // wb3
    public final long L() {
        return 0L;
    }

    @Override // wb3
    public void N() {
        this.G.setClipChildren(true);
        while (true) {
            ArrayList arrayList = this.L;
            if (arrayList.isEmpty()) {
                T();
                return;
            }
            ((Runnable) arrayList.remove(0)).run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0257  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(final z89 z89Var, vb3 vb3Var, boolean z) {
        z89 z89Var2;
        tb2 tb2Var;
        int i;
        nb2 nb2Var;
        boolean z2;
        float f;
        boolean z3;
        final na2 na2Var;
        final nb2 nb2Var2;
        tb2 tb2Var2;
        final byte b;
        final tb2 tb2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = vb3Var.c;
        int i3 = vb3Var.e;
        View view = z89Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(z89Var);
        final na2 na2Var2 = (na2) vb3Var;
        if (this.F != null) {
            if (view instanceof pr0) {
                pr0 pr0Var = (pr0) view;
                float translationY = pr0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ka2(this, pr0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof fif) {
                fif fifVar = (fif) view;
                float translationY2 = fifVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new ka2(this, fifVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            z89Var2 = z89Var;
            if (z) {
                q33 q33Var = this.o;
                if (q33Var != null) {
                    animatorSet.setInterpolator(q33Var);
                }
            } else {
                animatorSet.setInterpolator(q33.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new oq1(this, z89Var2, i4, view));
            animatorSet.start();
            this.J.put(z89Var2, animatorSet);
        }
        if (view instanceof nb2) {
            final nb2 nb2Var3 = (nb2) view;
            final tb2 transitionParams = nb2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(nb2Var3, nb2Var3.Ae, 0.0f));
            if (na2Var2.n) {
                nb2Var3.M3(na2Var2.o, na2Var2.p, na2Var2.q, na2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = nb2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : nb2Var3.getCurrentMessagesGroup().m.n;
                final float o2 = nb2Var3.getCurrentMessagesGroup() == null ? nb2Var3.o2() : nb2Var3.getCurrentMessagesGroup().c;
                if (f2 != o2) {
                    valueAnimator = ofFloat3;
                    z4 = true;
                } else {
                    valueAnimator = ofFloat3;
                    z4 = false;
                }
                if (transitionParams.C0) {
                    z2 = false;
                    iArr = new int[4];
                    int i5 = 0;
                    for (int i6 = 4; i5 < i6; i6 = 4) {
                        iArr[i5] = nb2Var3.getPhotoImage().a1[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: ea2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        na2 na2Var3 = na2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = na2Var3.o * f3;
                        tb2 tb2Var4 = transitionParams;
                        float f5 = (tb2Var4.n0 * floatValue) + f4;
                        float f6 = (tb2Var4.o0 * floatValue) + (na2Var3.p * f3);
                        float f7 = (tb2Var4.p0 * floatValue) + (na2Var3.q * f3);
                        float f8 = (tb2Var4.q0 * floatValue) + (na2Var3.r * f3);
                        boolean z5 = z4;
                        nb2 nb2Var4 = nb2Var3;
                        if (z5) {
                            float f9 = (o2 * floatValue) + (f2 * f3);
                            tb2Var4.v0 = f9;
                            if (nb2Var4.getCurrentMessagesGroup() != null) {
                                nb2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (tb2Var4.C0) {
                            ImageReceiver photoImage = nb2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = tb2Var4.B0;
                            photoImage.p0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        nb2Var4.M3(f5, f6, f7, f8);
                        z89Var.a.invalidate();
                    }
                };
                tb2Var = transitionParams;
                nb2Var = nb2Var3;
                z89Var2 = z89Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                tb2Var = transitionParams;
                i = 2;
                nb2Var = nb2Var3;
                z89Var2 = z89Var;
                z2 = false;
            }
            if (na2Var2.v == 0 && na2Var2.t == 0 && na2Var2.u == 0 && na2Var2.s == 0) {
                f = 0.0f;
                tb2Var.l0 = 0.0f;
                tb2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                a89 a89Var = this.G;
                a89Var.setClipChildren(z2);
                a89Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = na2Var2.l;
                int i7 = na2Var2.s;
                if (z5) {
                    tb2Var.l0 = -i7;
                    tb2Var.m0 = -na2Var2.t;
                } else {
                    tb2Var.l0 = (-i7) - nb2Var.getAnimationOffsetX();
                    tb2Var.m0 = (-na2Var2.t) - nb2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new vl(na2Var2, tb2Var, nb2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            i57 currentMessagesGroup = nb2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                na2Var2.j = z3;
            }
            if (na2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                tb2 tb2Var4 = tb2Var;
                final h57 h57Var = currentMessagesGroup.m;
                final a89 a89Var2 = (a89) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                tb2Var2 = tb2Var4;
                final float f4 = f;
                na2Var = na2Var2;
                nb2Var2 = nb2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fa2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        na2 na2Var3 = na2Var;
                        h57 h57Var2 = h57.this;
                        h57Var2.f = na2Var3.f * floatValue;
                        h57Var2.h = na2Var3.g * floatValue;
                        h57Var2.e = na2Var3.h * floatValue;
                        h57Var2.g = na2Var3.i * floatValue;
                        if (z6) {
                            h57Var2.n = vd4.A(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        a89 a89Var3 = a89Var2;
                        if (a89Var3 != null) {
                            a89Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new cz0(h57Var, (byte) 25));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                na2Var = na2Var2;
                nb2Var2 = nb2Var;
                tb2Var2 = tb2Var;
                b = 0;
            }
            if (na2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                tb2Var3 = tb2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ga2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        nb2 nb2Var4 = nb2Var2;
                        tb2 tb2Var5 = tb2Var3;
                        switch (b4) {
                            case 0:
                                tb2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                nb2Var4.invalidate();
                                break;
                            default:
                                tb2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                nb2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                tb2Var3 = tb2Var2;
            }
            if (na2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                tb2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ga2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        nb2 nb2Var4 = nb2Var2;
                        tb2 tb2Var5 = tb2Var3;
                        switch (b4) {
                            case 0:
                                tb2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                nb2Var4.invalidate();
                                break;
                            default:
                                tb2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                nb2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            z89Var2 = z89Var;
            if (view instanceof pl1) {
                pl1 pl1Var = (pl1) view;
                ol1 transitionParams2 = pl1Var.getTransitionParams();
                if (na2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new tl(transitionParams2, pl1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new oq1(this, z89Var2, i4, view));
        animatorSet.start();
        this.J.put(z89Var2, animatorSet);
    }

    public final void T() {
        nue nueVar;
        HashMap hashMap = this.J;
        ArrayList arrayList = new ArrayList(hashMap.values());
        hashMap.clear();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Animator animator = (Animator) obj;
            if (animator != null) {
                animator.cancel();
            }
        }
        if (this.K.isEmpty() || (nueVar = (nue) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = nueVar.c;
        if (nueVar.e) {
            return;
        }
        nueVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            mue mueVar = (mue) obj2;
            Runnable runnable = mueVar.d;
            if (runnable != null) {
                nue.b(runnable);
                mueVar.d = null;
            }
        }
        arrayList2.clear();
        lue lueVar = nueVar.a;
        if (lueVar != null) {
            lueVar.g();
        }
        Runnable runnable2 = nueVar.d;
        if (runnable2 != null) {
            nueVar.d = null;
            nue.b(runnable2);
        }
    }

    public final void U(i57 i57Var) {
        if (i57Var == null) {
            return;
        }
        ArrayList arrayList = i57Var.d;
        h57 h57Var = i57Var.m;
        if (arrayList.size() == 0) {
            h57Var.i = true;
            return;
        }
        if (h57Var.b == 0 && h57Var.d == 0 && h57Var.a == 0 && h57Var.c == 0) {
            a89 a89Var = this.G;
            int childCount = a89Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = a89Var.getChildAt(i);
                if (childAt instanceof nb2) {
                    nb2 nb2Var = (nb2) childAt;
                    n57 messageObject = nb2Var.getMessageObject();
                    if (nb2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        h57Var.b = nb2Var.getBackgroundDrawableTop() + nb2Var.getPaddingTop() + nb2Var.getTop();
                        h57Var.d = nb2Var.getBackgroundDrawableBottom() + nb2Var.getPaddingTop() + nb2Var.getTop();
                        h57Var.a = nb2Var.getBackgroundDrawableLeft() + nb2Var.getLeft();
                        h57Var.c = nb2Var.getBackgroundDrawableRight() + nb2Var.getLeft();
                        h57Var.o = nb2Var.o2();
                        h57Var.k = nb2Var.Y2();
                        h57Var.l = nb2Var.X2();
                        h57Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(i57Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof pr0;
        a89 a89Var = this.G;
        if (z) {
            int measuredHeight = (a89Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((pr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof fif) {
            int measuredHeight2 = (a89Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((fif) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof nb2) {
            nb2 nb2Var = (nb2) view;
            nb2Var.getTransitionParams().e();
            nb2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof pl1)) {
                view.setTranslationX(0.0f);
                return;
            }
            ol1 transitionParams = ((pl1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void Y(jn1 jn1Var, wl1 wl1Var) {
        this.T = jn1Var;
        this.U = wl1Var;
    }

    public final boolean Z(View view) {
        z89 W;
        if (this.N || (W = this.G.W(view)) == null) {
            return false;
        }
        return this.q.contains(W) || this.y.contains(W);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005c A[LOOP:3: B:30:0x0056->B:32:0x005c, LOOP_END] */
    @Override // lka, i89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(z89 z89Var, a29 a29Var, a29 a29Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(z89Var, a29Var, a29Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((z89) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (!V((z89) arrayList.get(i3))) {
                    }
                }
                i = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    i += ((z89) arrayList.get(i4)).a.getHeight();
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((z89) arrayList.get(i5)).a.setTranslationY(i);
                }
            }
            i = 0;
            while (i5 < arrayList.size()) {
            }
        }
        return a;
    }

    public final boolean a0(View view) {
        z89 W = this.G.W(view);
        if (W != null) {
            return this.p.contains(W) || this.A.contains(W);
        }
        return false;
    }

    @Override // wb3, i89
    public final boolean c(z89 z89Var, List list) {
        return (z89Var.a instanceof pr0) || super.c(z89Var, list);
    }

    @Override // wb3, i89
    public final void f(z89 z89Var) {
        nue nueVar;
        Animator animator = (Animator) this.J.remove(z89Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = z89Var.a;
        if (this.K.contains(view) && (nueVar = (nue) this.U.run()) != null) {
            nueVar.a(view);
        }
        if (this.A.remove(z89Var)) {
            view.setVisibility(0);
            d(z89Var);
        }
        super.f(z89Var);
        X(view);
    }

    @Override // wb3, i89
    public void g() {
        if (i21.a) {
            xc4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((i57) obj).m.p = false;
        }
        arrayList.clear();
        T();
        q92 q92Var = this.P;
        if (q92Var != null) {
            q92Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            vb3 vb3Var = (vb3) arrayList2.get(size2);
            X(vb3Var.a.a);
            v(vb3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            z89 z89Var = (z89) arrayList3.get(size3);
            X(z89Var.a);
            d(z89Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            z89 z89Var2 = (z89) arrayList4.get(size4);
            X(z89Var2.a);
            u(z89Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((ub3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    vb3 vb3Var2 = (vb3) arrayList7.get(size7);
                    X(vb3Var2.a.a);
                    v(vb3Var2.a);
                    arrayList7.remove(size7);
                    if (arrayList7.isEmpty()) {
                        arrayList6.remove(arrayList7);
                    }
                }
            }
            ArrayList arrayList8 = this.t;
            for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                ArrayList arrayList9 = (ArrayList) arrayList8.get(size8);
                for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                    z89 z89Var3 = (z89) arrayList9.get(size9);
                    X(z89Var3.a);
                    u(z89Var3);
                    arrayList9.remove(size9);
                    if (arrayList9.isEmpty()) {
                        arrayList8.remove(arrayList9);
                    }
                }
            }
            ArrayList arrayList10 = this.v;
            for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                ArrayList arrayList11 = (ArrayList) arrayList10.get(size10);
                for (int size11 = arrayList11.size() - 1; size11 >= 0; size11--) {
                    I((ub3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                z89 z89Var4 = (z89) arrayList12.remove(size12);
                z89Var4.a.setVisibility(0);
                X(z89Var4.a);
                d(z89Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // i89
    public final long i() {
        return 250L;
    }

    @Override // i89
    public final long j() {
        return 250L;
    }

    @Override // i89
    public final a29 l(w89 w89Var, z89 z89Var, int i, List list) {
        a29 l = super.l(w89Var, z89Var, i, list);
        View view = z89Var.a;
        if (!(view instanceof nb2)) {
            return l;
        }
        ma2 ma2Var = new ma2((byte) 5);
        ma2Var.b = l.b;
        ma2Var.c = l.c;
        tb2 transitionParams = ((nb2) view).getTransitionParams();
        ma2Var.f = transitionParams.b;
        ma2Var.g = transitionParams.c;
        ma2Var.h = transitionParams.d;
        ma2Var.i = transitionParams.e;
        return ma2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04a3 A[EDGE_INSN: B:232:0x04a3->B:233:0x04a3 BREAK  A[LOOP:10: B:201:0x03e4->B:225:0x0496], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0199  */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    @Override // wb3, i89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z6;
        byte b;
        int size;
        int i;
        HashMap hashMap;
        boolean z7;
        int i2;
        long j;
        ArrayList arrayList3;
        int i3;
        boolean z8;
        ArrayList arrayList4;
        int i4;
        ArrayList arrayList5;
        wl1 wl1Var;
        int i5;
        ArrayList arrayList6;
        i57 currentMessagesGroup;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList7;
        n57 messageObject;
        jn1 jn1Var;
        int i6;
        int i7;
        boolean z12;
        ku1 ku1Var;
        Runnable runnable;
        h77 h77Var;
        int i8;
        oa2 oa2Var = this;
        ArrayList arrayList8 = oa2Var.p;
        boolean isEmpty = arrayList8.isEmpty();
        ArrayList arrayList9 = oa2Var.r;
        boolean isEmpty2 = arrayList9.isEmpty();
        ArrayList arrayList10 = oa2Var.s;
        boolean isEmpty3 = arrayList10.isEmpty();
        ArrayList arrayList11 = oa2Var.q;
        boolean isEmpty4 = arrayList11.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z13 = oa2Var.N;
        a89 a89Var = oa2Var.G;
        if (z13) {
            z = false;
            for (0; i8 < arrayList11.size(); i8 + 1) {
                if (oa2Var.Q) {
                    i8 = ((z89) arrayList11.get(i8)).c() != (a89Var.getAdapter() == null ? 0 : a89Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((z89) arrayList11.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
            for (int i9 = 0; i9 < arrayList11.size(); i9++) {
                if (!V((z89) arrayList11.get(i9))) {
                }
            }
            oa2Var.W();
            ArrayList arrayList12 = oa2Var.y;
            float f = 1.0f;
            if (z) {
                boolean isEmpty5 = arrayList8.isEmpty();
                boolean isEmpty6 = arrayList9.isEmpty();
                boolean isEmpty7 = arrayList10.isEmpty();
                boolean isEmpty8 = arrayList11.isEmpty();
                if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                    boolean z14 = (oa2Var.U == null || (jn1Var = oa2Var.T) == null || !((Boolean) jn1Var.run()).booleanValue()) ? false : true;
                    ArrayList arrayList13 = oa2Var.K;
                    ArrayList arrayList14 = oa2Var.A;
                    ArrayList arrayList15 = arrayList13;
                    ArrayList arrayList16 = oa2Var.S;
                    if (z14) {
                        boolean z15 = true;
                        int i10 = 0;
                        LongSparseArray longSparseArray = null;
                        while (i10 < arrayList8.size()) {
                            z89 z89Var = (z89) arrayList8.get(i10);
                            if (arrayList16.contains(z89Var)) {
                                z9 = isEmpty6;
                                View view = z89Var.a;
                                z10 = isEmpty7;
                                if ((view instanceof nb2) && ((nb2) view).getCurrentMessagesGroup() != null && (messageObject = ((nb2) z89Var.a).getMessageObject()) != null && messageObject.h1() != 0) {
                                    if (longSparseArray == null) {
                                        longSparseArray = new LongSparseArray();
                                    }
                                    z11 = isEmpty8;
                                    arrayList7 = arrayList12;
                                    ArrayList arrayList17 = (ArrayList) longSparseArray.get(messageObject.h1());
                                    if (arrayList17 == null) {
                                        long h1 = messageObject.h1();
                                        ArrayList arrayList18 = new ArrayList();
                                        longSparseArray.put(h1, arrayList18);
                                        arrayList17 = arrayList18;
                                    }
                                    arrayList16.remove(z89Var);
                                    arrayList8.remove(i10);
                                    i10--;
                                    arrayList17.add(z89Var);
                                    i10++;
                                    isEmpty8 = z11;
                                    isEmpty6 = z9;
                                    isEmpty7 = z10;
                                    arrayList12 = arrayList7;
                                }
                            } else {
                                z9 = isEmpty6;
                                z10 = isEmpty7;
                            }
                            z11 = isEmpty8;
                            arrayList7 = arrayList12;
                            i10++;
                            isEmpty8 = z11;
                            isEmpty6 = z9;
                            isEmpty7 = z10;
                            arrayList12 = arrayList7;
                        }
                        z2 = isEmpty6;
                        z3 = isEmpty7;
                        z5 = isEmpty8;
                        arrayList = arrayList12;
                        z4 = z15;
                        if (longSparseArray != null) {
                            int i11 = 0;
                            z6 = false;
                            while (i11 < longSparseArray.size()) {
                                ArrayList arrayList19 = (ArrayList) longSparseArray.valueAt(i11);
                                if (arrayList19.size() > 0) {
                                    View view2 = ((z89) arrayList19.get(0)).a;
                                    if (!(view2 instanceof nb2) || (currentMessagesGroup = ((nb2) view2).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                        if (i21.a) {
                                            xc4.b("animate remove group impl with thanos");
                                        }
                                        arrayList14.addAll(arrayList19);
                                        nue nueVar = (nue) oa2Var.U.run();
                                        for (int i12 = 0; i12 < arrayList19.size(); i12++) {
                                        }
                                        ArrayList arrayList20 = new ArrayList();
                                        i5 = i11;
                                        for (int i13 = 0; i13 < arrayList19.size(); i13++) {
                                            arrayList20.add(((z89) arrayList19.get(i13)).a);
                                        }
                                        jo1 jo1Var = new jo1((Object) oa2Var, (Object) arrayList20, (Object) arrayList19, (byte) 18);
                                        lue lueVar = nueVar.a;
                                        if (lueVar != null) {
                                            lueVar.d(arrayList20, jo1Var);
                                            Choreographer.getInstance().postFrameCallback(nueVar.b);
                                        } else {
                                            nueVar.c.add(new mue(arrayList20, jo1Var));
                                        }
                                        arrayList6 = arrayList15;
                                        arrayList6.add((View) arrayList20.get(0));
                                        a89Var.I0();
                                        z6 = true;
                                        arrayList15 = arrayList6;
                                        i11 = i5 + 1;
                                    } else {
                                        arrayList8.addAll(arrayList19);
                                    }
                                }
                                i5 = i11;
                                arrayList6 = arrayList15;
                                arrayList15 = arrayList6;
                                i11 = i5 + 1;
                            }
                            arrayList2 = arrayList15;
                            b = z15;
                            size = arrayList8.size();
                            boolean z16 = z6;
                            i = 0;
                            while (true) {
                                hashMap = oa2Var.J;
                                if (i < size) {
                                    break;
                                }
                                Object obj = arrayList8.get(i);
                                int i14 = i + 1;
                                z89 z89Var2 = (z89) obj;
                                boolean z17 = (arrayList16.remove(z89Var2) && z14) ? b : false;
                                if (i21.a) {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                    xc4.b("animate remove impl ".concat(z17 ? " with thanos" : ""));
                                } else {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                }
                                View view3 = z89Var2.a;
                                arrayList14.add(z89Var2);
                                if (!z17 || (wl1Var = oa2Var.U) == null) {
                                    z8 = z5;
                                    Property property = View.ALPHA;
                                    arrayList4 = arrayList2;
                                    float[] fArr = new float[2];
                                    fArr[0] = view3.getAlpha();
                                    fArr[b] = 0.0f;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, fArr);
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                    ofFloat.setDuration(oa2Var.d);
                                    ofFloat.addListener(new ja2(oa2Var, view3, z89Var2));
                                    hashMap.put(z89Var2, ofFloat);
                                    ofFloat.start();
                                } else {
                                    nue nueVar2 = (nue) wl1Var.run();
                                    z8 = z5;
                                    jo1 jo1Var2 = new jo1((Object) oa2Var, (Object) view3, (Object) z89Var2, (byte) 19);
                                    lue lueVar2 = nueVar2.a;
                                    if (lueVar2 != null) {
                                        lueVar2.b(1.0f, view3, jo1Var2);
                                        Choreographer.getInstance().postFrameCallback(nueVar2.b);
                                    } else {
                                        nueVar2.c.add(new mue(view3, jo1Var2));
                                    }
                                    arrayList2.add(view3);
                                    arrayList4 = arrayList2;
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                }
                                a89Var.I0();
                                if (z17) {
                                    z16 = b;
                                }
                                arrayList14 = arrayList5;
                                i = i3;
                                arrayList8 = arrayList3;
                                z5 = z8;
                                arrayList2 = arrayList4;
                                size = i4;
                            }
                            z7 = z5;
                            arrayList8.clear();
                            if (!z2) {
                                ArrayList arrayList21 = new ArrayList();
                                arrayList21.addAll(arrayList9);
                                oa2Var.u.add(arrayList21);
                                arrayList9.clear();
                                r6 r6Var = new r6(oa2Var, arrayList21, z16, b);
                                if (!oa2Var.C || isEmpty5) {
                                    r6Var.run();
                                } else {
                                    View view4 = ((vb3) arrayList21.get(0)).a.a;
                                    WeakHashMap weakHashMap = eqf.a;
                                    view4.postOnAnimationDelayed(r6Var, 0L);
                                }
                            }
                            if (!z3) {
                                ArrayList arrayList22 = new ArrayList();
                                arrayList22.addAll(arrayList10);
                                oa2Var.v.add(arrayList22);
                                arrayList10.clear();
                                azg azgVar = new azg(oa2Var, arrayList22, false, (byte) 4);
                                if (!oa2Var.C || isEmpty5) {
                                    azgVar.run();
                                } else {
                                    View view5 = ((ub3) arrayList22.get(0)).a.a;
                                    WeakHashMap weakHashMap2 = eqf.a;
                                    view5.postOnAnimationDelayed(azgVar, 0L);
                                }
                            }
                            if (!z7) {
                                ArrayList arrayList23 = new ArrayList();
                                arrayList23.addAll(arrayList11);
                                arrayList11.clear();
                                Collections.sort(arrayList23, new wa((byte) 23));
                                int i15 = 0;
                                for (int size2 = arrayList23.size(); i15 < size2; size2 = i2) {
                                    int i16 = i15 + 1;
                                    z89 z89Var3 = (z89) arrayList23.get(i15);
                                    if (i21.a) {
                                        xc4.b("animate add impl");
                                    }
                                    View view6 = z89Var3.a;
                                    ArrayList arrayList24 = arrayList;
                                    arrayList24.add(z89Var3);
                                    if (z89Var3 == oa2Var.O) {
                                        view6.setAlpha(1.0f);
                                    }
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    if (view6 instanceof nb2) {
                                        nb2 nb2Var = (nb2) view6;
                                        if (nb2Var.getAnimationOffsetX() != 0.0f) {
                                            animatorSet.playTogether(ObjectAnimator.ofFloat(nb2Var, nb2Var.Ae, nb2Var.getAnimationOffsetX(), 0.0f));
                                        }
                                        nb2Var.setPivotX(((nb2Var.getBackgroundDrawableRight() - nb2Var.getBackgroundDrawableLeft()) / 2.0f) + nb2Var.getBackgroundDrawableLeft());
                                        view6.animate().translationY(0.0f).setDuration(oa2Var.c).start();
                                    } else {
                                        view6.animate().translationX(0.0f).translationY(0.0f).setDuration(oa2Var.c).start();
                                    }
                                    boolean z18 = !V(z89Var3);
                                    long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view6.getBottom() / a89Var.getMeasuredHeight()))) * 100.0f);
                                    if (!(view6 instanceof nb2)) {
                                        i2 = size2;
                                    } else if (z89Var3 == oa2Var.O) {
                                        q92 q92Var = oa2Var.P;
                                        if (q92Var != null) {
                                            q92Var.h.setAlpha(0.0f);
                                        }
                                        a89Var.setClipChildren(false);
                                        final nb2 nb2Var2 = (nb2) view6;
                                        View view7 = (View) oa2Var.P.getParent();
                                        float x = view7.getX() + oa2Var.P.getX() + oa2Var.P.h.getX();
                                        float y = view7.getY() + oa2Var.P.getY() + oa2Var.P.h.getY();
                                        float x2 = nb2Var2.getX() + a89Var.getX() + nb2Var2.getPhotoImage().O0;
                                        float y2 = nb2Var2.getY() + a89Var.getY() + nb2Var2.getPhotoImage().P0;
                                        final float width = oa2Var.P.h.getWidth();
                                        final float height = oa2Var.P.h.getHeight();
                                        final float f2 = nb2Var2.getPhotoImage().Q0;
                                        final float f3 = nb2Var2.getPhotoImage().R0;
                                        final float f4 = x - x2;
                                        final float f5 = y - y2;
                                        final float f6 = nb2Var2.getPhotoImage().O0;
                                        final float f7 = nb2Var2.getPhotoImage().P0;
                                        nb2Var2.getTransitionParams().g0 = true;
                                        nb2Var2.getTransitionParams().M1 = true;
                                        nb2Var2.getPhotoImage().g0(f6 + f4, f6 + f5, width, height);
                                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ha2
                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                nb2 nb2Var3 = nb2.this;
                                                nb2Var3.getTransitionParams().N1 = floatValue;
                                                if (nb2Var3.getTransitionParams().N1 > 1.0f) {
                                                    nb2Var3.getTransitionParams().N1 = 1.0f;
                                                }
                                                float f8 = 1.0f - floatValue;
                                                nb2Var3.getPhotoImage().g0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                                nb2Var3.invalidate();
                                            }
                                        });
                                        i2 = size2;
                                        oa2Var = this;
                                        ofFloat2.addListener(new ia2(oa2Var, nb2Var2, f6, f7, f2, f3));
                                        animatorSet.play(ofFloat2);
                                        max = max;
                                        z18 = false;
                                    } else {
                                        i2 = size2;
                                        i57 currentMessagesGroup2 = ((nb2) view6).getCurrentMessagesGroup();
                                        if (currentMessagesGroup2 != null) {
                                            Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                            HashMap hashMap2 = oa2Var.M;
                                            Long l = (Long) hashMap2.get(valueOf);
                                            if (l == null) {
                                                hashMap2.put(Long.valueOf(currentMessagesGroup2.a), Long.valueOf(max));
                                            } else {
                                                j = l.longValue();
                                                if (currentMessagesGroup2 != null && currentMessagesGroup2.m.j) {
                                                    animatorSet.setStartDelay(140L);
                                                }
                                                max = j;
                                            }
                                        }
                                        j = max;
                                        if (currentMessagesGroup2 != null) {
                                            animatorSet.setStartDelay(140L);
                                        }
                                        max = j;
                                    }
                                    view6.setAlpha(0.0f);
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 1.0f));
                                    if (z18) {
                                        view6.setScaleX(0.9f);
                                        view6.setScaleY(0.9f);
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.SCALE_Y, view6.getScaleY(), 1.0f));
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.SCALE_X, view6.getScaleX(), 1.0f));
                                    } else {
                                        view6.setScaleX(1.0f);
                                        view6.setScaleY(1.0f);
                                    }
                                    if (z89Var3 == oa2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new ja2(oa2Var, z89Var3, view6));
                                    hashMap.put(z89Var3, animatorSet);
                                    animatorSet.start();
                                    i15 = i16;
                                    arrayList = arrayList24;
                                }
                                arrayList23.clear();
                            }
                        }
                    } else {
                        z2 = isEmpty6;
                        z3 = isEmpty7;
                        z4 = true;
                        z5 = isEmpty8;
                        arrayList = arrayList12;
                    }
                    arrayList2 = arrayList15;
                    z6 = false;
                    b = z4;
                    size = arrayList8.size();
                    boolean z162 = z6;
                    i = 0;
                    while (true) {
                        hashMap = oa2Var.J;
                        if (i < size) {
                        }
                        arrayList14 = arrayList5;
                        i = i3;
                        arrayList8 = arrayList3;
                        z5 = z8;
                        arrayList2 = arrayList4;
                        size = i4;
                    }
                    z7 = z5;
                    arrayList8.clear();
                    if (!z2) {
                    }
                    if (!z3) {
                    }
                    if (!z7) {
                    }
                }
            } else {
                boolean isEmpty9 = arrayList8.isEmpty();
                boolean isEmpty10 = arrayList9.isEmpty();
                boolean isEmpty11 = arrayList10.isEmpty();
                boolean isEmpty12 = arrayList11.isEmpty();
                if (!isEmpty9 || !isEmpty10 || !isEmpty12 || !isEmpty11) {
                    int i17 = 0;
                    for (0; i6 < arrayList11.size(); i6 + 1) {
                        View view8 = ((z89) arrayList11.get(i6)).a;
                        if (view8 instanceof nb2) {
                            nb2 nb2Var3 = (nb2) view8;
                            i6 = (nb2Var3.getCurrentPosition() != null && (nb2Var3.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                        }
                        i17 += ((z89) arrayList11.get(i6)).a.getHeight();
                    }
                    int size3 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj2 = arrayList8.get(i18);
                        i18++;
                        oa2Var.D((z89) obj2);
                    }
                    arrayList8.clear();
                    if (!isEmpty10) {
                        ArrayList arrayList25 = new ArrayList();
                        arrayList25.addAll(arrayList9);
                        arrayList9.clear();
                        int size4 = arrayList25.size();
                        int i19 = 0;
                        while (i19 < size4) {
                            Object obj3 = arrayList25.get(i19);
                            i19++;
                            vb3 vb3Var = (vb3) obj3;
                            oa2Var.S(vb3Var.a, vb3Var, false);
                        }
                        arrayList25.clear();
                    }
                    if (!isEmpty12) {
                        ArrayList arrayList26 = new ArrayList();
                        arrayList26.addAll(arrayList11);
                        arrayList11.clear();
                        int i20 = 0;
                        for (int size5 = arrayList26.size(); i20 < size5; size5 = i7) {
                            int i21 = i20 + 1;
                            z89 z89Var4 = (z89) arrayList26.get(i20);
                            View view9 = z89Var4.a;
                            ViewPropertyAnimator animate = view9.animate();
                            arrayList12.add(z89Var4);
                            view9.setTranslationY(i17);
                            View view10 = z89Var4.a;
                            view10.setScaleX(f);
                            view10.setScaleY(f);
                            nb2 nb2Var4 = view10 instanceof nb2 ? (nb2) view10 : null;
                            if (nb2Var4 == null || !nb2Var4.getTransitionParams().y0) {
                                view10.setAlpha(f);
                            }
                            ku1 ku1Var2 = oa2Var.F;
                            if (ku1Var2 != null) {
                                ArrayList arrayList27 = ku1Var2.P4;
                                if (nb2Var4 != null && arrayList27.contains(nb2Var4.getMessageObject())) {
                                    arrayList27.remove(nb2Var4.getMessageObject());
                                    pr1 pr1Var = ku1Var2.e0;
                                    if (pr1Var.j0 == null || !((h77Var = pr1Var.P0) == null || h77Var.x0)) {
                                        i7 = size5;
                                    } else {
                                        i7 = size5;
                                        if (System.currentTimeMillis() - pr1Var.Q0 > 300) {
                                            z12 = true;
                                            pr1Var.Q0 = -1L;
                                            if (z12) {
                                                if (n57.f5(nb2Var4.getMessageObject().k)) {
                                                    if (Math.abs(view9.getTranslationY()) < view9.getMeasuredHeight() * 3.0f) {
                                                        new zwf(nb2Var4, ku1Var2.e0, oa2Var.G, ku1Var2.va, oa2Var.R).f.start();
                                                    }
                                                } else if (yda.o() != 0 && Math.abs(view9.getTranslationY()) < a89Var.getMeasuredHeight()) {
                                                    ku1Var = ku1Var2;
                                                    ValueAnimator valueAnimator = new ose(nb2Var4, ku1Var2, oa2Var.G, ku1Var2.va, oa2Var.R).d;
                                                    if (valueAnimator != null) {
                                                        valueAnimator.start();
                                                    }
                                                    pr1 pr1Var2 = ku1Var.e0;
                                                    runnable = pr1Var2.j0;
                                                    if (runnable != null) {
                                                        pm.r(runnable);
                                                        pr1Var2.k0 = true;
                                                        pr1Var2.j0.run();
                                                        pr1Var2.j0 = null;
                                                    }
                                                }
                                                ku1Var = ku1Var2;
                                                pr1 pr1Var22 = ku1Var.e0;
                                                runnable = pr1Var22.j0;
                                                if (runnable != null) {
                                                }
                                            }
                                            animate.translationY(0.0f).setDuration(250L).setInterpolator(oa2Var.o).setListener(new m02(oa2Var, z89Var4, view9, animate, (byte) 1)).start();
                                            i17 = i17;
                                            i20 = i21;
                                            f = 1.0f;
                                        }
                                    }
                                    z12 = false;
                                    pr1Var.Q0 = -1L;
                                    if (z12) {
                                    }
                                    animate.translationY(0.0f).setDuration(250L).setInterpolator(oa2Var.o).setListener(new m02(oa2Var, z89Var4, view9, animate, (byte) 1)).start();
                                    i17 = i17;
                                    i20 = i21;
                                    f = 1.0f;
                                }
                            }
                            i7 = size5;
                            animate.translationY(0.0f).setDuration(250L).setInterpolator(oa2Var.o).setListener(new m02(oa2Var, z89Var4, view9, animate, (byte) 1)).start();
                            i17 = i17;
                            i20 = i21;
                            f = 1.0f;
                        }
                        arrayList26.clear();
                    }
                }
            }
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat3.addUpdateListener(new ds1(oa2Var, (byte) 9));
            ofFloat3.setDuration(oa2Var.d + 250);
            ofFloat3.start();
        }
        z = false;
        oa2Var.W();
        ArrayList arrayList122 = oa2Var.y;
        float f8 = 1.0f;
        if (z) {
        }
        ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat32.addUpdateListener(new ds1(oa2Var, (byte) 9));
        ofFloat32.setDuration(oa2Var.d + 250);
        ofFloat32.start();
    }

    @Override // wb3, lka
    public final void p(z89 z89Var) {
        R(z89Var);
        View view = z89Var.a;
        view.setAlpha(0.0f);
        if (V(z89Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof nb2) {
            ((nb2) view).getTransitionParams().i = true;
        }
        this.q.add(z89Var);
    }

    @Override // wb3, lka
    public final boolean q(z89 z89Var, z89 z89Var2, a29 a29Var, int i, int i2, int i3, int i4) {
        if (z89Var == z89Var2) {
            return r(z89Var, a29Var, i, i2, i3, i4);
        }
        View view = z89Var.a;
        float animationOffsetX = view instanceof nb2 ? ((nb2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(z89Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof nb2) {
            ((nb2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = z89Var2.a;
        R(z89Var2);
        if (view2 instanceof nb2) {
            ((nb2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new ub3(z89Var, z89Var2, i, i2, i3, i4));
        F();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x01e0, code lost:
    
        if (r6.top != r9.getBackgroundDrawableTop()) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e8, code lost:
    
        if (r6.bottom == r9.getBackgroundDrawableBottom()) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0216  */
    @Override // wb3, lka
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(z89 z89Var, a29 a29Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        nb2 nb2Var;
        pl1 pl1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        i57 i57Var;
        int i7;
        boolean c4;
        View view2 = z89Var.a;
        if (view2 instanceof nb2) {
            nb2 nb2Var2 = (nb2) view2;
            translationX = i + ((int) nb2Var2.getAnimationOffsetX());
            i5 = nb2Var2.getTransitionParams().v2 != nb2Var2.getTopMediaOffset() ? (nb2Var2.getTransitionParams().v2 - nb2Var2.getTopMediaOffset()) + i2 : i2;
            nb2Var = nb2Var2;
            pl1Var = null;
        } else if (view2 instanceof pl1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            pl1Var = (pl1) view2;
            nb2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            nb2Var = null;
            pl1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (nb2Var != null) {
            float f7 = nb2Var.getPhotoImage().O0;
            float f8 = nb2Var.getPhotoImage().P0;
            float f9 = nb2Var.getPhotoImage().Q0;
            float f10 = nb2Var.getPhotoImage().R0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = nb2Var.getPhotoImage().a1[i9];
                i9++;
            }
            f3 = f7;
            f4 = f8;
            f2 = f10;
            f5 = f9;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        R(z89Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        pl1 pl1Var2 = pl1Var;
        na2 na2Var = new na2(z89Var, i8, translationY, i3, i4);
        if (nb2Var != null) {
            tb2 transitionParams = nb2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            i57 currentMessagesGroup = nb2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                nb2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = a29Var instanceof ma2;
            a89 a89Var = this.G;
            if (z2) {
                ImageReceiver photoImage = nb2Var.getPhotoImage();
                view = view2;
                ma2 ma2Var = (ma2) a29Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || ma2Var.i == f || ma2Var.h == f) ? false : true;
                na2Var.n = z3;
                if (z3) {
                    a89Var.setClipChildren(false);
                    a89Var.invalidate();
                    transitionParams.g0 = true;
                    if (nb2Var.getMessageObject().u4()) {
                        transitionParams.n0 = f3;
                        transitionParams.o0 = f4;
                        transitionParams.p0 = f5;
                        transitionParams.q0 = f11;
                        transitionParams.B0 = iArr;
                    } else {
                        transitionParams.n0 = photoImage.O0;
                        transitionParams.o0 = photoImage.P0;
                        transitionParams.p0 = photoImage.Q0;
                        transitionParams.q0 = photoImage.R0;
                        transitionParams.B0 = photoImage.a1;
                    }
                    transitionParams.C0 = false;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= 4) {
                            break;
                        }
                        if (iArr2[i13] != transitionParams.B0[i13]) {
                            transitionParams.C0 = true;
                            break;
                        }
                        i13++;
                    }
                    float f12 = transitionParams.n0;
                    float f13 = ma2Var.f;
                    if (f12 == f13 && transitionParams.o0 == ma2Var.g && transitionParams.q0 == ma2Var.i && transitionParams.p0 == ma2Var.h && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        na2Var.n = false;
                    } else {
                        na2Var.o = f13;
                        na2Var.p = ma2Var.g;
                        na2Var.q = ma2Var.h;
                        na2Var.r = ma2Var.i;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            h57 h57Var = currentMessagesGroup.m;
                            boolean z5 = h57Var.o;
                            if (z4 != z5) {
                                h57Var.n = z5 ? 1.0f : f;
                            }
                        }
                        if (transitionParams.C0) {
                            if (transitionParams.B0 == photoImage.a1) {
                                transitionParams.B0 = new int[4];
                                for (int i14 = 0; i14 < 4; i14++) {
                                    transitionParams.B0[i14] = photoImage.a1[i14];
                                }
                            }
                            photoImage.q0(iArr2);
                        }
                        nb2Var.M3(na2Var.o, na2Var.p, na2Var.q, na2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((c4 = nb2Var.getMessageObject().c4())) {
                        na2Var.v = nb2Var.getBackgroundDrawableBottom() - rect.bottom;
                        na2Var.u = nb2Var.getBackgroundDrawableTop() - rect.top;
                        if (nb2Var.g7 == transitionParams.F0) {
                            na2Var.s = nb2Var.getBackgroundDrawableLeft() - rect.left;
                            na2Var.t = nb2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (c4) {
                            na2Var.s = nb2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            na2Var.t = nb2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        na2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -na2Var.s;
                        transitionParams.i0 = -na2Var.t;
                        transitionParams.k0 = -na2Var.u;
                        transitionParams.j0 = -na2Var.v;
                        a89Var.setClipChildren(false);
                        a89Var.invalidate();
                    } else {
                        na2Var.v = nb2Var.getBackgroundDrawableBottom() - rect.bottom;
                        na2Var.u = nb2Var.getBackgroundDrawableTop() - rect.top;
                        if (nb2Var.g7 == transitionParams.F0) {
                        }
                        na2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -na2Var.s;
                        transitionParams.i0 = -na2Var.t;
                        transitionParams.k0 = -na2Var.u;
                        transitionParams.j0 = -na2Var.v;
                        a89Var.setClipChildren(false);
                        a89Var.invalidate();
                    }
                }
            } else {
                view = view2;
                i6 = i11;
            }
            if (currentMessagesGroup != null) {
                ArrayList arrayList = this.I;
                if (arrayList.contains(currentMessagesGroup)) {
                    arrayList.remove(currentMessagesGroup);
                    a89 a89Var2 = (a89) view.getParent();
                    h57 h57Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < a89Var2.getChildCount()) {
                        View childAt = a89Var2.getChildAt(i15);
                        if (childAt instanceof nb2) {
                            nb2 nb2Var3 = (nb2) childAt;
                            if (nb2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !nb2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = nb2Var3.getBackgroundDrawableLeft() + nb2Var3.getLeft();
                                i57Var = currentMessagesGroup;
                                int backgroundDrawableRight = nb2Var3.getBackgroundDrawableRight() + nb2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = nb2Var3.getBackgroundDrawableTop() + nb2Var3.getPaddingTop() + nb2Var3.getTop();
                                int backgroundDrawableBottom = nb2Var3.getBackgroundDrawableBottom() + nb2Var3.getPaddingTop() + nb2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (nb2Var3.getTransitionParams().w0 || h57Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = i57Var;
                            }
                        }
                        i57Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = i57Var;
                    }
                    h57Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        na2Var.j = false;
                        h57Var2.j = false;
                    } else {
                        int i20 = (-i16) + h57Var2.b;
                        na2Var.f = i20;
                        int i21 = (-i17) + h57Var2.d;
                        na2Var.g = i21;
                        int i22 = (-i18) + h57Var2.a;
                        na2Var.h = i22;
                        int i23 = (-i19) + h57Var2.c;
                        na2Var.i = i23;
                        na2Var.j = true;
                        h57Var2.j = true;
                        h57Var2.f = i20;
                        h57Var2.h = i21;
                        h57Var2.e = i22;
                        h57Var2.g = i23;
                        h57Var2.n = h57Var2.o ? 1.0f : f;
                        a89Var2.setClipChildren(false);
                        a89Var2.invalidate();
                    }
                    h57Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(nb2Var.getMessageObject().j1());
            HashMap hashMap = this.H;
            i57 i57Var2 = (i57) hashMap.get(valueOf);
            if (i57Var2 != null) {
                h57 h57Var3 = i57Var2.m;
                hashMap.remove(Integer.valueOf(nb2Var.getMessageObject().j1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = nb2Var.getBackgroundDrawableLeft() + nb2Var.getLeft();
                    int backgroundDrawableRight2 = nb2Var.getBackgroundDrawableRight() + nb2Var.getLeft();
                    int backgroundDrawableTop2 = nb2Var.getBackgroundDrawableTop() + nb2Var.getPaddingTop() + nb2Var.getTop();
                    int backgroundDrawableBottom2 = nb2Var.getBackgroundDrawableBottom() + nb2Var.getPaddingTop() + nb2Var.getTop();
                    na2Var.w = true;
                    transitionParams.x0 = true;
                    na2Var.s = backgroundDrawableLeft2 - h57Var3.a;
                    na2Var.t = backgroundDrawableRight2 - h57Var3.c;
                    na2Var.u = backgroundDrawableTop2 - h57Var3.b;
                    na2Var.v = backgroundDrawableBottom2 - h57Var3.d;
                    na2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - nb2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-na2Var.t) - nb2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-na2Var.u) - nb2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-na2Var.v) - nb2Var.getTranslationY());
                    transitionParams.D0 = true;
                    a89Var.setClipChildren(false);
                    a89Var.invalidate();
                } else {
                    h57Var3.i = true;
                }
            }
            f57 f57Var = nb2Var.O;
            if (transitionParams.z0 != (nb2Var.I6 || nb2Var.M || (f57Var != null && (f57Var.l & 8) == 0 && nb2Var.N.i))) {
                z = true;
                na2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            na2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.N1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !na2Var.n && !na2Var.w && !na2Var.j && !na2Var.k && !na2Var.l && !a) {
                v(z89Var);
                return false;
            }
        } else if (pl1Var2 != null) {
            ol1 transitionParams2 = pl1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean z7 = transitionParams2.a && transitionParams2.d.d0.a();
            na2Var.m = z7;
            if (z7) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !z7) {
                v(z89Var);
                return false;
            }
        } else if (view2 instanceof pr0) {
            ((pr0) view2).setAnimating(true);
        } else if (view2 instanceof fif) {
            ((fif) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(z89Var);
            return false;
        }
        this.r.add(na2Var);
        F();
        return true;
    }

    @Override // wb3, lka
    public final void s(z89 z89Var, a29 a29Var) {
        if (i21.a) {
            xc4.b("animate remove");
        }
        super.s(z89Var, a29Var);
        View view = z89Var.a;
        if (a29Var != null) {
            int i = a29Var.c;
            int top = view.getTop();
            int left = view.getLeft() - a29Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof nb2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            nb2 nb2Var = (nb2) view;
            if (left != 0) {
                nb2Var.setAnimationOffsetX(-left);
            }
            if (a29Var instanceof ma2) {
                ma2 ma2Var = (ma2) a29Var;
                nb2Var.M3(ma2Var.f, ma2Var.g, ma2Var.h, ma2Var.i);
            }
        }
    }
}
