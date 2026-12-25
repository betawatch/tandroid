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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class ff2 extends rh3 {
    public static final k93 V = new k93(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final wx1 F;
    public final un9 G;
    public boolean N;
    public vo9 O;
    public ce2 P;
    public boolean Q;
    public final z6c R;
    public zp1 T;
    public ko1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public ff2(wx1 wx1Var, un9 un9Var, z6c z6cVar) {
        this.R = z6cVar;
        this.F = wx1Var;
        this.G = un9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(vo9 vo9Var) {
        View view = vo9Var.a;
        if (!(view instanceof dg2)) {
            return false;
        }
        dg2 dg2Var = (dg2) view;
        return (dg2Var.getAdditionalPaddingHeight() <= 0 || dg2Var.getMessageObject() == null || dg2Var.getMessageObject().a4()) ? false : true;
    }

    @Override // rh3
    public final void B(ph3 ph3Var) {
        ff2 ff2Var;
        ph3 ph3Var2;
        vo9 vo9Var = ph3Var.a;
        View view = vo9Var == null ? null : vo9Var.a;
        vo9 vo9Var2 = ph3Var.b;
        View view2 = vo9Var2 != null ? vo9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(ph3Var.a);
            duration.translationX(ph3Var.e - ph3Var.c);
            duration.translationY(ph3Var.f - ph3Var.d);
            ff2Var = this;
            ph3Var2 = ph3Var;
            duration.alpha(0.0f).setListener(new cf2(ff2Var, ph3Var2, duration, view, (byte) 0)).start();
        } else {
            ff2Var = this;
            ph3Var2 = ph3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(ph3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new cf2(ff2Var, ph3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // rh3
    public final void C(vo9 vo9Var, qh3 qh3Var) {
        S(vo9Var, qh3Var, false);
    }

    @Override // rh3
    public final boolean J(ph3 ph3Var, vo9 vo9Var) {
        m6c m6cVar;
        if (e41.a) {
            rk4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(vo9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = vo9Var.a;
        if (this.K.contains(view) && (m6cVar = (m6c) this.U.run()) != null) {
            m6cVar.a(view);
        }
        if (ph3Var.b == vo9Var) {
            ph3Var.b = null;
        } else {
            if (ph3Var.a != vo9Var) {
                return false;
            }
            ph3Var.a = null;
        }
        X(view);
        d(vo9Var);
        return true;
    }

    @Override // rh3
    public final long L() {
        return 0L;
    }

    @Override // rh3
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
    public final void S(final vo9 vo9Var, qh3 qh3Var, boolean z) {
        vo9 vo9Var2;
        kg2 kg2Var;
        int i;
        dg2 dg2Var;
        boolean z2;
        float f;
        boolean z3;
        final ef2 ef2Var;
        final dg2 dg2Var2;
        kg2 kg2Var2;
        final byte b;
        final kg2 kg2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = qh3Var.c;
        int i3 = qh3Var.e;
        View view = vo9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(vo9Var);
        final ef2 ef2Var2 = (ef2) qh3Var;
        if (this.F != null) {
            if (view instanceof ct0) {
                ct0 ct0Var = (ct0) view;
                float translationY = ct0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new bf2(this, ct0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof gvc) {
                gvc gvcVar = (gvc) view;
                float translationY2 = gvcVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new bf2(this, gvcVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            vo9Var2 = vo9Var;
            if (z) {
                k93 k93Var = this.o;
                if (k93Var != null) {
                    animatorSet.setInterpolator(k93Var);
                }
            } else {
                animatorSet.setInterpolator(k93.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new ct1(this, vo9Var2, i4, view));
            animatorSet.start();
            this.J.put(vo9Var2, animatorSet);
        }
        if (view instanceof dg2) {
            final dg2 dg2Var3 = (dg2) view;
            final kg2 transitionParams = dg2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(dg2Var3, dg2Var3.me, 0.0f));
            if (ef2Var2.n) {
                dg2Var3.J3(ef2Var2.o, ef2Var2.p, ef2Var2.q, ef2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = dg2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : dg2Var3.getCurrentMessagesGroup().m.n;
                final float l2 = dg2Var3.getCurrentMessagesGroup() == null ? dg2Var3.l2() : dg2Var3.getCurrentMessagesGroup().c;
                if (f2 != l2) {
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
                        iArr[i5] = dg2Var3.getPhotoImage().a1[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: ve2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ef2 ef2Var3 = ef2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = ef2Var3.o * f3;
                        kg2 kg2Var4 = transitionParams;
                        float f5 = (kg2Var4.n0 * floatValue) + f4;
                        float f6 = (kg2Var4.o0 * floatValue) + (ef2Var3.p * f3);
                        float f7 = (kg2Var4.p0 * floatValue) + (ef2Var3.q * f3);
                        float f8 = (kg2Var4.q0 * floatValue) + (ef2Var3.r * f3);
                        boolean z5 = z4;
                        dg2 dg2Var4 = dg2Var3;
                        if (z5) {
                            float f9 = (l2 * floatValue) + (f2 * f3);
                            kg2Var4.v0 = f9;
                            if (dg2Var4.getCurrentMessagesGroup() != null) {
                                dg2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (kg2Var4.C0) {
                            ImageReceiver photoImage = dg2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = kg2Var4.B0;
                            photoImage.q0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        dg2Var4.J3(f5, f6, f7, f8);
                        vo9Var.a.invalidate();
                    }
                };
                kg2Var = transitionParams;
                dg2Var = dg2Var3;
                vo9Var2 = vo9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                kg2Var = transitionParams;
                i = 2;
                dg2Var = dg2Var3;
                vo9Var2 = vo9Var;
                z2 = false;
            }
            if (ef2Var2.v == 0 && ef2Var2.t == 0 && ef2Var2.u == 0 && ef2Var2.s == 0) {
                f = 0.0f;
                kg2Var.l0 = 0.0f;
                kg2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                un9 un9Var = this.G;
                un9Var.setClipChildren(z2);
                un9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = ef2Var2.l;
                int i7 = ef2Var2.s;
                if (z5) {
                    kg2Var.l0 = -i7;
                    kg2Var.m0 = -ef2Var2.t;
                } else {
                    kg2Var.l0 = (-i7) - dg2Var.getAnimationOffsetX();
                    kg2Var.m0 = (-ef2Var2.t) - dg2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new im(ef2Var2, kg2Var, dg2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                ef2Var2.j = z3;
            }
            if (ef2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                kg2 kg2Var4 = kg2Var;
                final kh7 kh7Var = currentMessagesGroup.m;
                final un9 un9Var2 = (un9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                kg2Var2 = kg2Var4;
                final float f4 = f;
                ef2Var = ef2Var2;
                dg2Var2 = dg2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: we2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ef2 ef2Var3 = ef2Var;
                        kh7 kh7Var2 = kh7.this;
                        kh7Var2.f = ef2Var3.f * floatValue;
                        kh7Var2.h = ef2Var3.g * floatValue;
                        kh7Var2.e = ef2Var3.h * floatValue;
                        kh7Var2.g = ef2Var3.i * floatValue;
                        if (z6) {
                            kh7Var2.n = pl4.z(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        un9 un9Var3 = un9Var2;
                        if (un9Var3 != null) {
                            un9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new p01(kh7Var, (byte) 26));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                ef2Var = ef2Var2;
                dg2Var2 = dg2Var;
                kg2Var2 = kg2Var;
                b = 0;
            }
            if (ef2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                kg2Var3 = kg2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        dg2 dg2Var4 = dg2Var2;
                        kg2 kg2Var5 = kg2Var3;
                        switch (b4) {
                            case 0:
                                kg2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                dg2Var4.invalidate();
                                break;
                            default:
                                kg2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                dg2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                kg2Var3 = kg2Var2;
            }
            if (ef2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                kg2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        dg2 dg2Var4 = dg2Var2;
                        kg2 kg2Var5 = kg2Var3;
                        switch (b4) {
                            case 0:
                                kg2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                dg2Var4.invalidate();
                                break;
                            default:
                                kg2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                dg2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            vo9Var2 = vo9Var;
            if (view instanceof do1) {
                do1 do1Var = (do1) view;
                co1 transitionParams2 = do1Var.getTransitionParams();
                if (ef2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new gm(transitionParams2, do1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new ct1(this, vo9Var2, i4, view));
        animatorSet.start();
        this.J.put(vo9Var2, animatorSet);
    }

    public final void T() {
        m6c m6cVar;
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
        if (this.K.isEmpty() || (m6cVar = (m6c) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = m6cVar.c;
        if (m6cVar.e) {
            return;
        }
        m6cVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            l6c l6cVar = (l6c) obj2;
            Runnable runnable = l6cVar.d;
            if (runnable != null) {
                m6c.b(runnable);
                l6cVar.d = null;
            }
        }
        arrayList2.clear();
        k6c k6cVar = m6cVar.a;
        if (k6cVar != null) {
            k6cVar.g();
        }
        Runnable runnable2 = m6cVar.d;
        if (runnable2 != null) {
            m6cVar.d = null;
            m6c.b(runnable2);
        }
    }

    public final void U(lh7 lh7Var) {
        if (lh7Var == null) {
            return;
        }
        ArrayList arrayList = lh7Var.d;
        kh7 kh7Var = lh7Var.m;
        if (arrayList.size() == 0) {
            kh7Var.i = true;
            return;
        }
        if (kh7Var.b == 0 && kh7Var.d == 0 && kh7Var.a == 0 && kh7Var.c == 0) {
            un9 un9Var = this.G;
            int childCount = un9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = un9Var.getChildAt(i);
                if (childAt instanceof dg2) {
                    dg2 dg2Var = (dg2) childAt;
                    qh7 messageObject = dg2Var.getMessageObject();
                    if (dg2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        kh7Var.b = dg2Var.getBackgroundDrawableTop() + dg2Var.getPaddingTop() + dg2Var.getTop();
                        kh7Var.d = dg2Var.getBackgroundDrawableBottom() + dg2Var.getPaddingTop() + dg2Var.getTop();
                        kh7Var.a = dg2Var.getBackgroundDrawableLeft() + dg2Var.getLeft();
                        kh7Var.c = dg2Var.getBackgroundDrawableRight() + dg2Var.getLeft();
                        kh7Var.o = dg2Var.l2();
                        kh7Var.k = dg2Var.V2();
                        kh7Var.l = dg2Var.U2();
                        kh7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(lh7Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof ct0;
        un9 un9Var = this.G;
        if (z) {
            int measuredHeight = (un9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((ct0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof gvc) {
            int measuredHeight2 = (un9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((gvc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof dg2) {
            dg2 dg2Var = (dg2) view;
            dg2Var.getTransitionParams().e();
            dg2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof do1)) {
                view.setTranslationX(0.0f);
                return;
            }
            co1 transitionParams = ((do1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void Y(zp1 zp1Var, ko1 ko1Var) {
        this.T = zp1Var;
        this.U = ko1Var;
    }

    public final boolean Z(View view) {
        vo9 W;
        if (this.N || (W = this.G.W(view)) == null) {
            return false;
        }
        return this.q.contains(W) || this.y.contains(W);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005c A[LOOP:3: B:30:0x0056->B:32:0x005c, LOOP_END] */
    @Override // o4b, eo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(vo9 vo9Var, gh9 gh9Var, gh9 gh9Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(vo9Var, gh9Var, gh9Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((vo9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (!V((vo9) arrayList.get(i3))) {
                    }
                }
                i = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    i += ((vo9) arrayList.get(i4)).a.getHeight();
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((vo9) arrayList.get(i5)).a.setTranslationY(i);
                }
            }
            i = 0;
            while (i5 < arrayList.size()) {
            }
        }
        return a;
    }

    public final boolean a0(View view) {
        vo9 W = this.G.W(view);
        if (W != null) {
            return this.p.contains(W) || this.A.contains(W);
        }
        return false;
    }

    @Override // rh3, eo9
    public final void f(vo9 vo9Var) {
        m6c m6cVar;
        Animator animator = (Animator) this.J.remove(vo9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = vo9Var.a;
        if (this.K.contains(view) && (m6cVar = (m6c) this.U.run()) != null) {
            m6cVar.a(view);
        }
        if (this.A.remove(vo9Var)) {
            view.setVisibility(0);
            d(vo9Var);
        }
        super.f(vo9Var);
        X(view);
    }

    @Override // rh3, eo9
    public void g() {
        if (e41.a) {
            rk4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lh7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        ce2 ce2Var = this.P;
        if (ce2Var != null) {
            ce2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            qh3 qh3Var = (qh3) arrayList2.get(size2);
            X(qh3Var.a.a);
            v(qh3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            vo9 vo9Var = (vo9) arrayList3.get(size3);
            X(vo9Var.a);
            d(vo9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            vo9 vo9Var2 = (vo9) arrayList4.get(size4);
            X(vo9Var2.a);
            u(vo9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((ph3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    qh3 qh3Var2 = (qh3) arrayList7.get(size7);
                    X(qh3Var2.a.a);
                    v(qh3Var2.a);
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
                    vo9 vo9Var3 = (vo9) arrayList9.get(size9);
                    X(vo9Var3.a);
                    u(vo9Var3);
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
                    I((ph3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                vo9 vo9Var4 = (vo9) arrayList12.remove(size12);
                vo9Var4.a.setVisibility(0);
                X(vo9Var4.a);
                d(vo9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // eo9
    public final long i() {
        return 250L;
    }

    @Override // eo9
    public final long j() {
        return 250L;
    }

    @Override // eo9
    public final gh9 l(so9 so9Var, vo9 vo9Var, int i, List list) {
        gh9 l = super.l(so9Var, vo9Var, i, list);
        View view = vo9Var.a;
        if (!(view instanceof dg2)) {
            return l;
        }
        df2 df2Var = new df2((byte) 4);
        df2Var.b = l.b;
        df2Var.c = l.c;
        kg2 transitionParams = ((dg2) view).getTransitionParams();
        df2Var.e = transitionParams.b;
        df2Var.f = transitionParams.c;
        df2Var.g = transitionParams.d;
        df2Var.h = transitionParams.e;
        return df2Var;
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
    @Override // rh3, eo9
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
        ko1 ko1Var;
        int i5;
        ArrayList arrayList6;
        lh7 currentMessagesGroup;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList7;
        qh7 messageObject;
        zp1 zp1Var;
        int i6;
        int i7;
        boolean z12;
        wx1 wx1Var;
        Runnable runnable;
        qj7 qj7Var;
        int i8;
        ff2 ff2Var = this;
        ArrayList arrayList8 = ff2Var.p;
        boolean isEmpty = arrayList8.isEmpty();
        ArrayList arrayList9 = ff2Var.r;
        boolean isEmpty2 = arrayList9.isEmpty();
        ArrayList arrayList10 = ff2Var.s;
        boolean isEmpty3 = arrayList10.isEmpty();
        ArrayList arrayList11 = ff2Var.q;
        boolean isEmpty4 = arrayList11.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z13 = ff2Var.N;
        un9 un9Var = ff2Var.G;
        if (z13) {
            z = false;
            for (0; i8 < arrayList11.size(); i8 + 1) {
                if (ff2Var.Q) {
                    i8 = ((vo9) arrayList11.get(i8)).c() != (un9Var.getAdapter() == null ? 0 : un9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((vo9) arrayList11.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
            for (int i9 = 0; i9 < arrayList11.size(); i9++) {
                if (!V((vo9) arrayList11.get(i9))) {
                }
            }
            ff2Var.W();
            ArrayList arrayList12 = ff2Var.y;
            float f = 1.0f;
            if (z) {
                boolean isEmpty5 = arrayList8.isEmpty();
                boolean isEmpty6 = arrayList9.isEmpty();
                boolean isEmpty7 = arrayList10.isEmpty();
                boolean isEmpty8 = arrayList11.isEmpty();
                if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                    boolean z14 = (ff2Var.U == null || (zp1Var = ff2Var.T) == null || !((Boolean) zp1Var.run()).booleanValue()) ? false : true;
                    ArrayList arrayList13 = ff2Var.K;
                    ArrayList arrayList14 = ff2Var.A;
                    ArrayList arrayList15 = arrayList13;
                    ArrayList arrayList16 = ff2Var.S;
                    if (z14) {
                        boolean z15 = true;
                        int i10 = 0;
                        LongSparseArray longSparseArray = null;
                        while (i10 < arrayList8.size()) {
                            vo9 vo9Var = (vo9) arrayList8.get(i10);
                            if (arrayList16.contains(vo9Var)) {
                                z9 = isEmpty6;
                                View view = vo9Var.a;
                                z10 = isEmpty7;
                                if ((view instanceof dg2) && ((dg2) view).getCurrentMessagesGroup() != null && (messageObject = ((dg2) vo9Var.a).getMessageObject()) != null && messageObject.g1() != 0) {
                                    if (longSparseArray == null) {
                                        longSparseArray = new LongSparseArray();
                                    }
                                    z11 = isEmpty8;
                                    arrayList7 = arrayList12;
                                    ArrayList arrayList17 = (ArrayList) longSparseArray.get(messageObject.g1());
                                    if (arrayList17 == null) {
                                        long g1 = messageObject.g1();
                                        ArrayList arrayList18 = new ArrayList();
                                        longSparseArray.put(g1, arrayList18);
                                        arrayList17 = arrayList18;
                                    }
                                    arrayList16.remove(vo9Var);
                                    arrayList8.remove(i10);
                                    i10--;
                                    arrayList17.add(vo9Var);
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
                                    View view2 = ((vo9) arrayList19.get(0)).a;
                                    if (!(view2 instanceof dg2) || (currentMessagesGroup = ((dg2) view2).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                        if (e41.a) {
                                            rk4.b("animate remove group impl with thanos");
                                        }
                                        arrayList14.addAll(arrayList19);
                                        m6c m6cVar = (m6c) ff2Var.U.run();
                                        for (int i12 = 0; i12 < arrayList19.size(); i12++) {
                                        }
                                        ArrayList arrayList20 = new ArrayList();
                                        i5 = i11;
                                        for (int i13 = 0; i13 < arrayList19.size(); i13++) {
                                            arrayList20.add(((vo9) arrayList19.get(i13)).a);
                                        }
                                        hr1 hr1Var = new hr1(ff2Var, arrayList20, arrayList19, (byte) 17);
                                        k6c k6cVar = m6cVar.a;
                                        if (k6cVar != null) {
                                            k6cVar.d(arrayList20, hr1Var);
                                            Choreographer.getInstance().postFrameCallback(m6cVar.b);
                                        } else {
                                            m6cVar.c.add(new l6c(arrayList20, hr1Var));
                                        }
                                        arrayList6 = arrayList15;
                                        arrayList6.add((View) arrayList20.get(0));
                                        un9Var.I0();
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
                                hashMap = ff2Var.J;
                                if (i < size) {
                                    break;
                                }
                                Object obj = arrayList8.get(i);
                                int i14 = i + 1;
                                vo9 vo9Var2 = (vo9) obj;
                                boolean z17 = (arrayList16.remove(vo9Var2) && z14) ? b : false;
                                if (e41.a) {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                    rk4.b("animate remove impl ".concat(z17 ? " with thanos" : ""));
                                } else {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                }
                                View view3 = vo9Var2.a;
                                arrayList14.add(vo9Var2);
                                if (!z17 || (ko1Var = ff2Var.U) == null) {
                                    z8 = z5;
                                    Property property = View.ALPHA;
                                    arrayList4 = arrayList2;
                                    float[] fArr = new float[2];
                                    fArr[0] = view3.getAlpha();
                                    fArr[b] = 0.0f;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, fArr);
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                    ofFloat.setDuration(ff2Var.d);
                                    ofFloat.addListener(new af2(ff2Var, view3, vo9Var2));
                                    hashMap.put(vo9Var2, ofFloat);
                                    ofFloat.start();
                                } else {
                                    m6c m6cVar2 = (m6c) ko1Var.run();
                                    z8 = z5;
                                    hr1 hr1Var2 = new hr1(ff2Var, view3, vo9Var2, (byte) 18);
                                    k6c k6cVar2 = m6cVar2.a;
                                    if (k6cVar2 != null) {
                                        k6cVar2.b(1.0f, view3, hr1Var2);
                                        Choreographer.getInstance().postFrameCallback(m6cVar2.b);
                                    } else {
                                        m6cVar2.c.add(new l6c(view3, hr1Var2));
                                    }
                                    arrayList2.add(view3);
                                    arrayList4 = arrayList2;
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                }
                                un9Var.I0();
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
                                ff2Var.u.add(arrayList21);
                                arrayList9.clear();
                                q6 q6Var = new q6(ff2Var, arrayList21, z16, b);
                                if (!ff2Var.C || isEmpty5) {
                                    q6Var.run();
                                } else {
                                    View view4 = ((qh3) arrayList21.get(0)).a.a;
                                    WeakHashMap weakHashMap = b3d.a;
                                    view4.postOnAnimationDelayed(q6Var, 0L);
                                }
                            }
                            if (!z3) {
                                ArrayList arrayList22 = new ArrayList();
                                arrayList22.addAll(arrayList10);
                                ff2Var.v.add(arrayList22);
                                arrayList10.clear();
                                dde ddeVar = new dde(ff2Var, arrayList22, false, (byte) 4);
                                if (!ff2Var.C || isEmpty5) {
                                    ddeVar.run();
                                } else {
                                    View view5 = ((ph3) arrayList22.get(0)).a.a;
                                    WeakHashMap weakHashMap2 = b3d.a;
                                    view5.postOnAnimationDelayed(ddeVar, 0L);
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
                                    vo9 vo9Var3 = (vo9) arrayList23.get(i15);
                                    if (e41.a) {
                                        rk4.b("animate add impl");
                                    }
                                    View view6 = vo9Var3.a;
                                    ArrayList arrayList24 = arrayList;
                                    arrayList24.add(vo9Var3);
                                    if (vo9Var3 == ff2Var.O) {
                                        view6.setAlpha(1.0f);
                                    }
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    if (view6 instanceof dg2) {
                                        dg2 dg2Var = (dg2) view6;
                                        if (dg2Var.getAnimationOffsetX() != 0.0f) {
                                            animatorSet.playTogether(ObjectAnimator.ofFloat(dg2Var, dg2Var.me, dg2Var.getAnimationOffsetX(), 0.0f));
                                        }
                                        dg2Var.setPivotX(((dg2Var.getBackgroundDrawableRight() - dg2Var.getBackgroundDrawableLeft()) / 2.0f) + dg2Var.getBackgroundDrawableLeft());
                                        view6.animate().translationY(0.0f).setDuration(ff2Var.c).start();
                                    } else {
                                        view6.animate().translationX(0.0f).translationY(0.0f).setDuration(ff2Var.c).start();
                                    }
                                    boolean z18 = !V(vo9Var3);
                                    long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view6.getBottom() / un9Var.getMeasuredHeight()))) * 100.0f);
                                    if (!(view6 instanceof dg2)) {
                                        i2 = size2;
                                    } else if (vo9Var3 == ff2Var.O) {
                                        ce2 ce2Var = ff2Var.P;
                                        if (ce2Var != null) {
                                            ce2Var.h.setAlpha(0.0f);
                                        }
                                        un9Var.setClipChildren(false);
                                        final dg2 dg2Var2 = (dg2) view6;
                                        View view7 = (View) ff2Var.P.getParent();
                                        float x = view7.getX() + ff2Var.P.getX() + ff2Var.P.h.getX();
                                        float y = view7.getY() + ff2Var.P.getY() + ff2Var.P.h.getY();
                                        float x2 = dg2Var2.getX() + un9Var.getX() + dg2Var2.getPhotoImage().O0;
                                        float y2 = dg2Var2.getY() + un9Var.getY() + dg2Var2.getPhotoImage().P0;
                                        final float width = ff2Var.P.h.getWidth();
                                        final float height = ff2Var.P.h.getHeight();
                                        final float f2 = dg2Var2.getPhotoImage().Q0;
                                        final float f3 = dg2Var2.getPhotoImage().R0;
                                        final float f4 = x - x2;
                                        final float f5 = y - y2;
                                        final float f6 = dg2Var2.getPhotoImage().O0;
                                        final float f7 = dg2Var2.getPhotoImage().P0;
                                        dg2Var2.getTransitionParams().g0 = true;
                                        dg2Var2.getTransitionParams().M1 = true;
                                        dg2Var2.getPhotoImage().h0(f6 + f4, f6 + f5, width, height);
                                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ye2
                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                dg2 dg2Var3 = dg2.this;
                                                dg2Var3.getTransitionParams().N1 = floatValue;
                                                if (dg2Var3.getTransitionParams().N1 > 1.0f) {
                                                    dg2Var3.getTransitionParams().N1 = 1.0f;
                                                }
                                                float f8 = 1.0f - floatValue;
                                                dg2Var3.getPhotoImage().h0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                                dg2Var3.invalidate();
                                            }
                                        });
                                        i2 = size2;
                                        ff2Var = this;
                                        ofFloat2.addListener(new ze2(ff2Var, dg2Var2, f6, f7, f2, f3));
                                        animatorSet.play(ofFloat2);
                                        max = max;
                                        z18 = false;
                                    } else {
                                        i2 = size2;
                                        lh7 currentMessagesGroup2 = ((dg2) view6).getCurrentMessagesGroup();
                                        if (currentMessagesGroup2 != null) {
                                            Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                            HashMap hashMap2 = ff2Var.M;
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
                                    if (vo9Var3 == ff2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new af2(ff2Var, vo9Var3, view6));
                                    hashMap.put(vo9Var3, animatorSet);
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
                        hashMap = ff2Var.J;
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
                        View view8 = ((vo9) arrayList11.get(i6)).a;
                        if (view8 instanceof dg2) {
                            dg2 dg2Var3 = (dg2) view8;
                            i6 = (dg2Var3.getCurrentPosition() != null && (dg2Var3.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                        }
                        i17 += ((vo9) arrayList11.get(i6)).a.getHeight();
                    }
                    int size3 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj2 = arrayList8.get(i18);
                        i18++;
                        ff2Var.D((vo9) obj2);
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
                            qh3 qh3Var = (qh3) obj3;
                            ff2Var.S(qh3Var.a, qh3Var, false);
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
                            vo9 vo9Var4 = (vo9) arrayList26.get(i20);
                            View view9 = vo9Var4.a;
                            ViewPropertyAnimator animate = view9.animate();
                            arrayList12.add(vo9Var4);
                            view9.setTranslationY(i17);
                            View view10 = vo9Var4.a;
                            view10.setScaleX(f);
                            view10.setScaleY(f);
                            dg2 dg2Var4 = view10 instanceof dg2 ? (dg2) view10 : null;
                            if (dg2Var4 == null || !dg2Var4.getTransitionParams().y0) {
                                view10.setAlpha(f);
                            }
                            wx1 wx1Var2 = ff2Var.F;
                            if (wx1Var2 != null) {
                                ArrayList arrayList27 = wx1Var2.O4;
                                if (dg2Var4 != null && arrayList27.contains(dg2Var4.getMessageObject())) {
                                    arrayList27.remove(dg2Var4.getMessageObject());
                                    ju1 ju1Var = wx1Var2.e0;
                                    if (ju1Var.j0 == null || !((qj7Var = ju1Var.P0) == null || qj7Var.x0)) {
                                        i7 = size5;
                                    } else {
                                        i7 = size5;
                                        if (System.currentTimeMillis() - ju1Var.Q0 > 300) {
                                            z12 = true;
                                            ju1Var.Q0 = -1L;
                                            if (z12) {
                                                if (qh7.d5(dg2Var4.getMessageObject().k)) {
                                                    if (Math.abs(view9.getTranslationY()) < view9.getMeasuredHeight() * 3.0f) {
                                                        new aad(dg2Var4, wx1Var2.e0, ff2Var.G, wx1Var2.ua, ff2Var.R).f.start();
                                                    }
                                                } else if (xwa.o() != 0 && Math.abs(view9.getTranslationY()) < un9Var.getMeasuredHeight()) {
                                                    wx1Var = wx1Var2;
                                                    ValueAnimator valueAnimator = new o4c(dg2Var4, wx1Var2, ff2Var.G, wx1Var2.ua, ff2Var.R).d;
                                                    if (valueAnimator != null) {
                                                        valueAnimator.start();
                                                    }
                                                    ju1 ju1Var2 = wx1Var.e0;
                                                    runnable = ju1Var2.j0;
                                                    if (runnable != null) {
                                                        cn.r(runnable);
                                                        ju1Var2.k0 = true;
                                                        ju1Var2.j0.run();
                                                        ju1Var2.j0 = null;
                                                    }
                                                }
                                                wx1Var = wx1Var2;
                                                ju1 ju1Var22 = wx1Var.e0;
                                                runnable = ju1Var22.j0;
                                                if (runnable != null) {
                                                }
                                            }
                                            animate.translationY(0.0f).setDuration(250L).setInterpolator(ff2Var.o).setListener(new d42(ff2Var, vo9Var4, view9, animate, (byte) 1)).start();
                                            i17 = i17;
                                            i20 = i21;
                                            f = 1.0f;
                                        }
                                    }
                                    z12 = false;
                                    ju1Var.Q0 = -1L;
                                    if (z12) {
                                    }
                                    animate.translationY(0.0f).setDuration(250L).setInterpolator(ff2Var.o).setListener(new d42(ff2Var, vo9Var4, view9, animate, (byte) 1)).start();
                                    i17 = i17;
                                    i20 = i21;
                                    f = 1.0f;
                                }
                            }
                            i7 = size5;
                            animate.translationY(0.0f).setDuration(250L).setInterpolator(ff2Var.o).setListener(new d42(ff2Var, vo9Var4, view9, animate, (byte) 1)).start();
                            i17 = i17;
                            i20 = i21;
                            f = 1.0f;
                        }
                        arrayList26.clear();
                    }
                }
            }
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat3.addUpdateListener(new av1(ff2Var, (byte) 9));
            ofFloat3.setDuration(ff2Var.d + 250);
            ofFloat3.start();
        }
        z = false;
        ff2Var.W();
        ArrayList arrayList122 = ff2Var.y;
        float f8 = 1.0f;
        if (z) {
        }
        ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat32.addUpdateListener(new av1(ff2Var, (byte) 9));
        ofFloat32.setDuration(ff2Var.d + 250);
        ofFloat32.start();
    }

    @Override // rh3, o4b
    public final void p(vo9 vo9Var) {
        R(vo9Var);
        View view = vo9Var.a;
        view.setAlpha(0.0f);
        if (V(vo9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof dg2) {
            ((dg2) view).getTransitionParams().i = true;
        }
        this.q.add(vo9Var);
    }

    @Override // rh3, o4b
    public final boolean q(vo9 vo9Var, vo9 vo9Var2, gh9 gh9Var, int i, int i2, int i3, int i4) {
        if (vo9Var == vo9Var2) {
            return r(vo9Var, gh9Var, i, i2, i3, i4);
        }
        View view = vo9Var.a;
        float animationOffsetX = view instanceof dg2 ? ((dg2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(vo9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof dg2) {
            ((dg2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = vo9Var2.a;
        R(vo9Var2);
        if (view2 instanceof dg2) {
            ((dg2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new ph3(vo9Var, vo9Var2, i, i2, i3, i4));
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
    @Override // rh3, o4b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(vo9 vo9Var, gh9 gh9Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        dg2 dg2Var;
        do1 do1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        lh7 lh7Var;
        int i7;
        boolean a4;
        View view2 = vo9Var.a;
        if (view2 instanceof dg2) {
            dg2 dg2Var2 = (dg2) view2;
            translationX = i + ((int) dg2Var2.getAnimationOffsetX());
            i5 = dg2Var2.getTransitionParams().v2 != dg2Var2.getTopMediaOffset() ? (dg2Var2.getTransitionParams().v2 - dg2Var2.getTopMediaOffset()) + i2 : i2;
            dg2Var = dg2Var2;
            do1Var = null;
        } else if (view2 instanceof do1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            do1Var = (do1) view2;
            dg2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            dg2Var = null;
            do1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (dg2Var != null) {
            float f7 = dg2Var.getPhotoImage().O0;
            float f8 = dg2Var.getPhotoImage().P0;
            float f9 = dg2Var.getPhotoImage().Q0;
            float f10 = dg2Var.getPhotoImage().R0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = dg2Var.getPhotoImage().a1[i9];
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
        R(vo9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        do1 do1Var2 = do1Var;
        ef2 ef2Var = new ef2(vo9Var, i8, translationY, i3, i4);
        if (dg2Var != null) {
            kg2 transitionParams = dg2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                dg2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = gh9Var instanceof df2;
            un9 un9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = dg2Var.getPhotoImage();
                view = view2;
                df2 df2Var = (df2) gh9Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || df2Var.h == f || df2Var.g == f) ? false : true;
                ef2Var.n = z3;
                if (z3) {
                    un9Var.setClipChildren(false);
                    un9Var.invalidate();
                    transitionParams.g0 = true;
                    if (dg2Var.getMessageObject().s4()) {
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
                    float f13 = df2Var.e;
                    if (f12 == f13 && transitionParams.o0 == df2Var.f && transitionParams.q0 == df2Var.h && transitionParams.p0 == df2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        ef2Var.n = false;
                    } else {
                        ef2Var.o = f13;
                        ef2Var.p = df2Var.f;
                        ef2Var.q = df2Var.g;
                        ef2Var.r = df2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            kh7 kh7Var = currentMessagesGroup.m;
                            boolean z5 = kh7Var.o;
                            if (z4 != z5) {
                                kh7Var.n = z5 ? 1.0f : f;
                            }
                        }
                        if (transitionParams.C0) {
                            if (transitionParams.B0 == photoImage.a1) {
                                transitionParams.B0 = new int[4];
                                for (int i14 = 0; i14 < 4; i14++) {
                                    transitionParams.B0[i14] = photoImage.a1[i14];
                                }
                            }
                            photoImage.r0(iArr2);
                        }
                        dg2Var.J3(ef2Var.o, ef2Var.p, ef2Var.q, ef2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((a4 = dg2Var.getMessageObject().a4())) {
                        ef2Var.v = dg2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ef2Var.u = dg2Var.getBackgroundDrawableTop() - rect.top;
                        if (dg2Var.g7 == transitionParams.F0) {
                            ef2Var.s = dg2Var.getBackgroundDrawableLeft() - rect.left;
                            ef2Var.t = dg2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (a4) {
                            ef2Var.s = dg2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            ef2Var.t = dg2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        ef2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ef2Var.s;
                        transitionParams.i0 = -ef2Var.t;
                        transitionParams.k0 = -ef2Var.u;
                        transitionParams.j0 = -ef2Var.v;
                        un9Var.setClipChildren(false);
                        un9Var.invalidate();
                    } else {
                        ef2Var.v = dg2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ef2Var.u = dg2Var.getBackgroundDrawableTop() - rect.top;
                        if (dg2Var.g7 == transitionParams.F0) {
                        }
                        ef2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ef2Var.s;
                        transitionParams.i0 = -ef2Var.t;
                        transitionParams.k0 = -ef2Var.u;
                        transitionParams.j0 = -ef2Var.v;
                        un9Var.setClipChildren(false);
                        un9Var.invalidate();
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
                    un9 un9Var2 = (un9) view.getParent();
                    kh7 kh7Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < un9Var2.getChildCount()) {
                        View childAt = un9Var2.getChildAt(i15);
                        if (childAt instanceof dg2) {
                            dg2 dg2Var3 = (dg2) childAt;
                            if (dg2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !dg2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = dg2Var3.getBackgroundDrawableLeft() + dg2Var3.getLeft();
                                lh7Var = currentMessagesGroup;
                                int backgroundDrawableRight = dg2Var3.getBackgroundDrawableRight() + dg2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = dg2Var3.getBackgroundDrawableTop() + dg2Var3.getPaddingTop() + dg2Var3.getTop();
                                int backgroundDrawableBottom = dg2Var3.getBackgroundDrawableBottom() + dg2Var3.getPaddingTop() + dg2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (dg2Var3.getTransitionParams().w0 || kh7Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = lh7Var;
                            }
                        }
                        lh7Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = lh7Var;
                    }
                    kh7Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        ef2Var.j = false;
                        kh7Var2.j = false;
                    } else {
                        int i20 = (-i16) + kh7Var2.b;
                        ef2Var.f = i20;
                        int i21 = (-i17) + kh7Var2.d;
                        ef2Var.g = i21;
                        int i22 = (-i18) + kh7Var2.a;
                        ef2Var.h = i22;
                        int i23 = (-i19) + kh7Var2.c;
                        ef2Var.i = i23;
                        ef2Var.j = true;
                        kh7Var2.j = true;
                        kh7Var2.f = i20;
                        kh7Var2.h = i21;
                        kh7Var2.e = i22;
                        kh7Var2.g = i23;
                        kh7Var2.n = kh7Var2.o ? 1.0f : f;
                        un9Var2.setClipChildren(false);
                        un9Var2.invalidate();
                    }
                    kh7Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(dg2Var.getMessageObject().i1());
            HashMap hashMap = this.H;
            lh7 lh7Var2 = (lh7) hashMap.get(valueOf);
            if (lh7Var2 != null) {
                kh7 kh7Var3 = lh7Var2.m;
                hashMap.remove(Integer.valueOf(dg2Var.getMessageObject().i1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = dg2Var.getBackgroundDrawableLeft() + dg2Var.getLeft();
                    int backgroundDrawableRight2 = dg2Var.getBackgroundDrawableRight() + dg2Var.getLeft();
                    int backgroundDrawableTop2 = dg2Var.getBackgroundDrawableTop() + dg2Var.getPaddingTop() + dg2Var.getTop();
                    int backgroundDrawableBottom2 = dg2Var.getBackgroundDrawableBottom() + dg2Var.getPaddingTop() + dg2Var.getTop();
                    ef2Var.w = true;
                    transitionParams.x0 = true;
                    ef2Var.s = backgroundDrawableLeft2 - kh7Var3.a;
                    ef2Var.t = backgroundDrawableRight2 - kh7Var3.c;
                    ef2Var.u = backgroundDrawableTop2 - kh7Var3.b;
                    ef2Var.v = backgroundDrawableBottom2 - kh7Var3.d;
                    ef2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - dg2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-ef2Var.t) - dg2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-ef2Var.u) - dg2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-ef2Var.v) - dg2Var.getTranslationY());
                    transitionParams.D0 = true;
                    un9Var.setClipChildren(false);
                    un9Var.invalidate();
                } else {
                    kh7Var3.i = true;
                }
            }
            ih7 ih7Var = dg2Var.O;
            if (transitionParams.z0 != (dg2Var.I6 || dg2Var.M || (ih7Var != null && (ih7Var.l & 8) == 0 && dg2Var.N.i))) {
                z = true;
                ef2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            ef2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.N1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !ef2Var.n && !ef2Var.w && !ef2Var.j && !ef2Var.k && !ef2Var.l && !a) {
                v(vo9Var);
                return false;
            }
        } else if (do1Var2 != null) {
            co1 transitionParams2 = do1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean z7 = transitionParams2.a && transitionParams2.d.d0.a();
            ef2Var.m = z7;
            if (z7) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !z7) {
                v(vo9Var);
                return false;
            }
        } else if (view2 instanceof ct0) {
            ((ct0) view2).setAnimating(true);
        } else if (view2 instanceof gvc) {
            ((gvc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(vo9Var);
            return false;
        }
        this.r.add(ef2Var);
        F();
        return true;
    }

    @Override // rh3, o4b
    public final void s(vo9 vo9Var, gh9 gh9Var) {
        if (e41.a) {
            rk4.b("animate remove");
        }
        super.s(vo9Var, gh9Var);
        View view = vo9Var.a;
        if (gh9Var != null) {
            int i = gh9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - gh9Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof dg2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            dg2 dg2Var = (dg2) view;
            if (left != 0) {
                dg2Var.setAnimationOffsetX(-left);
            }
            if (gh9Var instanceof df2) {
                df2 df2Var = (df2) gh9Var;
                dg2Var.J3(df2Var.e, df2Var.f, df2Var.g, df2Var.h);
            }
        }
    }
}
