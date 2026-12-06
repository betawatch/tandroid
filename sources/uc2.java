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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class uc2 extends ee3 {
    public static final n63 V = new n63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final gw1 F;
    public final ce9 G;
    public boolean N;
    public ef9 O;
    public sb2 P;
    public boolean Q;
    public final nvb R;
    public ho1 T;
    public sm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public uc2(gw1 gw1Var, ce9 ce9Var, nvb nvbVar) {
        this.R = nvbVar;
        this.F = gw1Var;
        this.G = ce9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override // ee3
    public final void B(ce3 ce3Var) {
        uc2 uc2Var;
        ce3 ce3Var2;
        ef9 ef9Var = ce3Var.a;
        View view = ef9Var == null ? null : ef9Var.a;
        ef9 ef9Var2 = ce3Var.b;
        View view2 = ef9Var2 != null ? ef9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(ce3Var.a);
            duration.translationX(ce3Var.e - ce3Var.c);
            duration.translationY(ce3Var.f - ce3Var.d);
            uc2Var = this;
            ce3Var2 = ce3Var;
            duration.alpha(0.0f).setListener(new rc2(uc2Var, ce3Var2, duration, view, (byte) 0)).start();
        } else {
            uc2Var = this;
            ce3Var2 = ce3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(ce3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new rc2(uc2Var, ce3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // ee3
    public final void C(ef9 ef9Var, de3 de3Var) {
        S(ef9Var, de3Var, false);
    }

    @Override // ee3
    public final boolean J(ce3 ce3Var, ef9 ef9Var) {
        avb avbVar;
        if (j21.a) {
            if4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(ef9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ef9Var.a;
        if (this.K.contains(view) && (avbVar = (avb) this.U.run()) != null) {
            avbVar.a(view);
        }
        if (ce3Var.b == ef9Var) {
            ce3Var.b = null;
        } else {
            if (ce3Var.a != ef9Var) {
                return false;
            }
            ce3Var.a = null;
        }
        W(view);
        d(ef9Var);
        return true;
    }

    @Override // ee3
    public final long L() {
        return 0L;
    }

    @Override // ee3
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
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(final ef9 ef9Var, de3 de3Var, boolean z) {
        ef9 ef9Var2;
        xd2 xd2Var;
        int i;
        qd2 qd2Var;
        boolean z2;
        float f;
        boolean z3;
        final tc2 tc2Var;
        final qd2 qd2Var2;
        xd2 xd2Var2;
        final byte b;
        final xd2 xd2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = de3Var.c;
        int i3 = de3Var.e;
        View view = ef9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(ef9Var);
        final tc2 tc2Var2 = (tc2) de3Var;
        if (this.F != null) {
            if (view instanceof hr0) {
                hr0 hr0Var = (hr0) view;
                float translationY = hr0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new qc2(this, hr0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof cjc) {
                cjc cjcVar = (cjc) view;
                float translationY2 = cjcVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new qc2(this, cjcVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            ef9Var2 = ef9Var;
            if (z) {
                n63 n63Var = this.o;
                if (n63Var != null) {
                    animatorSet.setInterpolator(n63Var);
                }
            } else {
                animatorSet.setInterpolator(n63.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new lr1(this, ef9Var2, i4, view));
            animatorSet.start();
            this.J.put(ef9Var2, animatorSet);
        }
        if (view instanceof qd2) {
            final qd2 qd2Var3 = (qd2) view;
            final xd2 transitionParams = qd2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(qd2Var3, qd2Var3.zd, 0.0f));
            if (tc2Var2.n) {
                qd2Var3.u3(tc2Var2.o, tc2Var2.p, tc2Var2.q, tc2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = qd2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : qd2Var3.getCurrentMessagesGroup().m.n;
                final float e2 = qd2Var3.getCurrentMessagesGroup() == null ? qd2Var3.e2() : qd2Var3.getCurrentMessagesGroup().c;
                if (f2 != e2) {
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
                        iArr[i5] = qd2Var3.getPhotoImage().X0[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: kc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        tc2 tc2Var3 = tc2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = tc2Var3.o * f3;
                        xd2 xd2Var4 = transitionParams;
                        float f5 = (xd2Var4.n0 * floatValue) + f4;
                        float f6 = (xd2Var4.o0 * floatValue) + (tc2Var3.p * f3);
                        float f7 = (xd2Var4.p0 * floatValue) + (tc2Var3.q * f3);
                        float f8 = (xd2Var4.q0 * floatValue) + (tc2Var3.r * f3);
                        boolean z5 = z4;
                        qd2 qd2Var4 = qd2Var3;
                        if (z5) {
                            float f9 = (e2 * floatValue) + (f2 * f3);
                            xd2Var4.v0 = f9;
                            if (qd2Var4.getCurrentMessagesGroup() != null) {
                                qd2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (xd2Var4.C0) {
                            ImageReceiver photoImage = qd2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = xd2Var4.B0;
                            photoImage.r0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        qd2Var4.u3(f5, f6, f7, f8);
                        ef9Var.a.invalidate();
                    }
                };
                xd2Var = transitionParams;
                qd2Var = qd2Var3;
                ef9Var2 = ef9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                xd2Var = transitionParams;
                i = 2;
                qd2Var = qd2Var3;
                ef9Var2 = ef9Var;
                z2 = false;
            }
            if (tc2Var2.v == 0 && tc2Var2.t == 0 && tc2Var2.u == 0 && tc2Var2.s == 0) {
                f = 0.0f;
                xd2Var.l0 = 0.0f;
                xd2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                ce9 ce9Var = this.G;
                ce9Var.setClipChildren(z2);
                ce9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = tc2Var2.l;
                int i7 = tc2Var2.s;
                if (z5) {
                    xd2Var.l0 = -i7;
                    xd2Var.m0 = -tc2Var2.t;
                } else {
                    xd2Var.l0 = (-i7) - qd2Var.getAnimationOffsetX();
                    xd2Var.m0 = (-tc2Var2.t) - qd2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new id(tc2Var2, xd2Var, qd2Var, i));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                tc2Var2.j = z3;
            }
            if (tc2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                xd2 xd2Var4 = xd2Var;
                final e97 e97Var = currentMessagesGroup.m;
                final ce9 ce9Var2 = (ce9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                xd2Var2 = xd2Var4;
                final float f4 = f;
                tc2Var = tc2Var2;
                qd2Var2 = qd2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: lc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        tc2 tc2Var3 = tc2Var;
                        e97 e97Var2 = e97.this;
                        e97Var2.f = tc2Var3.f * floatValue;
                        e97Var2.h = tc2Var3.g * floatValue;
                        e97Var2.e = tc2Var3.h * floatValue;
                        e97Var2.g = tc2Var3.i * floatValue;
                        if (z6) {
                            e97Var2.n = xg4.A(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        ce9 ce9Var3 = ce9Var2;
                        if (ce9Var3 != null) {
                            ce9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new f91((Object) e97Var, (byte) 23));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                tc2Var = tc2Var2;
                qd2Var2 = qd2Var;
                xd2Var2 = xd2Var;
                b = 0;
            }
            if (tc2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                xd2Var3 = xd2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        qd2 qd2Var4 = qd2Var2;
                        xd2 xd2Var5 = xd2Var3;
                        switch (b4) {
                            case 0:
                                xd2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                qd2Var4.invalidate();
                                break;
                            default:
                                xd2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                qd2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                xd2Var3 = xd2Var2;
            }
            if (tc2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                xd2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        qd2 qd2Var4 = qd2Var2;
                        xd2 xd2Var5 = xd2Var3;
                        switch (b4) {
                            case 0:
                                xd2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                qd2Var4.invalidate();
                                break;
                            default:
                                xd2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                qd2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            ef9Var2 = ef9Var;
            if (view instanceof km1) {
                km1 km1Var = (km1) view;
                jm1 transitionParams2 = km1Var.getTransitionParams();
                if (tc2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new zk(transitionParams2, km1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new lr1(this, ef9Var2, i4, view));
        animatorSet.start();
        this.J.put(ef9Var2, animatorSet);
    }

    public final void T() {
        avb avbVar;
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
        if (this.K.isEmpty() || (avbVar = (avb) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = avbVar.c;
        if (avbVar.e) {
            return;
        }
        avbVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            zub zubVar = (zub) obj2;
            Runnable runnable = zubVar.d;
            if (runnable != null) {
                avb.b(runnable);
                zubVar.d = null;
            }
        }
        arrayList2.clear();
        yub yubVar = avbVar.a;
        if (yubVar != null) {
            yubVar.g();
        }
        Runnable runnable2 = avbVar.d;
        if (runnable2 != null) {
            avbVar.d = null;
            avb.b(runnable2);
        }
    }

    public final void U(f97 f97Var) {
        if (f97Var == null) {
            return;
        }
        ArrayList arrayList = f97Var.d;
        e97 e97Var = f97Var.m;
        if (arrayList.size() == 0) {
            e97Var.i = true;
            return;
        }
        if (e97Var.b == 0 && e97Var.d == 0 && e97Var.a == 0 && e97Var.c == 0) {
            ce9 ce9Var = this.G;
            int childCount = ce9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = ce9Var.getChildAt(i);
                if (childAt instanceof qd2) {
                    qd2 qd2Var = (qd2) childAt;
                    k97 messageObject = qd2Var.getMessageObject();
                    if (qd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        e97Var.b = qd2Var.getBackgroundDrawableTop() + qd2Var.getPaddingTop() + qd2Var.getTop();
                        e97Var.d = qd2Var.getBackgroundDrawableBottom() + qd2Var.getPaddingTop() + qd2Var.getTop();
                        e97Var.a = qd2Var.getBackgroundDrawableLeft() + qd2Var.getLeft();
                        e97Var.c = qd2Var.getBackgroundDrawableRight() + qd2Var.getLeft();
                        e97Var.o = qd2Var.e2();
                        e97Var.k = qd2Var.J2();
                        e97Var.l = qd2Var.I2();
                        e97Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(f97Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof hr0;
        ce9 ce9Var = this.G;
        if (z) {
            int measuredHeight = (ce9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((hr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof cjc) {
            int measuredHeight2 = (ce9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((cjc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            qd2Var.getTransitionParams().e();
            qd2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof km1)) {
                view.setTranslationX(0.0f);
                return;
            }
            jm1 transitionParams = ((km1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void X(ho1 ho1Var, sm1 sm1Var) {
        this.T = ho1Var;
        this.U = sm1Var;
    }

    public final boolean Y(View view) {
        ef9 U;
        if (this.N || (U = this.G.U(view)) == null) {
            return false;
        }
        return this.q.contains(U) || this.y.contains(U);
    }

    public final boolean Z(View view) {
        ef9 U = this.G.U(view);
        if (U != null) {
            return this.p.contains(U) || this.A.contains(U);
        }
        return false;
    }

    @Override // rta, ne9
    public final boolean a(ef9 ef9Var, n79 n79Var, n79 n79Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(ef9Var, n79Var, n79Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((ef9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((ef9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((ef9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override // ee3, ne9
    public final void f(ef9 ef9Var) {
        avb avbVar;
        Animator animator = (Animator) this.J.remove(ef9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ef9Var.a;
        if (this.K.contains(view) && (avbVar = (avb) this.U.run()) != null) {
            avbVar.a(view);
        }
        if (this.A.remove(ef9Var)) {
            view.setVisibility(0);
            d(ef9Var);
        }
        super.f(ef9Var);
        W(view);
    }

    @Override // ee3, ne9
    public void g() {
        if (j21.a) {
            if4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((f97) obj).m.p = false;
        }
        arrayList.clear();
        T();
        sb2 sb2Var = this.P;
        if (sb2Var != null) {
            sb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            de3 de3Var = (de3) arrayList2.get(size2);
            W(de3Var.a.a);
            v(de3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            ef9 ef9Var = (ef9) arrayList3.get(size3);
            W(ef9Var.a);
            d(ef9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            ef9 ef9Var2 = (ef9) arrayList4.get(size4);
            W(ef9Var2.a);
            u(ef9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((ce3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    de3 de3Var2 = (de3) arrayList7.get(size7);
                    W(de3Var2.a.a);
                    v(de3Var2.a);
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
                    ef9 ef9Var3 = (ef9) arrayList9.get(size9);
                    W(ef9Var3.a);
                    u(ef9Var3);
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
                    I((ce3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                ef9 ef9Var4 = (ef9) arrayList12.remove(size12);
                ef9Var4.a.setVisibility(0);
                W(ef9Var4.a);
                d(ef9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // ne9
    public final long i() {
        return 250L;
    }

    @Override // ne9
    public final long j() {
        return 250L;
    }

    @Override // ne9
    public final n79 l(bf9 bf9Var, ef9 ef9Var, int i, List list) {
        n79 l = super.l(bf9Var, ef9Var, i, list);
        View view = ef9Var.a;
        if (!(view instanceof qd2)) {
            return l;
        }
        sc2 sc2Var = new sc2((byte) 4);
        sc2Var.b = l.b;
        sc2Var.c = l.c;
        xd2 transitionParams = ((qd2) view).getTransitionParams();
        sc2Var.e = transitionParams.b;
        sc2Var.f = transitionParams.c;
        sc2Var.g = transitionParams.d;
        sc2Var.h = transitionParams.e;
        return sc2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x047c A[EDGE_INSN: B:223:0x047c->B:224:0x047c BREAK  A[LOOP:9: B:192:0x03be->B:216:0x046f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01fc  */
    @Override // ee3, ne9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int size;
        int i;
        HashMap hashMap;
        int i2;
        boolean z6;
        ArrayList arrayList2;
        int i3;
        int i4;
        boolean z7;
        ArrayList arrayList3;
        ArrayList arrayList4;
        sm1 sm1Var;
        int i5;
        f97 currentMessagesGroup;
        boolean z8;
        boolean z9;
        ArrayList arrayList5;
        boolean z10;
        k97 messageObject;
        ho1 ho1Var;
        int i6;
        int i7;
        boolean z11;
        gw1 gw1Var;
        Runnable runnable;
        kb7 kb7Var;
        int i8;
        uc2 uc2Var = this;
        ArrayList arrayList6 = uc2Var.p;
        boolean isEmpty = arrayList6.isEmpty();
        ArrayList arrayList7 = uc2Var.r;
        boolean isEmpty2 = arrayList7.isEmpty();
        ArrayList arrayList8 = uc2Var.s;
        boolean isEmpty3 = arrayList8.isEmpty();
        ArrayList arrayList9 = uc2Var.q;
        boolean isEmpty4 = arrayList9.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z12 = uc2Var.N;
        ce9 ce9Var = uc2Var.G;
        byte b = 1;
        if (z12) {
            z = false;
            for (0; i8 < arrayList9.size(); i8 + 1) {
                if (uc2Var.Q) {
                    i8 = ((ef9) arrayList9.get(i8)).c() != (ce9Var.getAdapter() == null ? 0 : ce9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((ef9) arrayList9.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        uc2Var.V();
        ArrayList arrayList10 = uc2Var.y;
        float f = 1.0f;
        if (z) {
            boolean isEmpty5 = arrayList6.isEmpty();
            boolean isEmpty6 = arrayList7.isEmpty();
            boolean isEmpty7 = arrayList8.isEmpty();
            boolean isEmpty8 = arrayList9.isEmpty();
            if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                int i9 = 0;
                for (0; i6 < arrayList9.size(); i6 + 1) {
                    View view = ((ef9) arrayList9.get(i6)).a;
                    if (view instanceof qd2) {
                        qd2 qd2Var = (qd2) view;
                        i6 = (qd2Var.getCurrentPosition() != null && (qd2Var.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                    }
                    i9 += ((ef9) arrayList9.get(i6)).a.getHeight();
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList6.get(i10);
                    i10++;
                    uc2Var.D((ef9) obj);
                }
                arrayList6.clear();
                if (!isEmpty6) {
                    ArrayList arrayList11 = new ArrayList();
                    arrayList11.addAll(arrayList7);
                    arrayList7.clear();
                    int size3 = arrayList11.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj2 = arrayList11.get(i11);
                        i11++;
                        de3 de3Var = (de3) obj2;
                        uc2Var.S(de3Var.a, de3Var, false);
                    }
                    arrayList11.clear();
                }
                if (!isEmpty8) {
                    ArrayList arrayList12 = new ArrayList();
                    arrayList12.addAll(arrayList9);
                    arrayList9.clear();
                    int i12 = 0;
                    for (int size4 = arrayList12.size(); i12 < size4; size4 = i7) {
                        int i13 = i12 + 1;
                        ef9 ef9Var = (ef9) arrayList12.get(i12);
                        View view2 = ef9Var.a;
                        ViewPropertyAnimator animate = view2.animate();
                        arrayList10.add(ef9Var);
                        view2.setTranslationY(i9);
                        View view3 = ef9Var.a;
                        view3.setScaleX(f);
                        view3.setScaleY(f);
                        qd2 qd2Var2 = view3 instanceof qd2 ? (qd2) view3 : null;
                        if (qd2Var2 == null || !qd2Var2.getTransitionParams().y0) {
                            view3.setAlpha(f);
                        }
                        gw1 gw1Var2 = uc2Var.F;
                        if (gw1Var2 != null) {
                            ArrayList arrayList13 = gw1Var2.K4;
                            if (qd2Var2 != null && arrayList13.contains(qd2Var2.getMessageObject())) {
                                arrayList13.remove(qd2Var2.getMessageObject());
                                ts1 ts1Var = gw1Var2.a0;
                                if (ts1Var.g0 == null || !((kb7Var = ts1Var.M0) == null || kb7Var.u0)) {
                                    i7 = size4;
                                } else {
                                    i7 = size4;
                                    if (System.currentTimeMillis() - ts1Var.N0 > 300) {
                                        z11 = true;
                                        ts1Var.N0 = -1L;
                                        if (z11) {
                                            if (k97.R4(qd2Var2.getMessageObject().k)) {
                                                if (Math.abs(view2.getTranslationY()) < view2.getMeasuredHeight() * 3.0f) {
                                                    new yvc(qd2Var2, gw1Var2.a0, uc2Var.G, gw1Var2.la, uc2Var.R).f.start();
                                                }
                                            } else if (fma.o() != 0 && Math.abs(view2.getTranslationY()) < ce9Var.getMeasuredHeight()) {
                                                gw1Var = gw1Var2;
                                                ValueAnimator valueAnimator = new ctb(qd2Var2, gw1Var2, uc2Var.G, gw1Var2.la, uc2Var.R).d;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                                ts1 ts1Var2 = gw1Var.a0;
                                                runnable = ts1Var2.g0;
                                                if (runnable != null) {
                                                    ul.r(runnable);
                                                    ts1Var2.h0 = true;
                                                    ts1Var2.g0.run();
                                                    ts1Var2.g0 = null;
                                                }
                                            }
                                            gw1Var = gw1Var2;
                                            ts1 ts1Var22 = gw1Var.a0;
                                            runnable = ts1Var22.g0;
                                            if (runnable != null) {
                                            }
                                        }
                                        animate.translationY(0.0f).setDuration(250L).setInterpolator(uc2Var.o).setListener(new g22(uc2Var, ef9Var, view2, animate, (byte) 1)).start();
                                        i9 = i9;
                                        i12 = i13;
                                        f = 1.0f;
                                    }
                                }
                                z11 = false;
                                ts1Var.N0 = -1L;
                                if (z11) {
                                }
                                animate.translationY(0.0f).setDuration(250L).setInterpolator(uc2Var.o).setListener(new g22(uc2Var, ef9Var, view2, animate, (byte) 1)).start();
                                i9 = i9;
                                i12 = i13;
                                f = 1.0f;
                            }
                        }
                        i7 = size4;
                        animate.translationY(0.0f).setDuration(250L).setInterpolator(uc2Var.o).setListener(new g22(uc2Var, ef9Var, view2, animate, (byte) 1)).start();
                        i9 = i9;
                        i12 = i13;
                        f = 1.0f;
                    }
                    arrayList12.clear();
                }
            }
        } else {
            boolean isEmpty9 = arrayList6.isEmpty();
            boolean isEmpty10 = arrayList7.isEmpty();
            boolean isEmpty11 = arrayList8.isEmpty();
            boolean isEmpty12 = arrayList9.isEmpty();
            if (!isEmpty9 || !isEmpty10 || !isEmpty12 || !isEmpty11) {
                boolean z13 = (uc2Var.U == null || (ho1Var = uc2Var.T) == null || !((Boolean) ho1Var.run()).booleanValue()) ? false : true;
                ArrayList arrayList14 = uc2Var.K;
                ArrayList arrayList15 = uc2Var.A;
                ArrayList arrayList16 = uc2Var.S;
                if (z13) {
                    LongSparseArray longSparseArray = null;
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        ef9 ef9Var2 = (ef9) arrayList6.get(i14);
                        if (arrayList16.contains(ef9Var2)) {
                            z8 = isEmpty10;
                            View view4 = ef9Var2.a;
                            z9 = isEmpty11;
                            if ((view4 instanceof qd2) && ((qd2) view4).getCurrentMessagesGroup() != null && (messageObject = ((qd2) ef9Var2.a).getMessageObject()) != null && messageObject.d1() != 0) {
                                if (longSparseArray == null) {
                                    longSparseArray = new LongSparseArray();
                                }
                                arrayList5 = arrayList10;
                                z10 = z13;
                                ArrayList arrayList17 = (ArrayList) longSparseArray.get(messageObject.d1());
                                if (arrayList17 == null) {
                                    long d1 = messageObject.d1();
                                    ArrayList arrayList18 = new ArrayList();
                                    longSparseArray.put(d1, arrayList18);
                                    arrayList17 = arrayList18;
                                }
                                arrayList16.remove(ef9Var2);
                                arrayList6.remove(i14);
                                i14--;
                                arrayList17.add(ef9Var2);
                                i14++;
                                z13 = z10;
                                isEmpty10 = z8;
                                isEmpty11 = z9;
                                arrayList10 = arrayList5;
                            }
                        } else {
                            z8 = isEmpty10;
                            z9 = isEmpty11;
                        }
                        arrayList5 = arrayList10;
                        z10 = z13;
                        i14++;
                        z13 = z10;
                        isEmpty10 = z8;
                        isEmpty11 = z9;
                        arrayList10 = arrayList5;
                    }
                    z2 = isEmpty10;
                    z3 = isEmpty11;
                    arrayList = arrayList10;
                    z4 = z13;
                    if (longSparseArray != null) {
                        int i15 = 0;
                        z5 = false;
                        while (i15 < longSparseArray.size()) {
                            ArrayList arrayList19 = (ArrayList) longSparseArray.valueAt(i15);
                            if (arrayList19.size() > 0) {
                                View view5 = ((ef9) arrayList19.get(0)).a;
                                if (!(view5 instanceof qd2) || (currentMessagesGroup = ((qd2) view5).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                    if (j21.a) {
                                        if4.b("animate remove group impl with thanos");
                                    }
                                    arrayList15.addAll(arrayList19);
                                    avb avbVar = (avb) uc2Var.U.run();
                                    for (int i16 = 0; i16 < arrayList19.size(); i16++) {
                                    }
                                    ArrayList arrayList20 = new ArrayList();
                                    i5 = i15;
                                    for (int i17 = 0; i17 < arrayList19.size(); i17++) {
                                        arrayList20.add(((ef9) arrayList19.get(i17)).a);
                                    }
                                    to1 to1Var = new to1(uc2Var, arrayList20, arrayList19, (byte) 19);
                                    yub yubVar = avbVar.a;
                                    if (yubVar != null) {
                                        yubVar.d(arrayList20, to1Var);
                                        Choreographer.getInstance().postFrameCallback(avbVar.b);
                                    } else {
                                        avbVar.c.add(new zub(arrayList20, to1Var));
                                    }
                                    arrayList14.add((View) arrayList20.get(0));
                                    ce9Var.G0();
                                    z5 = true;
                                    i15 = i5 + 1;
                                } else {
                                    arrayList6.addAll(arrayList19);
                                }
                            }
                            i5 = i15;
                            i15 = i5 + 1;
                        }
                        size = arrayList6.size();
                        boolean z14 = z5;
                        i = 0;
                        while (true) {
                            hashMap = uc2Var.J;
                            if (i < size) {
                                break;
                            }
                            Object obj3 = arrayList6.get(i);
                            int i18 = i + 1;
                            ef9 ef9Var3 = (ef9) obj3;
                            boolean z15 = arrayList16.remove(ef9Var3) && z4;
                            if (j21.a) {
                                arrayList2 = arrayList6;
                                i3 = size;
                                if4.b("animate remove impl ".concat(z15 ? " with thanos" : ""));
                            } else {
                                arrayList2 = arrayList6;
                                i3 = size;
                            }
                            View view6 = ef9Var3.a;
                            arrayList15.add(ef9Var3);
                            if (!z15 || (sm1Var = uc2Var.U) == null) {
                                i4 = i18;
                                z7 = z4;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 0.0f);
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                ofFloat.setDuration(uc2Var.d);
                                ofFloat.addListener(new pc2(uc2Var, view6, ef9Var3));
                                hashMap.put(ef9Var3, ofFloat);
                                ofFloat.start();
                            } else {
                                avb avbVar2 = (avb) sm1Var.run();
                                i4 = i18;
                                to1 to1Var2 = new to1(uc2Var, view6, ef9Var3, (byte) 20);
                                yub yubVar2 = avbVar2.a;
                                if (yubVar2 != null) {
                                    yubVar2.b(1.0f, view6, to1Var2);
                                    Choreographer.getInstance().postFrameCallback(avbVar2.b);
                                } else {
                                    avbVar2.c.add(new zub(view6, to1Var2));
                                }
                                arrayList14.add(view6);
                                z7 = z4;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                            }
                            ce9Var.G0();
                            if (z15) {
                                z14 = true;
                            }
                            arrayList15 = arrayList3;
                            size = i3;
                            arrayList6 = arrayList2;
                            i = i4;
                            arrayList16 = arrayList4;
                            z4 = z7;
                        }
                        arrayList6.clear();
                        if (!z2) {
                            ArrayList arrayList21 = new ArrayList();
                            arrayList21.addAll(arrayList7);
                            uc2Var.u.add(arrayList21);
                            arrayList7.clear();
                            q6 q6Var = new q6(uc2Var, arrayList21, z14, b);
                            if (!uc2Var.C || isEmpty9) {
                                q6Var.run();
                            } else {
                                View view7 = ((de3) arrayList21.get(0)).a.a;
                                WeakHashMap weakHashMap = gpc.a;
                                view7.postOnAnimationDelayed(q6Var, 0L);
                            }
                        }
                        if (!z3) {
                            ArrayList arrayList22 = new ArrayList();
                            arrayList22.addAll(arrayList8);
                            uc2Var.v.add(arrayList22);
                            arrayList8.clear();
                            xyd xydVar = new xyd((Object) uc2Var, (Object) arrayList22, false, (byte) 4);
                            if (!uc2Var.C || isEmpty9) {
                                xydVar.run();
                            } else {
                                View view8 = ((ce3) arrayList22.get(0)).a.a;
                                WeakHashMap weakHashMap2 = gpc.a;
                                view8.postOnAnimationDelayed(xydVar, 0L);
                            }
                        }
                        if (!isEmpty12) {
                            ArrayList arrayList23 = new ArrayList();
                            arrayList23.addAll(arrayList9);
                            arrayList9.clear();
                            Collections.sort(arrayList23, new va((byte) 23));
                            int i19 = 0;
                            for (int size5 = arrayList23.size(); i19 < size5; size5 = i2) {
                                int i20 = i19 + 1;
                                ef9 ef9Var4 = (ef9) arrayList23.get(i19);
                                if (j21.a) {
                                    if4.b("animate add impl");
                                }
                                View view9 = ef9Var4.a;
                                ArrayList arrayList24 = arrayList;
                                arrayList24.add(ef9Var4);
                                if (ef9Var4 == uc2Var.O) {
                                    view9.setAlpha(1.0f);
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                if (view9 instanceof qd2) {
                                    qd2 qd2Var3 = (qd2) view9;
                                    if (qd2Var3.getAnimationOffsetX() != 0.0f) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(qd2Var3, qd2Var3.zd, qd2Var3.getAnimationOffsetX(), 0.0f));
                                    }
                                    qd2Var3.setPivotX(((qd2Var3.getBackgroundDrawableRight() - qd2Var3.getBackgroundDrawableLeft()) / 2.0f) + qd2Var3.getBackgroundDrawableLeft());
                                    view9.animate().translationY(0.0f).setDuration(uc2Var.c).start();
                                } else {
                                    view9.animate().translationX(0.0f).translationY(0.0f).setDuration(uc2Var.c).start();
                                }
                                long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view9.getBottom() / ce9Var.getMeasuredHeight()))) * 100.0f);
                                if (!(view9 instanceof qd2)) {
                                    i2 = size5;
                                } else if (ef9Var4 == uc2Var.O) {
                                    sb2 sb2Var = uc2Var.P;
                                    if (sb2Var != null) {
                                        sb2Var.h.setAlpha(0.0f);
                                    }
                                    ce9Var.setClipChildren(false);
                                    final qd2 qd2Var4 = (qd2) view9;
                                    View view10 = (View) uc2Var.P.getParent();
                                    float x = view10.getX() + uc2Var.P.getX() + uc2Var.P.h.getX();
                                    float y = view10.getY() + uc2Var.P.getY() + uc2Var.P.h.getY();
                                    float x2 = qd2Var4.getX() + ce9Var.getX() + qd2Var4.getPhotoImage().L0;
                                    float y2 = qd2Var4.getY() + ce9Var.getY() + qd2Var4.getPhotoImage().M0;
                                    final float width = uc2Var.P.h.getWidth();
                                    final float height = uc2Var.P.h.getHeight();
                                    final float f2 = qd2Var4.getPhotoImage().N0;
                                    final float f3 = qd2Var4.getPhotoImage().O0;
                                    final float f4 = x - x2;
                                    final float f5 = y - y2;
                                    final float f6 = qd2Var4.getPhotoImage().L0;
                                    final float f7 = qd2Var4.getPhotoImage().M0;
                                    qd2Var4.getTransitionParams().g0 = true;
                                    qd2Var4.getTransitionParams().K1 = true;
                                    qd2Var4.getPhotoImage().i0(f6 + f4, f6 + f5, width, height);
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nc2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            qd2 qd2Var5 = qd2.this;
                                            qd2Var5.getTransitionParams().L1 = floatValue;
                                            if (qd2Var5.getTransitionParams().L1 > 1.0f) {
                                                qd2Var5.getTransitionParams().L1 = 1.0f;
                                            }
                                            float f8 = 1.0f - floatValue;
                                            qd2Var5.getPhotoImage().i0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                            qd2Var5.invalidate();
                                        }
                                    });
                                    i2 = size5;
                                    uc2Var = this;
                                    ofFloat2.addListener(new oc2(uc2Var, qd2Var4, f6, f7, f2, f3));
                                    animatorSet.play(ofFloat2);
                                    max = max;
                                    z6 = false;
                                    view9.setAlpha(0.0f);
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(view9, (Property<View, Float>) View.ALPHA, view9.getAlpha(), 1.0f));
                                    if (z6) {
                                        view9.setScaleX(1.0f);
                                        view9.setScaleY(1.0f);
                                    } else {
                                        view9.setScaleX(0.9f);
                                        view9.setScaleY(0.9f);
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view9, (Property<View, Float>) View.SCALE_Y, view9.getScaleY(), 1.0f));
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view9, (Property<View, Float>) View.SCALE_X, view9.getScaleX(), 1.0f));
                                    }
                                    if (ef9Var4 != uc2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new pc2(uc2Var, ef9Var4, view9));
                                    hashMap.put(ef9Var4, animatorSet);
                                    animatorSet.start();
                                    i19 = i20;
                                    arrayList = arrayList24;
                                } else {
                                    i2 = size5;
                                    f97 currentMessagesGroup2 = ((qd2) view9).getCurrentMessagesGroup();
                                    if (currentMessagesGroup2 != null) {
                                        Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                        HashMap hashMap2 = uc2Var.M;
                                        Long l = (Long) hashMap2.get(valueOf);
                                        if (l == null) {
                                            hashMap2.put(Long.valueOf(currentMessagesGroup2.a), Long.valueOf(max));
                                        } else {
                                            max = l.longValue();
                                            if (currentMessagesGroup2 != null && currentMessagesGroup2.m.j) {
                                                animatorSet.setStartDelay(140L);
                                            }
                                        }
                                    }
                                    max = max;
                                    if (currentMessagesGroup2 != null) {
                                        animatorSet.setStartDelay(140L);
                                    }
                                }
                                z6 = true;
                                view9.setAlpha(0.0f);
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view9, (Property<View, Float>) View.ALPHA, view9.getAlpha(), 1.0f));
                                if (z6) {
                                }
                                if (ef9Var4 != uc2Var.O) {
                                }
                                animatorSet.addListener(new pc2(uc2Var, ef9Var4, view9));
                                hashMap.put(ef9Var4, animatorSet);
                                animatorSet.start();
                                i19 = i20;
                                arrayList = arrayList24;
                            }
                            arrayList23.clear();
                        }
                    }
                } else {
                    z2 = isEmpty10;
                    z3 = isEmpty11;
                    arrayList = arrayList10;
                    z4 = z13;
                }
                z5 = false;
                size = arrayList6.size();
                boolean z142 = z5;
                i = 0;
                while (true) {
                    hashMap = uc2Var.J;
                    if (i < size) {
                    }
                    arrayList15 = arrayList3;
                    size = i3;
                    arrayList6 = arrayList2;
                    i = i4;
                    arrayList16 = arrayList4;
                    z4 = z7;
                }
                arrayList6.clear();
                if (!z2) {
                }
                if (!z3) {
                }
                if (!isEmpty12) {
                }
            }
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat3.addUpdateListener(new lt1(uc2Var, (byte) 8));
        ofFloat3.setDuration(uc2Var.d + 250);
        ofFloat3.start();
    }

    @Override // ee3, rta
    public final void p(ef9 ef9Var) {
        R(ef9Var);
        View view = ef9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof qd2) {
            ((qd2) view).getTransitionParams().i = true;
        }
        this.q.add(ef9Var);
    }

    @Override // ee3, rta
    public final boolean q(ef9 ef9Var, ef9 ef9Var2, n79 n79Var, int i, int i2, int i3, int i4) {
        if (ef9Var == ef9Var2) {
            return r(ef9Var, n79Var, i, i2, i3, i4);
        }
        View view = ef9Var.a;
        float animationOffsetX = view instanceof qd2 ? ((qd2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(ef9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof qd2) {
            ((qd2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = ef9Var2.a;
        R(ef9Var2);
        if (view2 instanceof qd2) {
            ((qd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new ce3(ef9Var, ef9Var2, i, i2, i3, i4));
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
    @Override // ee3, rta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(ef9 ef9Var, n79 n79Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        qd2 qd2Var;
        km1 km1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        f97 f97Var;
        int i7;
        boolean P3;
        View view2 = ef9Var.a;
        if (view2 instanceof qd2) {
            qd2 qd2Var2 = (qd2) view2;
            translationX = i + ((int) qd2Var2.getAnimationOffsetX());
            i5 = qd2Var2.getTransitionParams().t2 != qd2Var2.getTopMediaOffset() ? (qd2Var2.getTransitionParams().t2 - qd2Var2.getTopMediaOffset()) + i2 : i2;
            qd2Var = qd2Var2;
            km1Var = null;
        } else if (view2 instanceof km1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            km1Var = (km1) view2;
            qd2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            qd2Var = null;
            km1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (qd2Var != null) {
            float f7 = qd2Var.getPhotoImage().L0;
            float f8 = qd2Var.getPhotoImage().M0;
            float f9 = qd2Var.getPhotoImage().N0;
            float f10 = qd2Var.getPhotoImage().O0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = qd2Var.getPhotoImage().X0[i9];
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
        R(ef9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        km1 km1Var2 = km1Var;
        tc2 tc2Var = new tc2(ef9Var, i8, translationY, i3, i4);
        if (qd2Var != null) {
            xd2 transitionParams = qd2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                qd2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = n79Var instanceof sc2;
            ce9 ce9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = qd2Var.getPhotoImage();
                view = view2;
                sc2 sc2Var = (sc2) n79Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || sc2Var.h == f || sc2Var.g == f) ? false : true;
                tc2Var.n = z3;
                if (z3) {
                    ce9Var.setClipChildren(false);
                    ce9Var.invalidate();
                    transitionParams.g0 = true;
                    if (qd2Var.getMessageObject().h4()) {
                        transitionParams.n0 = f3;
                        transitionParams.o0 = f4;
                        transitionParams.p0 = f5;
                        transitionParams.q0 = f11;
                        transitionParams.B0 = iArr;
                    } else {
                        transitionParams.n0 = photoImage.L0;
                        transitionParams.o0 = photoImage.M0;
                        transitionParams.p0 = photoImage.N0;
                        transitionParams.q0 = photoImage.O0;
                        transitionParams.B0 = photoImage.X0;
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
                    float f13 = sc2Var.e;
                    if (f12 == f13 && transitionParams.o0 == sc2Var.f && transitionParams.q0 == sc2Var.h && transitionParams.p0 == sc2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        tc2Var.n = false;
                    } else {
                        tc2Var.o = f13;
                        tc2Var.p = sc2Var.f;
                        tc2Var.q = sc2Var.g;
                        tc2Var.r = sc2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            e97 e97Var = currentMessagesGroup.m;
                            boolean z5 = e97Var.o;
                            if (z4 != z5) {
                                e97Var.n = z5 ? 1.0f : f;
                            }
                        }
                        if (transitionParams.C0) {
                            if (transitionParams.B0 == photoImage.X0) {
                                transitionParams.B0 = new int[4];
                                for (int i14 = 0; i14 < 4; i14++) {
                                    transitionParams.B0[i14] = photoImage.X0[i14];
                                }
                            }
                            photoImage.s0(iArr2);
                        }
                        qd2Var.u3(tc2Var.o, tc2Var.p, tc2Var.q, tc2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((P3 = qd2Var.getMessageObject().P3())) {
                        tc2Var.v = qd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        tc2Var.u = qd2Var.getBackgroundDrawableTop() - rect.top;
                        if (qd2Var.a7 == transitionParams.F0) {
                            tc2Var.s = qd2Var.getBackgroundDrawableLeft() - rect.left;
                            tc2Var.t = qd2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (P3) {
                            tc2Var.s = qd2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            tc2Var.t = qd2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        tc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -tc2Var.s;
                        transitionParams.i0 = -tc2Var.t;
                        transitionParams.k0 = -tc2Var.u;
                        transitionParams.j0 = -tc2Var.v;
                        ce9Var.setClipChildren(false);
                        ce9Var.invalidate();
                    } else {
                        tc2Var.v = qd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        tc2Var.u = qd2Var.getBackgroundDrawableTop() - rect.top;
                        if (qd2Var.a7 == transitionParams.F0) {
                        }
                        tc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -tc2Var.s;
                        transitionParams.i0 = -tc2Var.t;
                        transitionParams.k0 = -tc2Var.u;
                        transitionParams.j0 = -tc2Var.v;
                        ce9Var.setClipChildren(false);
                        ce9Var.invalidate();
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
                    ce9 ce9Var2 = (ce9) view.getParent();
                    e97 e97Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < ce9Var2.getChildCount()) {
                        View childAt = ce9Var2.getChildAt(i15);
                        if (childAt instanceof qd2) {
                            qd2 qd2Var3 = (qd2) childAt;
                            if (qd2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !qd2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = qd2Var3.getBackgroundDrawableLeft() + qd2Var3.getLeft();
                                f97Var = currentMessagesGroup;
                                int backgroundDrawableRight = qd2Var3.getBackgroundDrawableRight() + qd2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = qd2Var3.getBackgroundDrawableTop() + qd2Var3.getPaddingTop() + qd2Var3.getTop();
                                int backgroundDrawableBottom = qd2Var3.getBackgroundDrawableBottom() + qd2Var3.getPaddingTop() + qd2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (qd2Var3.getTransitionParams().w0 || e97Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = f97Var;
                            }
                        }
                        f97Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = f97Var;
                    }
                    e97Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        tc2Var.j = false;
                        e97Var2.j = false;
                    } else {
                        int i20 = (-i16) + e97Var2.b;
                        tc2Var.f = i20;
                        int i21 = (-i17) + e97Var2.d;
                        tc2Var.g = i21;
                        int i22 = (-i18) + e97Var2.a;
                        tc2Var.h = i22;
                        int i23 = (-i19) + e97Var2.c;
                        tc2Var.i = i23;
                        tc2Var.j = true;
                        e97Var2.j = true;
                        e97Var2.f = i20;
                        e97Var2.h = i21;
                        e97Var2.e = i22;
                        e97Var2.g = i23;
                        e97Var2.n = e97Var2.o ? 1.0f : f;
                        ce9Var2.setClipChildren(false);
                        ce9Var2.invalidate();
                    }
                    e97Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(qd2Var.getMessageObject().f1());
            HashMap hashMap = this.H;
            f97 f97Var2 = (f97) hashMap.get(valueOf);
            if (f97Var2 != null) {
                e97 e97Var3 = f97Var2.m;
                hashMap.remove(Integer.valueOf(qd2Var.getMessageObject().f1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = qd2Var.getBackgroundDrawableLeft() + qd2Var.getLeft();
                    int backgroundDrawableRight2 = qd2Var.getBackgroundDrawableRight() + qd2Var.getLeft();
                    int backgroundDrawableTop2 = qd2Var.getBackgroundDrawableTop() + qd2Var.getPaddingTop() + qd2Var.getTop();
                    int backgroundDrawableBottom2 = qd2Var.getBackgroundDrawableBottom() + qd2Var.getPaddingTop() + qd2Var.getTop();
                    tc2Var.w = true;
                    transitionParams.x0 = true;
                    tc2Var.s = backgroundDrawableLeft2 - e97Var3.a;
                    tc2Var.t = backgroundDrawableRight2 - e97Var3.c;
                    tc2Var.u = backgroundDrawableTop2 - e97Var3.b;
                    tc2Var.v = backgroundDrawableBottom2 - e97Var3.d;
                    tc2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - qd2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-tc2Var.t) - qd2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-tc2Var.u) - qd2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-tc2Var.v) - qd2Var.getTranslationY());
                    transitionParams.D0 = true;
                    ce9Var.setClipChildren(false);
                    ce9Var.invalidate();
                } else {
                    e97Var3.i = true;
                }
            }
            c97 c97Var = qd2Var.L;
            if (transitionParams.z0 != (qd2Var.E6 || qd2Var.J || (c97Var != null && (c97Var.l & 8) == 0 && qd2Var.K.i))) {
                z = true;
                tc2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            tc2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.L1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !tc2Var.n && !tc2Var.w && !tc2Var.j && !tc2Var.k && !tc2Var.l && !a) {
                v(ef9Var);
                return false;
            }
        } else if (km1Var2 != null) {
            jm1 transitionParams2 = km1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean a2 = !transitionParams2.a ? false : transitionParams2.d.E0.a();
            tc2Var.m = a2;
            if (a2) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !a2) {
                v(ef9Var);
                return false;
            }
        } else if (view2 instanceof hr0) {
            ((hr0) view2).setAnimating(true);
        } else if (view2 instanceof cjc) {
            ((cjc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(ef9Var);
            return false;
        }
        this.r.add(tc2Var);
        F();
        return true;
    }

    @Override // ee3, rta
    public final void s(ef9 ef9Var, n79 n79Var) {
        if (j21.a) {
            if4.b("animate remove");
        }
        super.s(ef9Var, n79Var);
        View view = ef9Var.a;
        if (n79Var != null) {
            int i = n79Var.c;
            int top = view.getTop();
            int left = view.getLeft() - n79Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof qd2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            qd2 qd2Var = (qd2) view;
            if (left != 0) {
                qd2Var.setAnimationOffsetX(-left);
            }
            if (n79Var instanceof sc2) {
                sc2 sc2Var = (sc2) n79Var;
                qd2Var.u3(sc2Var.e, sc2Var.f, sc2Var.g, sc2Var.h);
            }
        }
    }
}
