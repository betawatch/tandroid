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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class pc2 extends yd3 {
    public static final j63 V = new j63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final bw1 F;
    public final mc9 G;
    public boolean N;
    public pd9 O;
    public nb2 P;
    public boolean Q;
    public final stb R;
    public xp1 T;
    public gm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public pc2(bw1 bw1Var, mc9 mc9Var, stb stbVar) {
        this.R = stbVar;
        this.F = bw1Var;
        this.G = mc9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override // yd3
    public final void B(wd3 wd3Var) {
        pc2 pc2Var;
        wd3 wd3Var2;
        pd9 pd9Var = wd3Var.a;
        View view = pd9Var == null ? null : pd9Var.a;
        pd9 pd9Var2 = wd3Var.b;
        View view2 = pd9Var2 != null ? pd9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(wd3Var.a);
            duration.translationX(wd3Var.e - wd3Var.c);
            duration.translationY(wd3Var.f - wd3Var.d);
            pc2Var = this;
            wd3Var2 = wd3Var;
            duration.alpha(0.0f).setListener(new mc2(pc2Var, wd3Var2, duration, view, (byte) 0)).start();
        } else {
            pc2Var = this;
            wd3Var2 = wd3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(wd3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new mc2(pc2Var, wd3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // yd3
    public final void C(pd9 pd9Var, xd3 xd3Var) {
        S(pd9Var, xd3Var, false);
    }

    @Override // yd3
    public final boolean J(wd3 wd3Var, pd9 pd9Var) {
        ftb ftbVar;
        if (d21.a) {
            ve4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(pd9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = pd9Var.a;
        if (this.K.contains(view) && (ftbVar = (ftb) this.U.run()) != null) {
            ftbVar.a(view);
        }
        if (wd3Var.b == pd9Var) {
            wd3Var.b = null;
        } else {
            if (wd3Var.a != pd9Var) {
                return false;
            }
            wd3Var.a = null;
        }
        W(view);
        d(pd9Var);
        return true;
    }

    @Override // yd3
    public final long L() {
        return 0L;
    }

    @Override // yd3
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
    public final void S(final pd9 pd9Var, xd3 xd3Var, boolean z) {
        pd9 pd9Var2;
        sd2 sd2Var;
        int i;
        ld2 ld2Var;
        boolean z2;
        float f;
        boolean z3;
        final oc2 oc2Var;
        final ld2 ld2Var2;
        sd2 sd2Var2;
        final byte b;
        final sd2 sd2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = xd3Var.c;
        int i3 = xd3Var.e;
        View view = pd9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(pd9Var);
        final oc2 oc2Var2 = (oc2) xd3Var;
        if (this.F != null) {
            if (view instanceof br0) {
                br0 br0Var = (br0) view;
                float translationY = br0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new lc2(this, br0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof ghc) {
                ghc ghcVar = (ghc) view;
                float translationY2 = ghcVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new lc2(this, ghcVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            pd9Var2 = pd9Var;
            if (z) {
                j63 j63Var = this.o;
                if (j63Var != null) {
                    animatorSet.setInterpolator(j63Var);
                }
            } else {
                animatorSet.setInterpolator(j63.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new fr1(this, pd9Var2, i4, view));
            animatorSet.start();
            this.J.put(pd9Var2, animatorSet);
        }
        if (view instanceof ld2) {
            final ld2 ld2Var3 = (ld2) view;
            final sd2 transitionParams = ld2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(ld2Var3, ld2Var3.Bd, 0.0f));
            if (oc2Var2.n) {
                ld2Var3.x3(oc2Var2.o, oc2Var2.p, oc2Var2.q, oc2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = ld2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : ld2Var3.getCurrentMessagesGroup().m.n;
                final float f22 = ld2Var3.getCurrentMessagesGroup() == null ? ld2Var3.f2() : ld2Var3.getCurrentMessagesGroup().c;
                if (f2 != f22) {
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
                        iArr[i5] = ld2Var3.getPhotoImage().X0[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: fc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        oc2 oc2Var3 = oc2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = oc2Var3.o * f3;
                        sd2 sd2Var4 = transitionParams;
                        float f5 = (sd2Var4.n0 * floatValue) + f4;
                        float f6 = (sd2Var4.o0 * floatValue) + (oc2Var3.p * f3);
                        float f7 = (sd2Var4.p0 * floatValue) + (oc2Var3.q * f3);
                        float f8 = (sd2Var4.q0 * floatValue) + (oc2Var3.r * f3);
                        boolean z5 = z4;
                        ld2 ld2Var4 = ld2Var3;
                        if (z5) {
                            float f9 = (f22 * floatValue) + (f2 * f3);
                            sd2Var4.v0 = f9;
                            if (ld2Var4.getCurrentMessagesGroup() != null) {
                                ld2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (sd2Var4.C0) {
                            ImageReceiver photoImage = ld2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = sd2Var4.B0;
                            photoImage.r0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        ld2Var4.x3(f5, f6, f7, f8);
                        pd9Var.a.invalidate();
                    }
                };
                sd2Var = transitionParams;
                ld2Var = ld2Var3;
                pd9Var2 = pd9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                sd2Var = transitionParams;
                i = 2;
                ld2Var = ld2Var3;
                pd9Var2 = pd9Var;
                z2 = false;
            }
            if (oc2Var2.v == 0 && oc2Var2.t == 0 && oc2Var2.u == 0 && oc2Var2.s == 0) {
                f = 0.0f;
                sd2Var.l0 = 0.0f;
                sd2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                mc9 mc9Var = this.G;
                mc9Var.setClipChildren(z2);
                mc9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = oc2Var2.l;
                int i7 = oc2Var2.s;
                if (z5) {
                    sd2Var.l0 = -i7;
                    sd2Var.m0 = -oc2Var2.t;
                } else {
                    sd2Var.l0 = (-i7) - ld2Var.getAnimationOffsetX();
                    sd2Var.m0 = (-oc2Var2.t) - ld2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new uk(oc2Var2, sd2Var, ld2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            o87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                oc2Var2.j = z3;
            }
            if (oc2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                sd2 sd2Var4 = sd2Var;
                final n87 n87Var = currentMessagesGroup.m;
                final mc9 mc9Var2 = (mc9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                sd2Var2 = sd2Var4;
                final float f4 = f;
                oc2Var = oc2Var2;
                ld2Var2 = ld2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        oc2 oc2Var3 = oc2Var;
                        n87 n87Var2 = n87.this;
                        n87Var2.f = oc2Var3.f * floatValue;
                        n87Var2.h = oc2Var3.g * floatValue;
                        n87Var2.e = oc2Var3.h * floatValue;
                        n87Var2.g = oc2Var3.i * floatValue;
                        if (z6) {
                            n87Var2.n = jg4.A(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        mc9 mc9Var3 = mc9Var2;
                        if (mc9Var3 != null) {
                            mc9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new z81((Object) n87Var, (byte) 23));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                oc2Var = oc2Var2;
                ld2Var2 = ld2Var;
                sd2Var2 = sd2Var;
                b = 0;
            }
            if (oc2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                sd2Var3 = sd2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        ld2 ld2Var4 = ld2Var2;
                        sd2 sd2Var5 = sd2Var3;
                        switch (b4) {
                            case 0:
                                sd2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                ld2Var4.invalidate();
                                break;
                            default:
                                sd2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                ld2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                sd2Var3 = sd2Var2;
            }
            if (oc2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                sd2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        ld2 ld2Var4 = ld2Var2;
                        sd2 sd2Var5 = sd2Var3;
                        switch (b4) {
                            case 0:
                                sd2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                ld2Var4.invalidate();
                                break;
                            default:
                                sd2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                ld2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            pd9Var2 = pd9Var;
            if (view instanceof em1) {
                em1 em1Var = (em1) view;
                dm1 transitionParams2 = em1Var.getTransitionParams();
                if (oc2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new sk(transitionParams2, em1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new fr1(this, pd9Var2, i4, view));
        animatorSet.start();
        this.J.put(pd9Var2, animatorSet);
    }

    public final void T() {
        ftb ftbVar;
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
        if (this.K.isEmpty() || (ftbVar = (ftb) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = ftbVar.c;
        if (ftbVar.e) {
            return;
        }
        ftbVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            etb etbVar = (etb) obj2;
            Runnable runnable = etbVar.d;
            if (runnable != null) {
                ftb.b(runnable);
                etbVar.d = null;
            }
        }
        arrayList2.clear();
        dtb dtbVar = ftbVar.a;
        if (dtbVar != null) {
            dtbVar.g();
        }
        Runnable runnable2 = ftbVar.d;
        if (runnable2 != null) {
            ftbVar.d = null;
            ftb.b(runnable2);
        }
    }

    public final void U(o87 o87Var) {
        if (o87Var == null) {
            return;
        }
        ArrayList arrayList = o87Var.d;
        n87 n87Var = o87Var.m;
        if (arrayList.size() == 0) {
            n87Var.i = true;
            return;
        }
        if (n87Var.b == 0 && n87Var.d == 0 && n87Var.a == 0 && n87Var.c == 0) {
            mc9 mc9Var = this.G;
            int childCount = mc9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = mc9Var.getChildAt(i);
                if (childAt instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt;
                    t87 messageObject = ld2Var.getMessageObject();
                    if (ld2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        n87Var.b = ld2Var.getBackgroundDrawableTop() + ld2Var.getPaddingTop() + ld2Var.getTop();
                        n87Var.d = ld2Var.getBackgroundDrawableBottom() + ld2Var.getPaddingTop() + ld2Var.getTop();
                        n87Var.a = ld2Var.getBackgroundDrawableLeft() + ld2Var.getLeft();
                        n87Var.c = ld2Var.getBackgroundDrawableRight() + ld2Var.getLeft();
                        n87Var.o = ld2Var.f2();
                        n87Var.k = ld2Var.L2();
                        n87Var.l = ld2Var.K2();
                        n87Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(o87Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof br0;
        mc9 mc9Var = this.G;
        if (z) {
            int measuredHeight = (mc9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((br0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof ghc) {
            int measuredHeight2 = (mc9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((ghc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            ld2Var.getTransitionParams().e();
            ld2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof em1)) {
                view.setTranslationX(0.0f);
                return;
            }
            dm1 transitionParams = ((em1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void X(xp1 xp1Var, gm1 gm1Var) {
        this.T = xp1Var;
        this.U = gm1Var;
    }

    public final boolean Y(View view) {
        pd9 U;
        if (this.N || (U = this.G.U(view)) == null) {
            return false;
        }
        return this.q.contains(U) || this.y.contains(U);
    }

    public final boolean Z(View view) {
        pd9 U = this.G.U(view);
        if (U != null) {
            return this.p.contains(U) || this.A.contains(U);
        }
        return false;
    }

    @Override // sra, xc9
    public final boolean a(pd9 pd9Var, w59 w59Var, w59 w59Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(pd9Var, w59Var, w59Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((pd9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((pd9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((pd9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override // yd3, xc9
    public final void f(pd9 pd9Var) {
        ftb ftbVar;
        Animator animator = (Animator) this.J.remove(pd9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = pd9Var.a;
        if (this.K.contains(view) && (ftbVar = (ftb) this.U.run()) != null) {
            ftbVar.a(view);
        }
        if (this.A.remove(pd9Var)) {
            view.setVisibility(0);
            d(pd9Var);
        }
        super.f(pd9Var);
        W(view);
    }

    @Override // yd3, xc9
    public void g() {
        if (d21.a) {
            ve4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((o87) obj).m.p = false;
        }
        arrayList.clear();
        T();
        nb2 nb2Var = this.P;
        if (nb2Var != null) {
            nb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            xd3 xd3Var = (xd3) arrayList2.get(size2);
            W(xd3Var.a.a);
            v(xd3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            pd9 pd9Var = (pd9) arrayList3.get(size3);
            W(pd9Var.a);
            d(pd9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            pd9 pd9Var2 = (pd9) arrayList4.get(size4);
            W(pd9Var2.a);
            u(pd9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((wd3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    xd3 xd3Var2 = (xd3) arrayList7.get(size7);
                    W(xd3Var2.a.a);
                    v(xd3Var2.a);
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
                    pd9 pd9Var3 = (pd9) arrayList9.get(size9);
                    W(pd9Var3.a);
                    u(pd9Var3);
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
                    I((wd3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                pd9 pd9Var4 = (pd9) arrayList12.remove(size12);
                pd9Var4.a.setVisibility(0);
                W(pd9Var4.a);
                d(pd9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // xc9
    public final long i() {
        return 250L;
    }

    @Override // xc9
    public final long j() {
        return 250L;
    }

    @Override // xc9
    public final w59 l(md9 md9Var, pd9 pd9Var, int i, List list) {
        w59 l = super.l(md9Var, pd9Var, i, list);
        View view = pd9Var.a;
        if (!(view instanceof ld2)) {
            return l;
        }
        nc2 nc2Var = new nc2((byte) 4);
        nc2Var.b = l.b;
        nc2Var.c = l.c;
        sd2 transitionParams = ((ld2) view).getTransitionParams();
        nc2Var.e = transitionParams.b;
        nc2Var.f = transitionParams.c;
        nc2Var.g = transitionParams.d;
        nc2Var.h = transitionParams.e;
        return nc2Var;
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
    @Override // yd3, xc9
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
        gm1 gm1Var;
        int i5;
        o87 currentMessagesGroup;
        boolean z8;
        boolean z9;
        ArrayList arrayList5;
        boolean z10;
        t87 messageObject;
        xp1 xp1Var;
        int i6;
        int i7;
        boolean z11;
        bw1 bw1Var;
        Runnable runnable;
        ta7 ta7Var;
        int i8;
        pc2 pc2Var = this;
        ArrayList arrayList6 = pc2Var.p;
        boolean isEmpty = arrayList6.isEmpty();
        ArrayList arrayList7 = pc2Var.r;
        boolean isEmpty2 = arrayList7.isEmpty();
        ArrayList arrayList8 = pc2Var.s;
        boolean isEmpty3 = arrayList8.isEmpty();
        ArrayList arrayList9 = pc2Var.q;
        boolean isEmpty4 = arrayList9.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z12 = pc2Var.N;
        mc9 mc9Var = pc2Var.G;
        byte b = 1;
        if (z12) {
            z = false;
            for (0; i8 < arrayList9.size(); i8 + 1) {
                if (pc2Var.Q) {
                    i8 = ((pd9) arrayList9.get(i8)).c() != (mc9Var.getAdapter() == null ? 0 : mc9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((pd9) arrayList9.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        pc2Var.V();
        ArrayList arrayList10 = pc2Var.y;
        float f = 1.0f;
        if (z) {
            boolean isEmpty5 = arrayList6.isEmpty();
            boolean isEmpty6 = arrayList7.isEmpty();
            boolean isEmpty7 = arrayList8.isEmpty();
            boolean isEmpty8 = arrayList9.isEmpty();
            if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                int i9 = 0;
                for (0; i6 < arrayList9.size(); i6 + 1) {
                    View view = ((pd9) arrayList9.get(i6)).a;
                    if (view instanceof ld2) {
                        ld2 ld2Var = (ld2) view;
                        i6 = (ld2Var.getCurrentPosition() != null && (ld2Var.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                    }
                    i9 += ((pd9) arrayList9.get(i6)).a.getHeight();
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList6.get(i10);
                    i10++;
                    pc2Var.D((pd9) obj);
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
                        xd3 xd3Var = (xd3) obj2;
                        pc2Var.S(xd3Var.a, xd3Var, false);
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
                        pd9 pd9Var = (pd9) arrayList12.get(i12);
                        View view2 = pd9Var.a;
                        ViewPropertyAnimator animate = view2.animate();
                        arrayList10.add(pd9Var);
                        view2.setTranslationY(i9);
                        View view3 = pd9Var.a;
                        view3.setScaleX(f);
                        view3.setScaleY(f);
                        ld2 ld2Var2 = view3 instanceof ld2 ? (ld2) view3 : null;
                        if (ld2Var2 == null || !ld2Var2.getTransitionParams().y0) {
                            view3.setAlpha(f);
                        }
                        bw1 bw1Var2 = pc2Var.F;
                        if (bw1Var2 != null) {
                            ArrayList arrayList13 = bw1Var2.K4;
                            if (ld2Var2 != null && arrayList13.contains(ld2Var2.getMessageObject())) {
                                arrayList13.remove(ld2Var2.getMessageObject());
                                ns1 ns1Var = bw1Var2.a0;
                                if (ns1Var.g0 == null || !((ta7Var = ns1Var.M0) == null || ta7Var.u0)) {
                                    i7 = size4;
                                } else {
                                    i7 = size4;
                                    if (System.currentTimeMillis() - ns1Var.N0 > 300) {
                                        z11 = true;
                                        ns1Var.N0 = -1L;
                                        if (z11) {
                                            if (t87.Q4(ld2Var2.getMessageObject().k)) {
                                                if (Math.abs(view2.getTranslationY()) < view2.getMeasuredHeight() * 3.0f) {
                                                    new cuc(ld2Var2, bw1Var2.a0, pc2Var.G, bw1Var2.la, pc2Var.R).f.start();
                                                }
                                            } else if (mka.o() != 0 && Math.abs(view2.getTranslationY()) < mc9Var.getMeasuredHeight()) {
                                                bw1Var = bw1Var2;
                                                ValueAnimator valueAnimator = new irb(ld2Var2, bw1Var2, pc2Var.G, bw1Var2.la, pc2Var.R).d;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                                ns1 ns1Var2 = bw1Var.a0;
                                                runnable = ns1Var2.g0;
                                                if (runnable != null) {
                                                    ol.r(runnable);
                                                    ns1Var2.h0 = true;
                                                    ns1Var2.g0.run();
                                                    ns1Var2.g0 = null;
                                                }
                                            }
                                            bw1Var = bw1Var2;
                                            ns1 ns1Var22 = bw1Var.a0;
                                            runnable = ns1Var22.g0;
                                            if (runnable != null) {
                                            }
                                        }
                                        animate.translationY(0.0f).setDuration(250L).setInterpolator(pc2Var.o).setListener(new b22(pc2Var, pd9Var, view2, animate, (byte) 1)).start();
                                        i9 = i9;
                                        i12 = i13;
                                        f = 1.0f;
                                    }
                                }
                                z11 = false;
                                ns1Var.N0 = -1L;
                                if (z11) {
                                }
                                animate.translationY(0.0f).setDuration(250L).setInterpolator(pc2Var.o).setListener(new b22(pc2Var, pd9Var, view2, animate, (byte) 1)).start();
                                i9 = i9;
                                i12 = i13;
                                f = 1.0f;
                            }
                        }
                        i7 = size4;
                        animate.translationY(0.0f).setDuration(250L).setInterpolator(pc2Var.o).setListener(new b22(pc2Var, pd9Var, view2, animate, (byte) 1)).start();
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
                boolean z13 = (pc2Var.U == null || (xp1Var = pc2Var.T) == null || !((Boolean) xp1Var.run()).booleanValue()) ? false : true;
                ArrayList arrayList14 = pc2Var.K;
                ArrayList arrayList15 = pc2Var.A;
                ArrayList arrayList16 = pc2Var.S;
                if (z13) {
                    LongSparseArray longSparseArray = null;
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        pd9 pd9Var2 = (pd9) arrayList6.get(i14);
                        if (arrayList16.contains(pd9Var2)) {
                            z8 = isEmpty10;
                            View view4 = pd9Var2.a;
                            z9 = isEmpty11;
                            if ((view4 instanceof ld2) && ((ld2) view4).getCurrentMessagesGroup() != null && (messageObject = ((ld2) pd9Var2.a).getMessageObject()) != null && messageObject.c1() != 0) {
                                if (longSparseArray == null) {
                                    longSparseArray = new LongSparseArray();
                                }
                                arrayList5 = arrayList10;
                                z10 = z13;
                                ArrayList arrayList17 = (ArrayList) longSparseArray.get(messageObject.c1());
                                if (arrayList17 == null) {
                                    long c1 = messageObject.c1();
                                    ArrayList arrayList18 = new ArrayList();
                                    longSparseArray.put(c1, arrayList18);
                                    arrayList17 = arrayList18;
                                }
                                arrayList16.remove(pd9Var2);
                                arrayList6.remove(i14);
                                i14--;
                                arrayList17.add(pd9Var2);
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
                                View view5 = ((pd9) arrayList19.get(0)).a;
                                if (!(view5 instanceof ld2) || (currentMessagesGroup = ((ld2) view5).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                    if (d21.a) {
                                        ve4.b("animate remove group impl with thanos");
                                    }
                                    arrayList15.addAll(arrayList19);
                                    ftb ftbVar = (ftb) pc2Var.U.run();
                                    for (int i16 = 0; i16 < arrayList19.size(); i16++) {
                                    }
                                    ArrayList arrayList20 = new ArrayList();
                                    i5 = i15;
                                    for (int i17 = 0; i17 < arrayList19.size(); i17++) {
                                        arrayList20.add(((pd9) arrayList19.get(i17)).a);
                                    }
                                    po1 po1Var = new po1(pc2Var, arrayList20, arrayList19, (byte) 19);
                                    dtb dtbVar = ftbVar.a;
                                    if (dtbVar != null) {
                                        dtbVar.d(arrayList20, po1Var);
                                        Choreographer.getInstance().postFrameCallback(ftbVar.b);
                                    } else {
                                        ftbVar.c.add(new etb(arrayList20, po1Var));
                                    }
                                    arrayList14.add((View) arrayList20.get(0));
                                    mc9Var.G0();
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
                            hashMap = pc2Var.J;
                            if (i < size) {
                                break;
                            }
                            Object obj3 = arrayList6.get(i);
                            int i18 = i + 1;
                            pd9 pd9Var3 = (pd9) obj3;
                            boolean z15 = arrayList16.remove(pd9Var3) && z4;
                            if (d21.a) {
                                arrayList2 = arrayList6;
                                i3 = size;
                                ve4.b("animate remove impl ".concat(z15 ? " with thanos" : ""));
                            } else {
                                arrayList2 = arrayList6;
                                i3 = size;
                            }
                            View view6 = pd9Var3.a;
                            arrayList15.add(pd9Var3);
                            if (!z15 || (gm1Var = pc2Var.U) == null) {
                                i4 = i18;
                                z7 = z4;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 0.0f);
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                ofFloat.setDuration(pc2Var.d);
                                ofFloat.addListener(new kc2(pc2Var, view6, pd9Var3));
                                hashMap.put(pd9Var3, ofFloat);
                                ofFloat.start();
                            } else {
                                ftb ftbVar2 = (ftb) gm1Var.run();
                                i4 = i18;
                                po1 po1Var2 = new po1(pc2Var, view6, pd9Var3, (byte) 20);
                                dtb dtbVar2 = ftbVar2.a;
                                if (dtbVar2 != null) {
                                    dtbVar2.b(1.0f, view6, po1Var2);
                                    Choreographer.getInstance().postFrameCallback(ftbVar2.b);
                                } else {
                                    ftbVar2.c.add(new etb(view6, po1Var2));
                                }
                                arrayList14.add(view6);
                                z7 = z4;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                            }
                            mc9Var.G0();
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
                            pc2Var.u.add(arrayList21);
                            arrayList7.clear();
                            p6 p6Var = new p6(pc2Var, arrayList21, z14, b);
                            if (!pc2Var.C || isEmpty9) {
                                p6Var.run();
                            } else {
                                View view7 = ((xd3) arrayList21.get(0)).a.a;
                                WeakHashMap weakHashMap = knc.a;
                                view7.postOnAnimationDelayed(p6Var, 0L);
                            }
                        }
                        if (!z3) {
                            ArrayList arrayList22 = new ArrayList();
                            arrayList22.addAll(arrayList8);
                            pc2Var.v.add(arrayList22);
                            arrayList8.clear();
                            dxd dxdVar = new dxd((Object) pc2Var, (Object) arrayList22, false, (byte) 4);
                            if (!pc2Var.C || isEmpty9) {
                                dxdVar.run();
                            } else {
                                View view8 = ((wd3) arrayList22.get(0)).a.a;
                                WeakHashMap weakHashMap2 = knc.a;
                                view8.postOnAnimationDelayed(dxdVar, 0L);
                            }
                        }
                        if (!isEmpty12) {
                            ArrayList arrayList23 = new ArrayList();
                            arrayList23.addAll(arrayList9);
                            arrayList9.clear();
                            Collections.sort(arrayList23, new ta((byte) 23));
                            int i19 = 0;
                            for (int size5 = arrayList23.size(); i19 < size5; size5 = i2) {
                                int i20 = i19 + 1;
                                pd9 pd9Var4 = (pd9) arrayList23.get(i19);
                                if (d21.a) {
                                    ve4.b("animate add impl");
                                }
                                View view9 = pd9Var4.a;
                                ArrayList arrayList24 = arrayList;
                                arrayList24.add(pd9Var4);
                                if (pd9Var4 == pc2Var.O) {
                                    view9.setAlpha(1.0f);
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                if (view9 instanceof ld2) {
                                    ld2 ld2Var3 = (ld2) view9;
                                    if (ld2Var3.getAnimationOffsetX() != 0.0f) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(ld2Var3, ld2Var3.Bd, ld2Var3.getAnimationOffsetX(), 0.0f));
                                    }
                                    ld2Var3.setPivotX(((ld2Var3.getBackgroundDrawableRight() - ld2Var3.getBackgroundDrawableLeft()) / 2.0f) + ld2Var3.getBackgroundDrawableLeft());
                                    view9.animate().translationY(0.0f).setDuration(pc2Var.c).start();
                                } else {
                                    view9.animate().translationX(0.0f).translationY(0.0f).setDuration(pc2Var.c).start();
                                }
                                long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view9.getBottom() / mc9Var.getMeasuredHeight()))) * 100.0f);
                                if (!(view9 instanceof ld2)) {
                                    i2 = size5;
                                } else if (pd9Var4 == pc2Var.O) {
                                    nb2 nb2Var = pc2Var.P;
                                    if (nb2Var != null) {
                                        nb2Var.h.setAlpha(0.0f);
                                    }
                                    mc9Var.setClipChildren(false);
                                    final ld2 ld2Var4 = (ld2) view9;
                                    View view10 = (View) pc2Var.P.getParent();
                                    float x = view10.getX() + pc2Var.P.getX() + pc2Var.P.h.getX();
                                    float y = view10.getY() + pc2Var.P.getY() + pc2Var.P.h.getY();
                                    float x2 = ld2Var4.getX() + mc9Var.getX() + ld2Var4.getPhotoImage().L0;
                                    float y2 = ld2Var4.getY() + mc9Var.getY() + ld2Var4.getPhotoImage().M0;
                                    final float width = pc2Var.P.h.getWidth();
                                    final float height = pc2Var.P.h.getHeight();
                                    final float f2 = ld2Var4.getPhotoImage().N0;
                                    final float f3 = ld2Var4.getPhotoImage().O0;
                                    final float f4 = x - x2;
                                    final float f5 = y - y2;
                                    final float f6 = ld2Var4.getPhotoImage().L0;
                                    final float f7 = ld2Var4.getPhotoImage().M0;
                                    ld2Var4.getTransitionParams().g0 = true;
                                    ld2Var4.getTransitionParams().K1 = true;
                                    ld2Var4.getPhotoImage().i0(f6 + f4, f6 + f5, width, height);
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ic2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            ld2 ld2Var5 = ld2.this;
                                            ld2Var5.getTransitionParams().L1 = floatValue;
                                            if (ld2Var5.getTransitionParams().L1 > 1.0f) {
                                                ld2Var5.getTransitionParams().L1 = 1.0f;
                                            }
                                            float f8 = 1.0f - floatValue;
                                            ld2Var5.getPhotoImage().i0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                            ld2Var5.invalidate();
                                        }
                                    });
                                    i2 = size5;
                                    pc2Var = this;
                                    ofFloat2.addListener(new jc2(pc2Var, ld2Var4, f6, f7, f2, f3));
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
                                    if (pd9Var4 != pc2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new kc2(pc2Var, pd9Var4, view9));
                                    hashMap.put(pd9Var4, animatorSet);
                                    animatorSet.start();
                                    i19 = i20;
                                    arrayList = arrayList24;
                                } else {
                                    i2 = size5;
                                    o87 currentMessagesGroup2 = ((ld2) view9).getCurrentMessagesGroup();
                                    if (currentMessagesGroup2 != null) {
                                        Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                        HashMap hashMap2 = pc2Var.M;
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
                                if (pd9Var4 != pc2Var.O) {
                                }
                                animatorSet.addListener(new kc2(pc2Var, pd9Var4, view9));
                                hashMap.put(pd9Var4, animatorSet);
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
                    hashMap = pc2Var.J;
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
        ofFloat3.addUpdateListener(new gt1(pc2Var, (byte) 8));
        ofFloat3.setDuration(pc2Var.d + 250);
        ofFloat3.start();
    }

    @Override // yd3, sra
    public final void p(pd9 pd9Var) {
        R(pd9Var);
        View view = pd9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof ld2) {
            ((ld2) view).getTransitionParams().i = true;
        }
        this.q.add(pd9Var);
    }

    @Override // yd3, sra
    public final boolean q(pd9 pd9Var, pd9 pd9Var2, w59 w59Var, int i, int i2, int i3, int i4) {
        if (pd9Var == pd9Var2) {
            return r(pd9Var, w59Var, i, i2, i3, i4);
        }
        View view = pd9Var.a;
        float animationOffsetX = view instanceof ld2 ? ((ld2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(pd9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof ld2) {
            ((ld2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = pd9Var2.a;
        R(pd9Var2);
        if (view2 instanceof ld2) {
            ((ld2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new wd3(pd9Var, pd9Var2, i, i2, i3, i4));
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
    @Override // yd3, sra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(pd9 pd9Var, w59 w59Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        ld2 ld2Var;
        em1 em1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        o87 o87Var;
        int i7;
        boolean O3;
        View view2 = pd9Var.a;
        if (view2 instanceof ld2) {
            ld2 ld2Var2 = (ld2) view2;
            translationX = i + ((int) ld2Var2.getAnimationOffsetX());
            i5 = ld2Var2.getTransitionParams().t2 != ld2Var2.getTopMediaOffset() ? (ld2Var2.getTransitionParams().t2 - ld2Var2.getTopMediaOffset()) + i2 : i2;
            ld2Var = ld2Var2;
            em1Var = null;
        } else if (view2 instanceof em1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            em1Var = (em1) view2;
            ld2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            ld2Var = null;
            em1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (ld2Var != null) {
            float f7 = ld2Var.getPhotoImage().L0;
            float f8 = ld2Var.getPhotoImage().M0;
            float f9 = ld2Var.getPhotoImage().N0;
            float f10 = ld2Var.getPhotoImage().O0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = ld2Var.getPhotoImage().X0[i9];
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
        R(pd9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        em1 em1Var2 = em1Var;
        oc2 oc2Var = new oc2(pd9Var, i8, translationY, i3, i4);
        if (ld2Var != null) {
            sd2 transitionParams = ld2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            o87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                ld2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = w59Var instanceof nc2;
            mc9 mc9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = ld2Var.getPhotoImage();
                view = view2;
                nc2 nc2Var = (nc2) w59Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || nc2Var.h == f || nc2Var.g == f) ? false : true;
                oc2Var.n = z3;
                if (z3) {
                    mc9Var.setClipChildren(false);
                    mc9Var.invalidate();
                    transitionParams.g0 = true;
                    if (ld2Var.getMessageObject().g4()) {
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
                    float f13 = nc2Var.e;
                    if (f12 == f13 && transitionParams.o0 == nc2Var.f && transitionParams.q0 == nc2Var.h && transitionParams.p0 == nc2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        oc2Var.n = false;
                    } else {
                        oc2Var.o = f13;
                        oc2Var.p = nc2Var.f;
                        oc2Var.q = nc2Var.g;
                        oc2Var.r = nc2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            n87 n87Var = currentMessagesGroup.m;
                            boolean z5 = n87Var.o;
                            if (z4 != z5) {
                                n87Var.n = z5 ? 1.0f : f;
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
                        ld2Var.x3(oc2Var.o, oc2Var.p, oc2Var.q, oc2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((O3 = ld2Var.getMessageObject().O3())) {
                        oc2Var.v = ld2Var.getBackgroundDrawableBottom() - rect.bottom;
                        oc2Var.u = ld2Var.getBackgroundDrawableTop() - rect.top;
                        if (ld2Var.b7 == transitionParams.F0) {
                            oc2Var.s = ld2Var.getBackgroundDrawableLeft() - rect.left;
                            oc2Var.t = ld2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (O3) {
                            oc2Var.s = ld2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            oc2Var.t = ld2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        oc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -oc2Var.s;
                        transitionParams.i0 = -oc2Var.t;
                        transitionParams.k0 = -oc2Var.u;
                        transitionParams.j0 = -oc2Var.v;
                        mc9Var.setClipChildren(false);
                        mc9Var.invalidate();
                    } else {
                        oc2Var.v = ld2Var.getBackgroundDrawableBottom() - rect.bottom;
                        oc2Var.u = ld2Var.getBackgroundDrawableTop() - rect.top;
                        if (ld2Var.b7 == transitionParams.F0) {
                        }
                        oc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -oc2Var.s;
                        transitionParams.i0 = -oc2Var.t;
                        transitionParams.k0 = -oc2Var.u;
                        transitionParams.j0 = -oc2Var.v;
                        mc9Var.setClipChildren(false);
                        mc9Var.invalidate();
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
                    mc9 mc9Var2 = (mc9) view.getParent();
                    n87 n87Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < mc9Var2.getChildCount()) {
                        View childAt = mc9Var2.getChildAt(i15);
                        if (childAt instanceof ld2) {
                            ld2 ld2Var3 = (ld2) childAt;
                            if (ld2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !ld2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = ld2Var3.getBackgroundDrawableLeft() + ld2Var3.getLeft();
                                o87Var = currentMessagesGroup;
                                int backgroundDrawableRight = ld2Var3.getBackgroundDrawableRight() + ld2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = ld2Var3.getBackgroundDrawableTop() + ld2Var3.getPaddingTop() + ld2Var3.getTop();
                                int backgroundDrawableBottom = ld2Var3.getBackgroundDrawableBottom() + ld2Var3.getPaddingTop() + ld2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (ld2Var3.getTransitionParams().w0 || n87Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = o87Var;
                            }
                        }
                        o87Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = o87Var;
                    }
                    n87Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        oc2Var.j = false;
                        n87Var2.j = false;
                    } else {
                        int i20 = (-i16) + n87Var2.b;
                        oc2Var.f = i20;
                        int i21 = (-i17) + n87Var2.d;
                        oc2Var.g = i21;
                        int i22 = (-i18) + n87Var2.a;
                        oc2Var.h = i22;
                        int i23 = (-i19) + n87Var2.c;
                        oc2Var.i = i23;
                        oc2Var.j = true;
                        n87Var2.j = true;
                        n87Var2.f = i20;
                        n87Var2.h = i21;
                        n87Var2.e = i22;
                        n87Var2.g = i23;
                        n87Var2.n = n87Var2.o ? 1.0f : f;
                        mc9Var2.setClipChildren(false);
                        mc9Var2.invalidate();
                    }
                    n87Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(ld2Var.getMessageObject().e1());
            HashMap hashMap = this.H;
            o87 o87Var2 = (o87) hashMap.get(valueOf);
            if (o87Var2 != null) {
                n87 n87Var3 = o87Var2.m;
                hashMap.remove(Integer.valueOf(ld2Var.getMessageObject().e1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = ld2Var.getBackgroundDrawableLeft() + ld2Var.getLeft();
                    int backgroundDrawableRight2 = ld2Var.getBackgroundDrawableRight() + ld2Var.getLeft();
                    int backgroundDrawableTop2 = ld2Var.getBackgroundDrawableTop() + ld2Var.getPaddingTop() + ld2Var.getTop();
                    int backgroundDrawableBottom2 = ld2Var.getBackgroundDrawableBottom() + ld2Var.getPaddingTop() + ld2Var.getTop();
                    oc2Var.w = true;
                    transitionParams.x0 = true;
                    oc2Var.s = backgroundDrawableLeft2 - n87Var3.a;
                    oc2Var.t = backgroundDrawableRight2 - n87Var3.c;
                    oc2Var.u = backgroundDrawableTop2 - n87Var3.b;
                    oc2Var.v = backgroundDrawableBottom2 - n87Var3.d;
                    oc2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - ld2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-oc2Var.t) - ld2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-oc2Var.u) - ld2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-oc2Var.v) - ld2Var.getTranslationY());
                    transitionParams.D0 = true;
                    mc9Var.setClipChildren(false);
                    mc9Var.invalidate();
                } else {
                    n87Var3.i = true;
                }
            }
            l87 l87Var = ld2Var.M;
            if (transitionParams.z0 != (ld2Var.F6 || ld2Var.K || (l87Var != null && (l87Var.l & 8) == 0 && ld2Var.L.i))) {
                z = true;
                oc2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            oc2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.L1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !oc2Var.n && !oc2Var.w && !oc2Var.j && !oc2Var.k && !oc2Var.l && !a) {
                v(pd9Var);
                return false;
            }
        } else if (em1Var2 != null) {
            dm1 transitionParams2 = em1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean a2 = !transitionParams2.a ? false : transitionParams2.d.F0.a();
            oc2Var.m = a2;
            if (a2) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !a2) {
                v(pd9Var);
                return false;
            }
        } else if (view2 instanceof br0) {
            ((br0) view2).setAnimating(true);
        } else if (view2 instanceof ghc) {
            ((ghc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(pd9Var);
            return false;
        }
        this.r.add(oc2Var);
        F();
        return true;
    }

    @Override // yd3, sra
    public final void s(pd9 pd9Var, w59 w59Var) {
        if (d21.a) {
            ve4.b("animate remove");
        }
        super.s(pd9Var, w59Var);
        View view = pd9Var.a;
        if (w59Var != null) {
            int i = w59Var.c;
            int top = view.getTop();
            int left = view.getLeft() - w59Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof ld2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            ld2 ld2Var = (ld2) view;
            if (left != 0) {
                ld2Var.setAnimationOffsetX(-left);
            }
            if (w59Var instanceof nc2) {
                nc2 nc2Var = (nc2) w59Var;
                ld2Var.x3(nc2Var.e, nc2Var.f, nc2Var.g, nc2Var.h);
            }
        }
    }
}
