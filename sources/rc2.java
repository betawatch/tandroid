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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class rc2 extends re3 {
    public static final i63 V = new i63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final yv1 F;
    public final ch9 G;
    public boolean N;
    public ci9 O;
    public tb2 P;
    public boolean Q;
    public final ule R;
    public lo1 T;
    public wm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public rc2(yv1 yv1Var, ch9 ch9Var, ule uleVar) {
        this.R = uleVar;
        this.F = yv1Var;
        this.G = ch9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(ci9 ci9Var) {
        View view = ci9Var.a;
        if (!(view instanceof pd2)) {
            return false;
        }
        pd2 pd2Var = (pd2) view;
        return (pd2Var.getAdditionalPaddingHeight() <= 0 || pd2Var.getMessageObject() == null || pd2Var.getMessageObject().c4()) ? false : true;
    }

    @Override // re3
    public final void B(pe3 pe3Var) {
        rc2 rc2Var;
        pe3 pe3Var2;
        ci9 ci9Var = pe3Var.a;
        View view = ci9Var == null ? null : ci9Var.a;
        ci9 ci9Var2 = pe3Var.b;
        View view2 = ci9Var2 != null ? ci9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(pe3Var.a);
            duration.translationX(pe3Var.e - pe3Var.c);
            duration.translationY(pe3Var.f - pe3Var.d);
            rc2Var = this;
            pe3Var2 = pe3Var;
            duration.alpha(0.0f).setListener(new oc2(rc2Var, pe3Var2, duration, view, (byte) 0)).start();
        } else {
            rc2Var = this;
            pe3Var2 = pe3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(pe3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new oc2(rc2Var, pe3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // re3
    public final void C(ci9 ci9Var, qe3 qe3Var) {
        S(ci9Var, qe3Var, false);
    }

    @Override // re3
    public final boolean J(pe3 pe3Var, ci9 ci9Var) {
        hle hleVar;
        if (z21.a) {
            ug4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(ci9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ci9Var.a;
        if (this.K.contains(view) && (hleVar = (hle) this.U.run()) != null) {
            hleVar.a(view);
        }
        if (pe3Var.b == ci9Var) {
            pe3Var.b = null;
        } else {
            if (pe3Var.a != ci9Var) {
                return false;
            }
            pe3Var.a = null;
        }
        X(view);
        d(ci9Var);
        return true;
    }

    @Override // re3
    public final long L() {
        return 0L;
    }

    @Override // re3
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
    public final void S(final ci9 ci9Var, qe3 qe3Var, boolean z) {
        ci9 ci9Var2;
        wd2 wd2Var;
        int i;
        pd2 pd2Var;
        boolean z2;
        float f;
        boolean z3;
        final qc2 qc2Var;
        final pd2 pd2Var2;
        wd2 wd2Var2;
        final byte b;
        final wd2 wd2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = qe3Var.c;
        int i3 = qe3Var.e;
        View view = ci9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(ci9Var);
        final qc2 qc2Var2 = (qc2) qe3Var;
        if (this.F != null) {
            if (view instanceof as0) {
                as0 as0Var = (as0) view;
                float translationY = as0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new nc2(this, as0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof baf) {
                baf bafVar = (baf) view;
                float translationY2 = bafVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new nc2(this, bafVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            ci9Var2 = ci9Var;
            if (z) {
                i63 i63Var = this.o;
                if (i63Var != null) {
                    animatorSet.setInterpolator(i63Var);
                }
            } else {
                animatorSet.setInterpolator(i63.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new or1(this, ci9Var2, i4, view));
            animatorSet.start();
            this.J.put(ci9Var2, animatorSet);
        }
        if (view instanceof pd2) {
            final pd2 pd2Var3 = (pd2) view;
            final wd2 transitionParams = pd2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(pd2Var3, pd2Var3.Ae, 0.0f));
            if (qc2Var2.n) {
                pd2Var3.M3(qc2Var2.o, qc2Var2.p, qc2Var2.q, qc2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = pd2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : pd2Var3.getCurrentMessagesGroup().m.n;
                final float o2 = pd2Var3.getCurrentMessagesGroup() == null ? pd2Var3.o2() : pd2Var3.getCurrentMessagesGroup().c;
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
                        iArr[i5] = pd2Var3.getPhotoImage().a1[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: hc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        qc2 qc2Var3 = qc2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = qc2Var3.o * f3;
                        wd2 wd2Var4 = transitionParams;
                        float f5 = (wd2Var4.n0 * floatValue) + f4;
                        float f6 = (wd2Var4.o0 * floatValue) + (qc2Var3.p * f3);
                        float f7 = (wd2Var4.p0 * floatValue) + (qc2Var3.q * f3);
                        float f8 = (wd2Var4.q0 * floatValue) + (qc2Var3.r * f3);
                        boolean z5 = z4;
                        pd2 pd2Var4 = pd2Var3;
                        if (z5) {
                            float f9 = (o2 * floatValue) + (f2 * f3);
                            wd2Var4.v0 = f9;
                            if (pd2Var4.getCurrentMessagesGroup() != null) {
                                pd2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (wd2Var4.C0) {
                            ImageReceiver photoImage = pd2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = wd2Var4.B0;
                            photoImage.p0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        pd2Var4.M3(f5, f6, f7, f8);
                        ci9Var.a.invalidate();
                    }
                };
                wd2Var = transitionParams;
                pd2Var = pd2Var3;
                ci9Var2 = ci9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                wd2Var = transitionParams;
                i = 2;
                pd2Var = pd2Var3;
                ci9Var2 = ci9Var;
                z2 = false;
            }
            if (qc2Var2.v == 0 && qc2Var2.t == 0 && qc2Var2.u == 0 && qc2Var2.s == 0) {
                f = 0.0f;
                wd2Var.l0 = 0.0f;
                wd2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                ch9 ch9Var = this.G;
                ch9Var.setClipChildren(z2);
                ch9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = qc2Var2.l;
                int i7 = qc2Var2.s;
                if (z5) {
                    wd2Var.l0 = -i7;
                    wd2Var.m0 = -qc2Var2.t;
                } else {
                    wd2Var.l0 = (-i7) - pd2Var.getAnimationOffsetX();
                    wd2Var.m0 = (-qc2Var2.t) - pd2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new tl(qc2Var2, wd2Var, pd2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                qc2Var2.j = z3;
            }
            if (qc2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                wd2 wd2Var4 = wd2Var;
                final wb7 wb7Var = currentMessagesGroup.m;
                final ch9 ch9Var2 = (ch9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                wd2Var2 = wd2Var4;
                final float f4 = f;
                qc2Var = qc2Var2;
                pd2Var2 = pd2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ic2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        qc2 qc2Var3 = qc2Var;
                        wb7 wb7Var2 = wb7.this;
                        wb7Var2.f = qc2Var3.f * floatValue;
                        wb7Var2.h = qc2Var3.g * floatValue;
                        wb7Var2.e = qc2Var3.h * floatValue;
                        wb7Var2.g = qc2Var3.i * floatValue;
                        if (z6) {
                            wb7Var2.n = sh4.z(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        ch9 ch9Var3 = ch9Var2;
                        if (ch9Var3 != null) {
                            ch9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new sz0(wb7Var, (byte) 25));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                qc2Var = qc2Var2;
                pd2Var2 = pd2Var;
                wd2Var2 = wd2Var;
                b = 0;
            }
            if (qc2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                wd2Var3 = wd2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        pd2 pd2Var4 = pd2Var2;
                        wd2 wd2Var5 = wd2Var3;
                        switch (b4) {
                            case 0:
                                wd2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                pd2Var4.invalidate();
                                break;
                            default:
                                wd2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                pd2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                wd2Var3 = wd2Var2;
            }
            if (qc2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                wd2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        pd2 pd2Var4 = pd2Var2;
                        wd2 wd2Var5 = wd2Var3;
                        switch (b4) {
                            case 0:
                                wd2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                pd2Var4.invalidate();
                                break;
                            default:
                                wd2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                pd2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            ci9Var2 = ci9Var;
            if (view instanceof pm1) {
                pm1 pm1Var = (pm1) view;
                om1 transitionParams2 = pm1Var.getTransitionParams();
                if (qc2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new rl(transitionParams2, pm1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new or1(this, ci9Var2, i4, view));
        animatorSet.start();
        this.J.put(ci9Var2, animatorSet);
    }

    public final void T() {
        hle hleVar;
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
        if (this.K.isEmpty() || (hleVar = (hle) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = hleVar.c;
        if (hleVar.e) {
            return;
        }
        hleVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            gle gleVar = (gle) obj2;
            Runnable runnable = gleVar.d;
            if (runnable != null) {
                hle.b(runnable);
                gleVar.d = null;
            }
        }
        arrayList2.clear();
        fle fleVar = hleVar.a;
        if (fleVar != null) {
            fleVar.g();
        }
        Runnable runnable2 = hleVar.d;
        if (runnable2 != null) {
            hleVar.d = null;
            hle.b(runnable2);
        }
    }

    public final void U(xb7 xb7Var) {
        if (xb7Var == null) {
            return;
        }
        ArrayList arrayList = xb7Var.d;
        wb7 wb7Var = xb7Var.m;
        if (arrayList.size() == 0) {
            wb7Var.i = true;
            return;
        }
        if (wb7Var.b == 0 && wb7Var.d == 0 && wb7Var.a == 0 && wb7Var.c == 0) {
            ch9 ch9Var = this.G;
            int childCount = ch9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = ch9Var.getChildAt(i);
                if (childAt instanceof pd2) {
                    pd2 pd2Var = (pd2) childAt;
                    dc7 messageObject = pd2Var.getMessageObject();
                    if (pd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        wb7Var.b = pd2Var.getBackgroundDrawableTop() + pd2Var.getPaddingTop() + pd2Var.getTop();
                        wb7Var.d = pd2Var.getBackgroundDrawableBottom() + pd2Var.getPaddingTop() + pd2Var.getTop();
                        wb7Var.a = pd2Var.getBackgroundDrawableLeft() + pd2Var.getLeft();
                        wb7Var.c = pd2Var.getBackgroundDrawableRight() + pd2Var.getLeft();
                        wb7Var.o = pd2Var.o2();
                        wb7Var.k = pd2Var.Y2();
                        wb7Var.l = pd2Var.X2();
                        wb7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(xb7Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof as0;
        ch9 ch9Var = this.G;
        if (z) {
            int measuredHeight = (ch9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((as0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof baf) {
            int measuredHeight2 = (ch9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((baf) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof pd2) {
            pd2 pd2Var = (pd2) view;
            pd2Var.getTransitionParams().e();
            pd2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof pm1)) {
                view.setTranslationX(0.0f);
                return;
            }
            om1 transitionParams = ((pm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void Y(lo1 lo1Var, wm1 wm1Var) {
        this.T = lo1Var;
        this.U = wm1Var;
    }

    public final boolean Z(View view) {
        ci9 W;
        if (this.N || (W = this.G.W(view)) == null) {
            return false;
        }
        return this.q.contains(W) || this.y.contains(W);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005c A[LOOP:3: B:30:0x0056->B:32:0x005c, LOOP_END] */
    @Override // zva, lh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(ci9 ci9Var, ua9 ua9Var, ua9 ua9Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(ci9Var, ua9Var, ua9Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((ci9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (!V((ci9) arrayList.get(i3))) {
                    }
                }
                i = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    i += ((ci9) arrayList.get(i4)).a.getHeight();
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((ci9) arrayList.get(i5)).a.setTranslationY(i);
                }
            }
            i = 0;
            while (i5 < arrayList.size()) {
            }
        }
        return a;
    }

    public final boolean a0(View view) {
        ci9 W = this.G.W(view);
        if (W != null) {
            return this.p.contains(W) || this.A.contains(W);
        }
        return false;
    }

    @Override // re3, lh9
    public final boolean c(ci9 ci9Var, List list) {
        return (ci9Var.a instanceof as0) || super.c(ci9Var, list);
    }

    @Override // re3, lh9
    public final void f(ci9 ci9Var) {
        hle hleVar;
        Animator animator = (Animator) this.J.remove(ci9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ci9Var.a;
        if (this.K.contains(view) && (hleVar = (hle) this.U.run()) != null) {
            hleVar.a(view);
        }
        if (this.A.remove(ci9Var)) {
            view.setVisibility(0);
            d(ci9Var);
        }
        super.f(ci9Var);
        X(view);
    }

    @Override // re3, lh9
    public void g() {
        if (z21.a) {
            ug4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xb7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        tb2 tb2Var = this.P;
        if (tb2Var != null) {
            tb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            qe3 qe3Var = (qe3) arrayList2.get(size2);
            X(qe3Var.a.a);
            v(qe3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            ci9 ci9Var = (ci9) arrayList3.get(size3);
            X(ci9Var.a);
            d(ci9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            ci9 ci9Var2 = (ci9) arrayList4.get(size4);
            X(ci9Var2.a);
            u(ci9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((pe3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    qe3 qe3Var2 = (qe3) arrayList7.get(size7);
                    X(qe3Var2.a.a);
                    v(qe3Var2.a);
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
                    ci9 ci9Var3 = (ci9) arrayList9.get(size9);
                    X(ci9Var3.a);
                    u(ci9Var3);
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
                    I((pe3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                ci9 ci9Var4 = (ci9) arrayList12.remove(size12);
                ci9Var4.a.setVisibility(0);
                X(ci9Var4.a);
                d(ci9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // lh9
    public final long i() {
        return 250L;
    }

    @Override // lh9
    public final long j() {
        return 250L;
    }

    @Override // lh9
    public final ua9 l(zh9 zh9Var, ci9 ci9Var, int i, List list) {
        ua9 l = super.l(zh9Var, ci9Var, i, list);
        View view = ci9Var.a;
        if (!(view instanceof pd2)) {
            return l;
        }
        pc2 pc2Var = new pc2((byte) 4);
        pc2Var.b = l.b;
        pc2Var.c = l.c;
        wd2 transitionParams = ((pd2) view).getTransitionParams();
        pc2Var.e = transitionParams.b;
        pc2Var.f = transitionParams.c;
        pc2Var.g = transitionParams.d;
        pc2Var.h = transitionParams.e;
        return pc2Var;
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
    @Override // re3, lh9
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
        wm1 wm1Var;
        int i5;
        ArrayList arrayList6;
        xb7 currentMessagesGroup;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList7;
        dc7 messageObject;
        lo1 lo1Var;
        int i6;
        int i7;
        boolean z12;
        yv1 yv1Var;
        Runnable runnable;
        be7 be7Var;
        int i8;
        rc2 rc2Var = this;
        ArrayList arrayList8 = rc2Var.p;
        boolean isEmpty = arrayList8.isEmpty();
        ArrayList arrayList9 = rc2Var.r;
        boolean isEmpty2 = arrayList9.isEmpty();
        ArrayList arrayList10 = rc2Var.s;
        boolean isEmpty3 = arrayList10.isEmpty();
        ArrayList arrayList11 = rc2Var.q;
        boolean isEmpty4 = arrayList11.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z13 = rc2Var.N;
        ch9 ch9Var = rc2Var.G;
        if (z13) {
            z = false;
            for (0; i8 < arrayList11.size(); i8 + 1) {
                if (rc2Var.Q) {
                    i8 = ((ci9) arrayList11.get(i8)).c() != (ch9Var.getAdapter() == null ? 0 : ch9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((ci9) arrayList11.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
            for (int i9 = 0; i9 < arrayList11.size(); i9++) {
                if (!V((ci9) arrayList11.get(i9))) {
                }
            }
            rc2Var.W();
            ArrayList arrayList12 = rc2Var.y;
            float f = 1.0f;
            if (z) {
                boolean isEmpty5 = arrayList8.isEmpty();
                boolean isEmpty6 = arrayList9.isEmpty();
                boolean isEmpty7 = arrayList10.isEmpty();
                boolean isEmpty8 = arrayList11.isEmpty();
                if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                    boolean z14 = (rc2Var.U == null || (lo1Var = rc2Var.T) == null || !((Boolean) lo1Var.run()).booleanValue()) ? false : true;
                    ArrayList arrayList13 = rc2Var.K;
                    ArrayList arrayList14 = rc2Var.A;
                    ArrayList arrayList15 = arrayList13;
                    ArrayList arrayList16 = rc2Var.S;
                    if (z14) {
                        boolean z15 = true;
                        int i10 = 0;
                        LongSparseArray longSparseArray = null;
                        while (i10 < arrayList8.size()) {
                            ci9 ci9Var = (ci9) arrayList8.get(i10);
                            if (arrayList16.contains(ci9Var)) {
                                z9 = isEmpty6;
                                View view = ci9Var.a;
                                z10 = isEmpty7;
                                if ((view instanceof pd2) && ((pd2) view).getCurrentMessagesGroup() != null && (messageObject = ((pd2) ci9Var.a).getMessageObject()) != null && messageObject.h1() != 0) {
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
                                    arrayList16.remove(ci9Var);
                                    arrayList8.remove(i10);
                                    i10--;
                                    arrayList17.add(ci9Var);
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
                                    View view2 = ((ci9) arrayList19.get(0)).a;
                                    if (!(view2 instanceof pd2) || (currentMessagesGroup = ((pd2) view2).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                        if (z21.a) {
                                            ug4.b("animate remove group impl with thanos");
                                        }
                                        arrayList14.addAll(arrayList19);
                                        hle hleVar = (hle) rc2Var.U.run();
                                        for (int i12 = 0; i12 < arrayList19.size(); i12++) {
                                        }
                                        ArrayList arrayList20 = new ArrayList();
                                        i5 = i11;
                                        for (int i13 = 0; i13 < arrayList19.size(); i13++) {
                                            arrayList20.add(((ci9) arrayList19.get(i13)).a);
                                        }
                                        ip1 ip1Var = new ip1((Object) rc2Var, (Object) arrayList20, (Object) arrayList19, (byte) 18);
                                        fle fleVar = hleVar.a;
                                        if (fleVar != null) {
                                            fleVar.d(arrayList20, ip1Var);
                                            Choreographer.getInstance().postFrameCallback(hleVar.b);
                                        } else {
                                            hleVar.c.add(new gle(arrayList20, ip1Var));
                                        }
                                        arrayList6 = arrayList15;
                                        arrayList6.add((View) arrayList20.get(0));
                                        ch9Var.I0();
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
                                hashMap = rc2Var.J;
                                if (i < size) {
                                    break;
                                }
                                Object obj = arrayList8.get(i);
                                int i14 = i + 1;
                                ci9 ci9Var2 = (ci9) obj;
                                boolean z17 = (arrayList16.remove(ci9Var2) && z14) ? b : false;
                                if (z21.a) {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                    ug4.b("animate remove impl ".concat(z17 ? " with thanos" : ""));
                                } else {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                }
                                View view3 = ci9Var2.a;
                                arrayList14.add(ci9Var2);
                                if (!z17 || (wm1Var = rc2Var.U) == null) {
                                    z8 = z5;
                                    Property property = View.ALPHA;
                                    arrayList4 = arrayList2;
                                    float[] fArr = new float[2];
                                    fArr[0] = view3.getAlpha();
                                    fArr[b] = 0.0f;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, fArr);
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                    ofFloat.setDuration(rc2Var.d);
                                    ofFloat.addListener(new mc2(rc2Var, view3, ci9Var2));
                                    hashMap.put(ci9Var2, ofFloat);
                                    ofFloat.start();
                                } else {
                                    hle hleVar2 = (hle) wm1Var.run();
                                    z8 = z5;
                                    ip1 ip1Var2 = new ip1((Object) rc2Var, (Object) view3, (Object) ci9Var2, (byte) 19);
                                    fle fleVar2 = hleVar2.a;
                                    if (fleVar2 != null) {
                                        fleVar2.b(1.0f, view3, ip1Var2);
                                        Choreographer.getInstance().postFrameCallback(hleVar2.b);
                                    } else {
                                        hleVar2.c.add(new gle(view3, ip1Var2));
                                    }
                                    arrayList2.add(view3);
                                    arrayList4 = arrayList2;
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                }
                                ch9Var.I0();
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
                                rc2Var.u.add(arrayList21);
                                arrayList9.clear();
                                p6 p6Var = new p6(rc2Var, arrayList21, z16, b);
                                if (!rc2Var.C || isEmpty5) {
                                    p6Var.run();
                                } else {
                                    View view4 = ((qe3) arrayList21.get(0)).a.a;
                                    WeakHashMap weakHashMap = cif.a;
                                    view4.postOnAnimationDelayed(p6Var, 0L);
                                }
                            }
                            if (!z3) {
                                ArrayList arrayList22 = new ArrayList();
                                arrayList22.addAll(arrayList10);
                                rc2Var.v.add(arrayList22);
                                arrayList10.clear();
                                trg trgVar = new trg(rc2Var, arrayList22, false, (byte) 4);
                                if (!rc2Var.C || isEmpty5) {
                                    trgVar.run();
                                } else {
                                    View view5 = ((pe3) arrayList22.get(0)).a.a;
                                    WeakHashMap weakHashMap2 = cif.a;
                                    view5.postOnAnimationDelayed(trgVar, 0L);
                                }
                            }
                            if (!z7) {
                                ArrayList arrayList23 = new ArrayList();
                                arrayList23.addAll(arrayList11);
                                arrayList11.clear();
                                Collections.sort(arrayList23, new ua((byte) 23));
                                int i15 = 0;
                                for (int size2 = arrayList23.size(); i15 < size2; size2 = i2) {
                                    int i16 = i15 + 1;
                                    ci9 ci9Var3 = (ci9) arrayList23.get(i15);
                                    if (z21.a) {
                                        ug4.b("animate add impl");
                                    }
                                    View view6 = ci9Var3.a;
                                    ArrayList arrayList24 = arrayList;
                                    arrayList24.add(ci9Var3);
                                    if (ci9Var3 == rc2Var.O) {
                                        view6.setAlpha(1.0f);
                                    }
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    if (view6 instanceof pd2) {
                                        pd2 pd2Var = (pd2) view6;
                                        if (pd2Var.getAnimationOffsetX() != 0.0f) {
                                            animatorSet.playTogether(ObjectAnimator.ofFloat(pd2Var, pd2Var.Ae, pd2Var.getAnimationOffsetX(), 0.0f));
                                        }
                                        pd2Var.setPivotX(((pd2Var.getBackgroundDrawableRight() - pd2Var.getBackgroundDrawableLeft()) / 2.0f) + pd2Var.getBackgroundDrawableLeft());
                                        view6.animate().translationY(0.0f).setDuration(rc2Var.c).start();
                                    } else {
                                        view6.animate().translationX(0.0f).translationY(0.0f).setDuration(rc2Var.c).start();
                                    }
                                    boolean z18 = !V(ci9Var3);
                                    long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view6.getBottom() / ch9Var.getMeasuredHeight()))) * 100.0f);
                                    if (!(view6 instanceof pd2)) {
                                        i2 = size2;
                                    } else if (ci9Var3 == rc2Var.O) {
                                        tb2 tb2Var = rc2Var.P;
                                        if (tb2Var != null) {
                                            tb2Var.h.setAlpha(0.0f);
                                        }
                                        ch9Var.setClipChildren(false);
                                        final pd2 pd2Var2 = (pd2) view6;
                                        View view7 = (View) rc2Var.P.getParent();
                                        float x = view7.getX() + rc2Var.P.getX() + rc2Var.P.h.getX();
                                        float y = view7.getY() + rc2Var.P.getY() + rc2Var.P.h.getY();
                                        float x2 = pd2Var2.getX() + ch9Var.getX() + pd2Var2.getPhotoImage().O0;
                                        float y2 = pd2Var2.getY() + ch9Var.getY() + pd2Var2.getPhotoImage().P0;
                                        final float width = rc2Var.P.h.getWidth();
                                        final float height = rc2Var.P.h.getHeight();
                                        final float f2 = pd2Var2.getPhotoImage().Q0;
                                        final float f3 = pd2Var2.getPhotoImage().R0;
                                        final float f4 = x - x2;
                                        final float f5 = y - y2;
                                        final float f6 = pd2Var2.getPhotoImage().O0;
                                        final float f7 = pd2Var2.getPhotoImage().P0;
                                        pd2Var2.getTransitionParams().g0 = true;
                                        pd2Var2.getTransitionParams().M1 = true;
                                        pd2Var2.getPhotoImage().g0(f6 + f4, f6 + f5, width, height);
                                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kc2
                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                pd2 pd2Var3 = pd2.this;
                                                pd2Var3.getTransitionParams().N1 = floatValue;
                                                if (pd2Var3.getTransitionParams().N1 > 1.0f) {
                                                    pd2Var3.getTransitionParams().N1 = 1.0f;
                                                }
                                                float f8 = 1.0f - floatValue;
                                                pd2Var3.getPhotoImage().g0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                                pd2Var3.invalidate();
                                            }
                                        });
                                        i2 = size2;
                                        rc2Var = this;
                                        ofFloat2.addListener(new lc2(rc2Var, pd2Var2, f6, f7, f2, f3));
                                        animatorSet.play(ofFloat2);
                                        max = max;
                                        z18 = false;
                                    } else {
                                        i2 = size2;
                                        xb7 currentMessagesGroup2 = ((pd2) view6).getCurrentMessagesGroup();
                                        if (currentMessagesGroup2 != null) {
                                            Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                            HashMap hashMap2 = rc2Var.M;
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
                                    if (ci9Var3 == rc2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new mc2(rc2Var, ci9Var3, view6));
                                    hashMap.put(ci9Var3, animatorSet);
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
                        hashMap = rc2Var.J;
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
                        View view8 = ((ci9) arrayList11.get(i6)).a;
                        if (view8 instanceof pd2) {
                            pd2 pd2Var3 = (pd2) view8;
                            i6 = (pd2Var3.getCurrentPosition() != null && (pd2Var3.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                        }
                        i17 += ((ci9) arrayList11.get(i6)).a.getHeight();
                    }
                    int size3 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj2 = arrayList8.get(i18);
                        i18++;
                        rc2Var.D((ci9) obj2);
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
                            qe3 qe3Var = (qe3) obj3;
                            rc2Var.S(qe3Var.a, qe3Var, false);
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
                            ci9 ci9Var4 = (ci9) arrayList26.get(i20);
                            View view9 = ci9Var4.a;
                            ViewPropertyAnimator animate = view9.animate();
                            arrayList12.add(ci9Var4);
                            view9.setTranslationY(i17);
                            View view10 = ci9Var4.a;
                            view10.setScaleX(f);
                            view10.setScaleY(f);
                            pd2 pd2Var4 = view10 instanceof pd2 ? (pd2) view10 : null;
                            if (pd2Var4 == null || !pd2Var4.getTransitionParams().y0) {
                                view10.setAlpha(f);
                            }
                            yv1 yv1Var2 = rc2Var.F;
                            if (yv1Var2 != null) {
                                ArrayList arrayList27 = yv1Var2.P4;
                                if (pd2Var4 != null && arrayList27.contains(pd2Var4.getMessageObject())) {
                                    arrayList27.remove(pd2Var4.getMessageObject());
                                    ts1 ts1Var = yv1Var2.e0;
                                    if (ts1Var.j0 == null || !((be7Var = ts1Var.P0) == null || be7Var.x0)) {
                                        i7 = size5;
                                    } else {
                                        i7 = size5;
                                        if (System.currentTimeMillis() - ts1Var.Q0 > 300) {
                                            z12 = true;
                                            ts1Var.Q0 = -1L;
                                            if (z12) {
                                                if (dc7.f5(pd2Var4.getMessageObject().k)) {
                                                    if (Math.abs(view9.getTranslationY()) < view9.getMeasuredHeight() * 3.0f) {
                                                        new yof(pd2Var4, yv1Var2.e0, rc2Var.G, yv1Var2.va, rc2Var.R).f.start();
                                                    }
                                                } else if (apa.o() != 0 && Math.abs(view9.getTranslationY()) < ch9Var.getMeasuredHeight()) {
                                                    yv1Var = yv1Var2;
                                                    ValueAnimator valueAnimator = new hje(pd2Var4, yv1Var2, rc2Var.G, yv1Var2.va, rc2Var.R).d;
                                                    if (valueAnimator != null) {
                                                        valueAnimator.start();
                                                    }
                                                    ts1 ts1Var2 = yv1Var.e0;
                                                    runnable = ts1Var2.j0;
                                                    if (runnable != null) {
                                                        nm.r(runnable);
                                                        ts1Var2.k0 = true;
                                                        ts1Var2.j0.run();
                                                        ts1Var2.j0 = null;
                                                    }
                                                }
                                                yv1Var = yv1Var2;
                                                ts1 ts1Var22 = yv1Var.e0;
                                                runnable = ts1Var22.j0;
                                                if (runnable != null) {
                                                }
                                            }
                                            animate.translationY(0.0f).setDuration(250L).setInterpolator(rc2Var.o).setListener(new d22(rc2Var, ci9Var4, view9, animate, (byte) 1)).start();
                                            i17 = i17;
                                            i20 = i21;
                                            f = 1.0f;
                                        }
                                    }
                                    z12 = false;
                                    ts1Var.Q0 = -1L;
                                    if (z12) {
                                    }
                                    animate.translationY(0.0f).setDuration(250L).setInterpolator(rc2Var.o).setListener(new d22(rc2Var, ci9Var4, view9, animate, (byte) 1)).start();
                                    i17 = i17;
                                    i20 = i21;
                                    f = 1.0f;
                                }
                            }
                            i7 = size5;
                            animate.translationY(0.0f).setDuration(250L).setInterpolator(rc2Var.o).setListener(new d22(rc2Var, ci9Var4, view9, animate, (byte) 1)).start();
                            i17 = i17;
                            i20 = i21;
                            f = 1.0f;
                        }
                        arrayList26.clear();
                    }
                }
            }
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat3.addUpdateListener(new jt1(rc2Var, (byte) 9));
            ofFloat3.setDuration(rc2Var.d + 250);
            ofFloat3.start();
        }
        z = false;
        rc2Var.W();
        ArrayList arrayList122 = rc2Var.y;
        float f8 = 1.0f;
        if (z) {
        }
        ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat32.addUpdateListener(new jt1(rc2Var, (byte) 9));
        ofFloat32.setDuration(rc2Var.d + 250);
        ofFloat32.start();
    }

    @Override // re3, zva
    public final void p(ci9 ci9Var) {
        R(ci9Var);
        View view = ci9Var.a;
        view.setAlpha(0.0f);
        if (V(ci9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof pd2) {
            ((pd2) view).getTransitionParams().i = true;
        }
        this.q.add(ci9Var);
    }

    @Override // re3, zva
    public final boolean q(ci9 ci9Var, ci9 ci9Var2, ua9 ua9Var, int i, int i2, int i3, int i4) {
        if (ci9Var == ci9Var2) {
            return r(ci9Var, ua9Var, i, i2, i3, i4);
        }
        View view = ci9Var.a;
        float animationOffsetX = view instanceof pd2 ? ((pd2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(ci9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof pd2) {
            ((pd2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = ci9Var2.a;
        R(ci9Var2);
        if (view2 instanceof pd2) {
            ((pd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new pe3(ci9Var, ci9Var2, i, i2, i3, i4));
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
    @Override // re3, zva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(ci9 ci9Var, ua9 ua9Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        pd2 pd2Var;
        pm1 pm1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        xb7 xb7Var;
        int i7;
        boolean c4;
        View view2 = ci9Var.a;
        if (view2 instanceof pd2) {
            pd2 pd2Var2 = (pd2) view2;
            translationX = i + ((int) pd2Var2.getAnimationOffsetX());
            i5 = pd2Var2.getTransitionParams().v2 != pd2Var2.getTopMediaOffset() ? (pd2Var2.getTransitionParams().v2 - pd2Var2.getTopMediaOffset()) + i2 : i2;
            pd2Var = pd2Var2;
            pm1Var = null;
        } else if (view2 instanceof pm1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            pm1Var = (pm1) view2;
            pd2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            pd2Var = null;
            pm1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (pd2Var != null) {
            float f7 = pd2Var.getPhotoImage().O0;
            float f8 = pd2Var.getPhotoImage().P0;
            float f9 = pd2Var.getPhotoImage().Q0;
            float f10 = pd2Var.getPhotoImage().R0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = pd2Var.getPhotoImage().a1[i9];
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
        R(ci9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        pm1 pm1Var2 = pm1Var;
        qc2 qc2Var = new qc2(ci9Var, i8, translationY, i3, i4);
        if (pd2Var != null) {
            wd2 transitionParams = pd2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                pd2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = ua9Var instanceof pc2;
            ch9 ch9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = pd2Var.getPhotoImage();
                view = view2;
                pc2 pc2Var = (pc2) ua9Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || pc2Var.h == f || pc2Var.g == f) ? false : true;
                qc2Var.n = z3;
                if (z3) {
                    ch9Var.setClipChildren(false);
                    ch9Var.invalidate();
                    transitionParams.g0 = true;
                    if (pd2Var.getMessageObject().u4()) {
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
                    float f13 = pc2Var.e;
                    if (f12 == f13 && transitionParams.o0 == pc2Var.f && transitionParams.q0 == pc2Var.h && transitionParams.p0 == pc2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        qc2Var.n = false;
                    } else {
                        qc2Var.o = f13;
                        qc2Var.p = pc2Var.f;
                        qc2Var.q = pc2Var.g;
                        qc2Var.r = pc2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            wb7 wb7Var = currentMessagesGroup.m;
                            boolean z5 = wb7Var.o;
                            if (z4 != z5) {
                                wb7Var.n = z5 ? 1.0f : f;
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
                        pd2Var.M3(qc2Var.o, qc2Var.p, qc2Var.q, qc2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((c4 = pd2Var.getMessageObject().c4())) {
                        qc2Var.v = pd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        qc2Var.u = pd2Var.getBackgroundDrawableTop() - rect.top;
                        if (pd2Var.g7 == transitionParams.F0) {
                            qc2Var.s = pd2Var.getBackgroundDrawableLeft() - rect.left;
                            qc2Var.t = pd2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (c4) {
                            qc2Var.s = pd2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            qc2Var.t = pd2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        qc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -qc2Var.s;
                        transitionParams.i0 = -qc2Var.t;
                        transitionParams.k0 = -qc2Var.u;
                        transitionParams.j0 = -qc2Var.v;
                        ch9Var.setClipChildren(false);
                        ch9Var.invalidate();
                    } else {
                        qc2Var.v = pd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        qc2Var.u = pd2Var.getBackgroundDrawableTop() - rect.top;
                        if (pd2Var.g7 == transitionParams.F0) {
                        }
                        qc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -qc2Var.s;
                        transitionParams.i0 = -qc2Var.t;
                        transitionParams.k0 = -qc2Var.u;
                        transitionParams.j0 = -qc2Var.v;
                        ch9Var.setClipChildren(false);
                        ch9Var.invalidate();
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
                    ch9 ch9Var2 = (ch9) view.getParent();
                    wb7 wb7Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < ch9Var2.getChildCount()) {
                        View childAt = ch9Var2.getChildAt(i15);
                        if (childAt instanceof pd2) {
                            pd2 pd2Var3 = (pd2) childAt;
                            if (pd2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !pd2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = pd2Var3.getBackgroundDrawableLeft() + pd2Var3.getLeft();
                                xb7Var = currentMessagesGroup;
                                int backgroundDrawableRight = pd2Var3.getBackgroundDrawableRight() + pd2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = pd2Var3.getBackgroundDrawableTop() + pd2Var3.getPaddingTop() + pd2Var3.getTop();
                                int backgroundDrawableBottom = pd2Var3.getBackgroundDrawableBottom() + pd2Var3.getPaddingTop() + pd2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (pd2Var3.getTransitionParams().w0 || wb7Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = xb7Var;
                            }
                        }
                        xb7Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = xb7Var;
                    }
                    wb7Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        qc2Var.j = false;
                        wb7Var2.j = false;
                    } else {
                        int i20 = (-i16) + wb7Var2.b;
                        qc2Var.f = i20;
                        int i21 = (-i17) + wb7Var2.d;
                        qc2Var.g = i21;
                        int i22 = (-i18) + wb7Var2.a;
                        qc2Var.h = i22;
                        int i23 = (-i19) + wb7Var2.c;
                        qc2Var.i = i23;
                        qc2Var.j = true;
                        wb7Var2.j = true;
                        wb7Var2.f = i20;
                        wb7Var2.h = i21;
                        wb7Var2.e = i22;
                        wb7Var2.g = i23;
                        wb7Var2.n = wb7Var2.o ? 1.0f : f;
                        ch9Var2.setClipChildren(false);
                        ch9Var2.invalidate();
                    }
                    wb7Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(pd2Var.getMessageObject().j1());
            HashMap hashMap = this.H;
            xb7 xb7Var2 = (xb7) hashMap.get(valueOf);
            if (xb7Var2 != null) {
                wb7 wb7Var3 = xb7Var2.m;
                hashMap.remove(Integer.valueOf(pd2Var.getMessageObject().j1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = pd2Var.getBackgroundDrawableLeft() + pd2Var.getLeft();
                    int backgroundDrawableRight2 = pd2Var.getBackgroundDrawableRight() + pd2Var.getLeft();
                    int backgroundDrawableTop2 = pd2Var.getBackgroundDrawableTop() + pd2Var.getPaddingTop() + pd2Var.getTop();
                    int backgroundDrawableBottom2 = pd2Var.getBackgroundDrawableBottom() + pd2Var.getPaddingTop() + pd2Var.getTop();
                    qc2Var.w = true;
                    transitionParams.x0 = true;
                    qc2Var.s = backgroundDrawableLeft2 - wb7Var3.a;
                    qc2Var.t = backgroundDrawableRight2 - wb7Var3.c;
                    qc2Var.u = backgroundDrawableTop2 - wb7Var3.b;
                    qc2Var.v = backgroundDrawableBottom2 - wb7Var3.d;
                    qc2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - pd2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-qc2Var.t) - pd2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-qc2Var.u) - pd2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-qc2Var.v) - pd2Var.getTranslationY());
                    transitionParams.D0 = true;
                    ch9Var.setClipChildren(false);
                    ch9Var.invalidate();
                } else {
                    wb7Var3.i = true;
                }
            }
            ub7 ub7Var = pd2Var.O;
            if (transitionParams.z0 != (pd2Var.I6 || pd2Var.M || (ub7Var != null && (ub7Var.l & 8) == 0 && pd2Var.N.i))) {
                z = true;
                qc2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            qc2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.N1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !qc2Var.n && !qc2Var.w && !qc2Var.j && !qc2Var.k && !qc2Var.l && !a) {
                v(ci9Var);
                return false;
            }
        } else if (pm1Var2 != null) {
            om1 transitionParams2 = pm1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean z7 = transitionParams2.a && transitionParams2.d.d0.a();
            qc2Var.m = z7;
            if (z7) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !z7) {
                v(ci9Var);
                return false;
            }
        } else if (view2 instanceof as0) {
            ((as0) view2).setAnimating(true);
        } else if (view2 instanceof baf) {
            ((baf) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(ci9Var);
            return false;
        }
        this.r.add(qc2Var);
        F();
        return true;
    }

    @Override // re3, zva
    public final void s(ci9 ci9Var, ua9 ua9Var) {
        if (z21.a) {
            ug4.b("animate remove");
        }
        super.s(ci9Var, ua9Var);
        View view = ci9Var.a;
        if (ua9Var != null) {
            int i = ua9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - ua9Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof pd2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            pd2 pd2Var = (pd2) view;
            if (left != 0) {
                pd2Var.setAnimationOffsetX(-left);
            }
            if (ua9Var instanceof pc2) {
                pc2 pc2Var = (pc2) ua9Var;
                pd2Var.M3(pc2Var.e, pc2Var.f, pc2Var.g, pc2Var.h);
            }
        }
    }
}
