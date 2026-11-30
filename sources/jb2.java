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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class jb2 extends lc3 {
    public static final v43 V = new v43(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final cv1 F;
    public final ra9 G;
    public boolean N;
    public ub9 O;
    public ga2 P;
    public boolean Q;
    public final trb R;
    public yo1 T;
    public hl1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public jb2(cv1 cv1Var, ra9 ra9Var, trb trbVar) {
        this.R = trbVar;
        this.F = cv1Var;
        this.G = ra9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override // lc3
    public final void B(jc3 jc3Var) {
        jb2 jb2Var;
        jc3 jc3Var2;
        ub9 ub9Var = jc3Var.a;
        View view = ub9Var == null ? null : ub9Var.a;
        ub9 ub9Var2 = jc3Var.b;
        View view2 = ub9Var2 != null ? ub9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(jc3Var.a);
            duration.translationX(jc3Var.e - jc3Var.c);
            duration.translationY(jc3Var.f - jc3Var.d);
            jb2Var = this;
            jc3Var2 = jc3Var;
            duration.alpha(0.0f).setListener(new gb2(jb2Var, jc3Var2, duration, view, (byte) 0)).start();
        } else {
            jb2Var = this;
            jc3Var2 = jc3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(jc3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new gb2(jb2Var, jc3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // lc3
    public final void C(ub9 ub9Var, kc3 kc3Var) {
        S(ub9Var, kc3Var, false);
    }

    @Override // lc3
    public final boolean J(jc3 jc3Var, ub9 ub9Var) {
        frb frbVar;
        if (g11.a) {
            ed4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(ub9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ub9Var.a;
        if (this.K.contains(view) && (frbVar = (frb) this.U.run()) != null) {
            frbVar.a(view);
        }
        if (jc3Var.b == ub9Var) {
            jc3Var.b = null;
        } else {
            if (jc3Var.a != ub9Var) {
                return false;
            }
            jc3Var.a = null;
        }
        W(view);
        d(ub9Var);
        return true;
    }

    @Override // lc3
    public final long L() {
        return 0L;
    }

    @Override // lc3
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
    public final void S(final ub9 ub9Var, kc3 kc3Var, boolean z) {
        ub9 ub9Var2;
        mc2 mc2Var;
        int i;
        fc2 fc2Var;
        boolean z2;
        float f;
        boolean z3;
        final ib2 ib2Var;
        final fc2 fc2Var2;
        mc2 mc2Var2;
        final byte b;
        final mc2 mc2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = kc3Var.c;
        int i3 = kc3Var.e;
        View view = ub9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(ub9Var);
        final ib2 ib2Var2 = (ib2) kc3Var;
        if (this.F != null) {
            if (view instanceof eq0) {
                eq0 eq0Var = (eq0) view;
                float translationY = eq0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new fb2(this, eq0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof efc) {
                efc efcVar = (efc) view;
                float translationY2 = efcVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new fb2(this, efcVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            ub9Var2 = ub9Var;
            if (z) {
                v43 v43Var = this.o;
                if (v43Var != null) {
                    animatorSet.setInterpolator(v43Var);
                }
            } else {
                animatorSet.setInterpolator(v43.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new gq1(this, ub9Var2, i4, view));
            animatorSet.start();
            this.J.put(ub9Var2, animatorSet);
        }
        if (view instanceof fc2) {
            final fc2 fc2Var3 = (fc2) view;
            final mc2 transitionParams = fc2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(fc2Var3, fc2Var3.yd, 0.0f));
            if (ib2Var2.n) {
                fc2Var3.x3(ib2Var2.o, ib2Var2.p, ib2Var2.q, ib2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = fc2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : fc2Var3.getCurrentMessagesGroup().m.n;
                final float f22 = fc2Var3.getCurrentMessagesGroup() == null ? fc2Var3.f2() : fc2Var3.getCurrentMessagesGroup().c;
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
                        iArr[i5] = fc2Var3.getPhotoImage().X0[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: ya2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ib2 ib2Var3 = ib2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = ib2Var3.o * f3;
                        mc2 mc2Var4 = transitionParams;
                        float f5 = (mc2Var4.n0 * floatValue) + f4;
                        float f6 = (mc2Var4.o0 * floatValue) + (ib2Var3.p * f3);
                        float f7 = (mc2Var4.p0 * floatValue) + (ib2Var3.q * f3);
                        float f8 = (mc2Var4.q0 * floatValue) + (ib2Var3.r * f3);
                        boolean z5 = z4;
                        fc2 fc2Var4 = fc2Var3;
                        if (z5) {
                            float f9 = (f22 * floatValue) + (f2 * f3);
                            mc2Var4.v0 = f9;
                            if (fc2Var4.getCurrentMessagesGroup() != null) {
                                fc2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (mc2Var4.C0) {
                            ImageReceiver photoImage = fc2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = mc2Var4.B0;
                            photoImage.r0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        fc2Var4.x3(f5, f6, f7, f8);
                        ub9Var.a.invalidate();
                    }
                };
                mc2Var = transitionParams;
                fc2Var = fc2Var3;
                ub9Var2 = ub9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                mc2Var = transitionParams;
                i = 2;
                fc2Var = fc2Var3;
                ub9Var2 = ub9Var;
                z2 = false;
            }
            if (ib2Var2.v == 0 && ib2Var2.t == 0 && ib2Var2.u == 0 && ib2Var2.s == 0) {
                f = 0.0f;
                mc2Var.l0 = 0.0f;
                mc2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                ra9 ra9Var = this.G;
                ra9Var.setClipChildren(z2);
                ra9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = ib2Var2.l;
                int i7 = ib2Var2.s;
                if (z5) {
                    mc2Var.l0 = -i7;
                    mc2Var.m0 = -ib2Var2.t;
                } else {
                    mc2Var.l0 = (-i7) - fc2Var.getAnimationOffsetX();
                    mc2Var.m0 = (-ib2Var2.t) - fc2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new nk(ib2Var2, mc2Var, fc2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            v67 currentMessagesGroup = fc2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                ib2Var2.j = z3;
            }
            if (ib2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                mc2 mc2Var4 = mc2Var;
                final u67 u67Var = currentMessagesGroup.m;
                final ra9 ra9Var2 = (ra9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                mc2Var2 = mc2Var4;
                final float f4 = f;
                ib2Var = ib2Var2;
                fc2Var2 = fc2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: za2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ib2 ib2Var3 = ib2Var;
                        u67 u67Var2 = u67.this;
                        u67Var2.f = ib2Var3.f * floatValue;
                        u67Var2.h = ib2Var3.g * floatValue;
                        u67Var2.e = ib2Var3.h * floatValue;
                        u67Var2.g = ib2Var3.i * floatValue;
                        if (z6) {
                            u67Var2.n = se4.A(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        ra9 ra9Var3 = ra9Var2;
                        if (ra9Var3 != null) {
                            ra9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new lb1((Object) u67Var, (byte) 21));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                ib2Var = ib2Var2;
                fc2Var2 = fc2Var;
                mc2Var2 = mc2Var;
                b = 0;
            }
            if (ib2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                mc2Var3 = mc2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ab2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        fc2 fc2Var4 = fc2Var2;
                        mc2 mc2Var5 = mc2Var3;
                        switch (b4) {
                            case 0:
                                mc2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                fc2Var4.invalidate();
                                break;
                            default:
                                mc2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                fc2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                mc2Var3 = mc2Var2;
            }
            if (ib2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                mc2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ab2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        fc2 fc2Var4 = fc2Var2;
                        mc2 mc2Var5 = mc2Var3;
                        switch (b4) {
                            case 0:
                                mc2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                fc2Var4.invalidate();
                                break;
                            default:
                                mc2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                fc2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            ub9Var2 = ub9Var;
            if (view instanceof fl1) {
                fl1 fl1Var = (fl1) view;
                el1 transitionParams2 = fl1Var.getTransitionParams();
                if (ib2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new lk(transitionParams2, fl1Var, (byte) 9));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new gq1(this, ub9Var2, i4, view));
        animatorSet.start();
        this.J.put(ub9Var2, animatorSet);
    }

    public final void T() {
        frb frbVar;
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
        if (this.K.isEmpty() || (frbVar = (frb) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = frbVar.c;
        if (frbVar.e) {
            return;
        }
        frbVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            erb erbVar = (erb) obj2;
            Runnable runnable = erbVar.d;
            if (runnable != null) {
                frb.b(runnable);
                erbVar.d = null;
            }
        }
        arrayList2.clear();
        drb drbVar = frbVar.a;
        if (drbVar != null) {
            drbVar.g();
        }
        Runnable runnable2 = frbVar.d;
        if (runnable2 != null) {
            frbVar.d = null;
            frb.b(runnable2);
        }
    }

    public final void U(v67 v67Var) {
        if (v67Var == null) {
            return;
        }
        ArrayList arrayList = v67Var.d;
        u67 u67Var = v67Var.m;
        if (arrayList.size() == 0) {
            u67Var.i = true;
            return;
        }
        if (u67Var.b == 0 && u67Var.d == 0 && u67Var.a == 0 && u67Var.c == 0) {
            ra9 ra9Var = this.G;
            int childCount = ra9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = ra9Var.getChildAt(i);
                if (childAt instanceof fc2) {
                    fc2 fc2Var = (fc2) childAt;
                    a77 messageObject = fc2Var.getMessageObject();
                    if (fc2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        u67Var.b = fc2Var.getBackgroundDrawableTop() + fc2Var.getPaddingTop() + fc2Var.getTop();
                        u67Var.d = fc2Var.getBackgroundDrawableBottom() + fc2Var.getPaddingTop() + fc2Var.getTop();
                        u67Var.a = fc2Var.getBackgroundDrawableLeft() + fc2Var.getLeft();
                        u67Var.c = fc2Var.getBackgroundDrawableRight() + fc2Var.getLeft();
                        u67Var.o = fc2Var.f2();
                        u67Var.k = fc2Var.L2();
                        u67Var.l = fc2Var.K2();
                        u67Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(v67Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof eq0;
        ra9 ra9Var = this.G;
        if (z) {
            int measuredHeight = (ra9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((eq0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof efc) {
            int measuredHeight2 = (ra9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((efc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof fc2) {
            fc2 fc2Var = (fc2) view;
            fc2Var.getTransitionParams().e();
            fc2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof fl1)) {
                view.setTranslationX(0.0f);
                return;
            }
            el1 transitionParams = ((fl1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void X(yo1 yo1Var, hl1 hl1Var) {
        this.T = yo1Var;
        this.U = hl1Var;
    }

    public final boolean Y(View view) {
        ub9 U;
        if (this.N || (U = this.G.U(view)) == null) {
            return false;
        }
        return this.q.contains(U) || this.y.contains(U);
    }

    public final boolean Z(View view) {
        ub9 U = this.G.U(view);
        if (U != null) {
            return this.p.contains(U) || this.A.contains(U);
        }
        return false;
    }

    @Override // vpa, cb9
    public final boolean a(ub9 ub9Var, a49 a49Var, a49 a49Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(ub9Var, a49Var, a49Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((ub9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((ub9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((ub9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override // lc3, cb9
    public final void f(ub9 ub9Var) {
        frb frbVar;
        Animator animator = (Animator) this.J.remove(ub9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ub9Var.a;
        if (this.K.contains(view) && (frbVar = (frb) this.U.run()) != null) {
            frbVar.a(view);
        }
        super.f(ub9Var);
        W(view);
    }

    @Override // lc3, cb9
    public void g() {
        if (g11.a) {
            ed4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((v67) obj).m.p = false;
        }
        arrayList.clear();
        T();
        ga2 ga2Var = this.P;
        if (ga2Var != null) {
            ga2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            kc3 kc3Var = (kc3) arrayList2.get(size2);
            W(kc3Var.a.a);
            v(kc3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            ub9 ub9Var = (ub9) arrayList3.get(size3);
            W(ub9Var.a);
            d(ub9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            ub9 ub9Var2 = (ub9) arrayList4.get(size4);
            W(ub9Var2.a);
            u(ub9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((jc3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    kc3 kc3Var2 = (kc3) arrayList7.get(size7);
                    W(kc3Var2.a.a);
                    v(kc3Var2.a);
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
                    ub9 ub9Var3 = (ub9) arrayList9.get(size9);
                    W(ub9Var3.a);
                    u(ub9Var3);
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
                    I((jc3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            E(this.A);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // cb9
    public final long i() {
        return 250L;
    }

    @Override // cb9
    public final long j() {
        return 250L;
    }

    @Override // cb9
    public final a49 l(rb9 rb9Var, ub9 ub9Var, int i, List list) {
        a49 l = super.l(rb9Var, ub9Var, i, list);
        View view = ub9Var.a;
        if (!(view instanceof fc2)) {
            return l;
        }
        hb2 hb2Var = new hb2((byte) 4);
        hb2Var.b = l.b;
        hb2Var.c = l.c;
        mc2 transitionParams = ((fc2) view).getTransitionParams();
        hb2Var.e = transitionParams.b;
        hb2Var.f = transitionParams.c;
        hb2Var.g = transitionParams.d;
        hb2Var.h = transitionParams.e;
        return hb2Var;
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
    @Override // lc3, cb9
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
        hl1 hl1Var;
        int i5;
        v67 currentMessagesGroup;
        boolean z8;
        boolean z9;
        ArrayList arrayList5;
        boolean z10;
        a77 messageObject;
        yo1 yo1Var;
        int i6;
        int i7;
        boolean z11;
        cv1 cv1Var;
        Runnable runnable;
        z87 z87Var;
        int i8;
        jb2 jb2Var = this;
        ArrayList arrayList6 = jb2Var.p;
        boolean isEmpty = arrayList6.isEmpty();
        ArrayList arrayList7 = jb2Var.r;
        boolean isEmpty2 = arrayList7.isEmpty();
        ArrayList arrayList8 = jb2Var.s;
        boolean isEmpty3 = arrayList8.isEmpty();
        ArrayList arrayList9 = jb2Var.q;
        boolean isEmpty4 = arrayList9.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z12 = jb2Var.N;
        ra9 ra9Var = jb2Var.G;
        byte b = 1;
        if (z12) {
            z = false;
            for (0; i8 < arrayList9.size(); i8 + 1) {
                if (jb2Var.Q) {
                    i8 = ((ub9) arrayList9.get(i8)).c() != (ra9Var.getAdapter() == null ? 0 : ra9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((ub9) arrayList9.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        jb2Var.V();
        ArrayList arrayList10 = jb2Var.y;
        float f = 1.0f;
        if (z) {
            boolean isEmpty5 = arrayList6.isEmpty();
            boolean isEmpty6 = arrayList7.isEmpty();
            boolean isEmpty7 = arrayList8.isEmpty();
            boolean isEmpty8 = arrayList9.isEmpty();
            if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                int i9 = 0;
                for (0; i6 < arrayList9.size(); i6 + 1) {
                    View view = ((ub9) arrayList9.get(i6)).a;
                    if (view instanceof fc2) {
                        fc2 fc2Var = (fc2) view;
                        i6 = (fc2Var.getCurrentPosition() != null && (fc2Var.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                    }
                    i9 += ((ub9) arrayList9.get(i6)).a.getHeight();
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList6.get(i10);
                    i10++;
                    jb2Var.D((ub9) obj);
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
                        kc3 kc3Var = (kc3) obj2;
                        jb2Var.S(kc3Var.a, kc3Var, false);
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
                        ub9 ub9Var = (ub9) arrayList12.get(i12);
                        View view2 = ub9Var.a;
                        ViewPropertyAnimator animate = view2.animate();
                        arrayList10.add(ub9Var);
                        view2.setTranslationY(i9);
                        View view3 = ub9Var.a;
                        view3.setScaleX(f);
                        view3.setScaleY(f);
                        fc2 fc2Var2 = view3 instanceof fc2 ? (fc2) view3 : null;
                        if (fc2Var2 == null || !fc2Var2.getTransitionParams().y0) {
                            view3.setAlpha(f);
                        }
                        cv1 cv1Var2 = jb2Var.F;
                        if (cv1Var2 != null) {
                            ArrayList arrayList13 = cv1Var2.K4;
                            if (fc2Var2 != null && arrayList13.contains(fc2Var2.getMessageObject())) {
                                arrayList13.remove(fc2Var2.getMessageObject());
                                pr1 pr1Var = cv1Var2.a0;
                                if (pr1Var.g0 == null || !((z87Var = pr1Var.M0) == null || z87Var.u0)) {
                                    i7 = size4;
                                } else {
                                    i7 = size4;
                                    if (System.currentTimeMillis() - pr1Var.N0 > 300) {
                                        z11 = true;
                                        pr1Var.N0 = -1L;
                                        if (z11) {
                                            if (a77.Q4(fc2Var2.getMessageObject().k)) {
                                                if (Math.abs(view2.getTranslationY()) < view2.getMeasuredHeight() * 3.0f) {
                                                    new csc(fc2Var2, cv1Var2.a0, jb2Var.G, cv1Var2.la, jb2Var.R).f.start();
                                                }
                                            } else if (qia.o() != 0 && Math.abs(view2.getTranslationY()) < ra9Var.getMeasuredHeight()) {
                                                cv1Var = cv1Var2;
                                                ValueAnimator valueAnimator = new hpb(fc2Var2, cv1Var2, jb2Var.G, cv1Var2.la, jb2Var.R).d;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                                pr1 pr1Var2 = cv1Var.a0;
                                                runnable = pr1Var2.g0;
                                                if (runnable != null) {
                                                    hl.r(runnable);
                                                    pr1Var2.h0 = true;
                                                    pr1Var2.g0.run();
                                                    pr1Var2.g0 = null;
                                                }
                                            }
                                            cv1Var = cv1Var2;
                                            pr1 pr1Var22 = cv1Var.a0;
                                            runnable = pr1Var22.g0;
                                            if (runnable != null) {
                                            }
                                        }
                                        animate.translationY(0.0f).setDuration(250L).setInterpolator(jb2Var.o).setListener(new eb2((Object) jb2Var, (Object) ub9Var, view2, (Object) animate, (byte) 0)).start();
                                        i9 = i9;
                                        i12 = i13;
                                        f = 1.0f;
                                    }
                                }
                                z11 = false;
                                pr1Var.N0 = -1L;
                                if (z11) {
                                }
                                animate.translationY(0.0f).setDuration(250L).setInterpolator(jb2Var.o).setListener(new eb2((Object) jb2Var, (Object) ub9Var, view2, (Object) animate, (byte) 0)).start();
                                i9 = i9;
                                i12 = i13;
                                f = 1.0f;
                            }
                        }
                        i7 = size4;
                        animate.translationY(0.0f).setDuration(250L).setInterpolator(jb2Var.o).setListener(new eb2((Object) jb2Var, (Object) ub9Var, view2, (Object) animate, (byte) 0)).start();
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
                boolean z13 = (jb2Var.U == null || (yo1Var = jb2Var.T) == null || !((Boolean) yo1Var.run()).booleanValue()) ? false : true;
                ArrayList arrayList14 = jb2Var.K;
                ArrayList arrayList15 = jb2Var.A;
                ArrayList arrayList16 = jb2Var.S;
                if (z13) {
                    LongSparseArray longSparseArray = null;
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        ub9 ub9Var2 = (ub9) arrayList6.get(i14);
                        if (arrayList16.contains(ub9Var2)) {
                            z8 = isEmpty10;
                            View view4 = ub9Var2.a;
                            z9 = isEmpty11;
                            if ((view4 instanceof fc2) && ((fc2) view4).getCurrentMessagesGroup() != null && (messageObject = ((fc2) ub9Var2.a).getMessageObject()) != null && messageObject.c1() != 0) {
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
                                arrayList16.remove(ub9Var2);
                                arrayList6.remove(i14);
                                i14--;
                                arrayList17.add(ub9Var2);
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
                                View view5 = ((ub9) arrayList19.get(0)).a;
                                if (!(view5 instanceof fc2) || (currentMessagesGroup = ((fc2) view5).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                    if (g11.a) {
                                        ed4.b("animate remove group impl with thanos");
                                    }
                                    arrayList15.addAll(arrayList19);
                                    frb frbVar = (frb) jb2Var.U.run();
                                    for (int i16 = 0; i16 < arrayList19.size(); i16++) {
                                    }
                                    ArrayList arrayList20 = new ArrayList();
                                    i5 = i15;
                                    for (int i17 = 0; i17 < arrayList19.size(); i17++) {
                                        arrayList20.add(((ub9) arrayList19.get(i17)).a);
                                    }
                                    qn1 qn1Var = new qn1(jb2Var, arrayList20, arrayList19, (byte) 20);
                                    drb drbVar = frbVar.a;
                                    if (drbVar != null) {
                                        drbVar.d(arrayList20, qn1Var);
                                        Choreographer.getInstance().postFrameCallback(frbVar.b);
                                    } else {
                                        frbVar.c.add(new erb(arrayList20, qn1Var));
                                    }
                                    arrayList14.add((View) arrayList20.get(0));
                                    ra9Var.F0();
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
                            hashMap = jb2Var.J;
                            if (i < size) {
                                break;
                            }
                            Object obj3 = arrayList6.get(i);
                            int i18 = i + 1;
                            ub9 ub9Var3 = (ub9) obj3;
                            boolean z15 = arrayList16.remove(ub9Var3) && z4;
                            if (g11.a) {
                                arrayList2 = arrayList6;
                                i3 = size;
                                ed4.b("animate remove impl ".concat(z15 ? " with thanos" : ""));
                            } else {
                                arrayList2 = arrayList6;
                                i3 = size;
                            }
                            View view6 = ub9Var3.a;
                            arrayList15.add(ub9Var3);
                            if (!z15 || (hl1Var = jb2Var.U) == null) {
                                i4 = i18;
                                z7 = z4;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 0.0f);
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                ofFloat.setDuration(jb2Var.d);
                                ofFloat.addListener(new db2(jb2Var, view6, ub9Var3));
                                hashMap.put(ub9Var3, ofFloat);
                                ofFloat.start();
                            } else {
                                frb frbVar2 = (frb) hl1Var.run();
                                i4 = i18;
                                qn1 qn1Var2 = new qn1(jb2Var, view6, ub9Var3, (byte) 21);
                                drb drbVar2 = frbVar2.a;
                                if (drbVar2 != null) {
                                    drbVar2.b(1.0f, view6, qn1Var2);
                                    Choreographer.getInstance().postFrameCallback(frbVar2.b);
                                } else {
                                    frbVar2.c.add(new erb(view6, qn1Var2));
                                }
                                arrayList14.add(view6);
                                z7 = z4;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                            }
                            ra9Var.F0();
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
                            jb2Var.u.add(arrayList21);
                            arrayList7.clear();
                            p6 p6Var = new p6(jb2Var, arrayList21, z14, b);
                            if (!jb2Var.C || isEmpty9) {
                                p6Var.run();
                            } else {
                                View view7 = ((kc3) arrayList21.get(0)).a.a;
                                WeakHashMap weakHashMap = hlc.a;
                                view7.postOnAnimationDelayed(p6Var, 0L);
                            }
                        }
                        if (!z3) {
                            ArrayList arrayList22 = new ArrayList();
                            arrayList22.addAll(arrayList8);
                            jb2Var.v.add(arrayList22);
                            arrayList8.clear();
                            avd avdVar = new avd((Object) jb2Var, (Object) arrayList22, false, (byte) 4);
                            if (!jb2Var.C || isEmpty9) {
                                avdVar.run();
                            } else {
                                View view8 = ((jc3) arrayList22.get(0)).a.a;
                                WeakHashMap weakHashMap2 = hlc.a;
                                view8.postOnAnimationDelayed(avdVar, 0L);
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
                                ub9 ub9Var4 = (ub9) arrayList23.get(i19);
                                if (g11.a) {
                                    ed4.b("animate add impl");
                                }
                                View view9 = ub9Var4.a;
                                ArrayList arrayList24 = arrayList;
                                arrayList24.add(ub9Var4);
                                if (ub9Var4 == jb2Var.O) {
                                    view9.setAlpha(1.0f);
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                if (view9 instanceof fc2) {
                                    fc2 fc2Var3 = (fc2) view9;
                                    if (fc2Var3.getAnimationOffsetX() != 0.0f) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(fc2Var3, fc2Var3.yd, fc2Var3.getAnimationOffsetX(), 0.0f));
                                    }
                                    fc2Var3.setPivotX(((fc2Var3.getBackgroundDrawableRight() - fc2Var3.getBackgroundDrawableLeft()) / 2.0f) + fc2Var3.getBackgroundDrawableLeft());
                                    view9.animate().translationY(0.0f).setDuration(jb2Var.c).start();
                                } else {
                                    view9.animate().translationX(0.0f).translationY(0.0f).setDuration(jb2Var.c).start();
                                }
                                long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view9.getBottom() / ra9Var.getMeasuredHeight()))) * 100.0f);
                                if (!(view9 instanceof fc2)) {
                                    i2 = size5;
                                } else if (ub9Var4 == jb2Var.O) {
                                    ga2 ga2Var = jb2Var.P;
                                    if (ga2Var != null) {
                                        ga2Var.h.setAlpha(0.0f);
                                    }
                                    ra9Var.setClipChildren(false);
                                    final fc2 fc2Var4 = (fc2) view9;
                                    View view10 = (View) jb2Var.P.getParent();
                                    float x = view10.getX() + jb2Var.P.getX() + jb2Var.P.h.getX();
                                    float y = view10.getY() + jb2Var.P.getY() + jb2Var.P.h.getY();
                                    float x2 = fc2Var4.getX() + ra9Var.getX() + fc2Var4.getPhotoImage().L0;
                                    float y2 = fc2Var4.getY() + ra9Var.getY() + fc2Var4.getPhotoImage().M0;
                                    final float width = jb2Var.P.h.getWidth();
                                    final float height = jb2Var.P.h.getHeight();
                                    final float f2 = fc2Var4.getPhotoImage().N0;
                                    final float f3 = fc2Var4.getPhotoImage().O0;
                                    final float f4 = x - x2;
                                    final float f5 = y - y2;
                                    final float f6 = fc2Var4.getPhotoImage().L0;
                                    final float f7 = fc2Var4.getPhotoImage().M0;
                                    fc2Var4.getTransitionParams().g0 = true;
                                    fc2Var4.getTransitionParams().K1 = true;
                                    fc2Var4.getPhotoImage().i0(f6 + f4, f6 + f5, width, height);
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bb2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            fc2 fc2Var5 = fc2.this;
                                            fc2Var5.getTransitionParams().L1 = floatValue;
                                            if (fc2Var5.getTransitionParams().L1 > 1.0f) {
                                                fc2Var5.getTransitionParams().L1 = 1.0f;
                                            }
                                            float f8 = 1.0f - floatValue;
                                            fc2Var5.getPhotoImage().i0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                            fc2Var5.invalidate();
                                        }
                                    });
                                    i2 = size5;
                                    jb2Var = this;
                                    ofFloat2.addListener(new cb2(jb2Var, fc2Var4, f6, f7, f2, f3));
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
                                    if (ub9Var4 != jb2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new db2(jb2Var, ub9Var4, view9));
                                    hashMap.put(ub9Var4, animatorSet);
                                    animatorSet.start();
                                    i19 = i20;
                                    arrayList = arrayList24;
                                } else {
                                    i2 = size5;
                                    v67 currentMessagesGroup2 = ((fc2) view9).getCurrentMessagesGroup();
                                    if (currentMessagesGroup2 != null) {
                                        Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                        HashMap hashMap2 = jb2Var.M;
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
                                if (ub9Var4 != jb2Var.O) {
                                }
                                animatorSet.addListener(new db2(jb2Var, ub9Var4, view9));
                                hashMap.put(ub9Var4, animatorSet);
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
                    hashMap = jb2Var.J;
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
        ofFloat3.addUpdateListener(new dz1(jb2Var, (byte) 5));
        ofFloat3.setDuration(jb2Var.d + 250);
        ofFloat3.start();
    }

    @Override // lc3, vpa
    public final void p(ub9 ub9Var) {
        R(ub9Var);
        View view = ub9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof fc2) {
            ((fc2) view).getTransitionParams().i = true;
        }
        this.q.add(ub9Var);
    }

    @Override // lc3, vpa
    public final boolean q(ub9 ub9Var, ub9 ub9Var2, a49 a49Var, int i, int i2, int i3, int i4) {
        if (ub9Var == ub9Var2) {
            return r(ub9Var, a49Var, i, i2, i3, i4);
        }
        View view = ub9Var.a;
        float animationOffsetX = view instanceof fc2 ? ((fc2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(ub9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof fc2) {
            ((fc2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = ub9Var2.a;
        R(ub9Var2);
        if (view2 instanceof fc2) {
            ((fc2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new jc3(ub9Var, ub9Var2, i, i2, i3, i4));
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
    @Override // lc3, vpa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(ub9 ub9Var, a49 a49Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        fc2 fc2Var;
        fl1 fl1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        v67 v67Var;
        int i7;
        boolean O3;
        View view2 = ub9Var.a;
        if (view2 instanceof fc2) {
            fc2 fc2Var2 = (fc2) view2;
            translationX = i + ((int) fc2Var2.getAnimationOffsetX());
            i5 = fc2Var2.getTransitionParams().t2 != fc2Var2.getTopMediaOffset() ? (fc2Var2.getTransitionParams().t2 - fc2Var2.getTopMediaOffset()) + i2 : i2;
            fc2Var = fc2Var2;
            fl1Var = null;
        } else if (view2 instanceof fl1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            fl1Var = (fl1) view2;
            fc2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            fc2Var = null;
            fl1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (fc2Var != null) {
            float f7 = fc2Var.getPhotoImage().L0;
            float f8 = fc2Var.getPhotoImage().M0;
            float f9 = fc2Var.getPhotoImage().N0;
            float f10 = fc2Var.getPhotoImage().O0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = fc2Var.getPhotoImage().X0[i9];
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
        R(ub9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        fl1 fl1Var2 = fl1Var;
        ib2 ib2Var = new ib2(ub9Var, i8, translationY, i3, i4);
        if (fc2Var != null) {
            mc2 transitionParams = fc2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            v67 currentMessagesGroup = fc2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                fc2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = a49Var instanceof hb2;
            ra9 ra9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = fc2Var.getPhotoImage();
                view = view2;
                hb2 hb2Var = (hb2) a49Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || hb2Var.h == f || hb2Var.g == f) ? false : true;
                ib2Var.n = z3;
                if (z3) {
                    ra9Var.setClipChildren(false);
                    ra9Var.invalidate();
                    transitionParams.g0 = true;
                    if (fc2Var.getMessageObject().g4()) {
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
                    float f13 = hb2Var.e;
                    if (f12 == f13 && transitionParams.o0 == hb2Var.f && transitionParams.q0 == hb2Var.h && transitionParams.p0 == hb2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        ib2Var.n = false;
                    } else {
                        ib2Var.o = f13;
                        ib2Var.p = hb2Var.f;
                        ib2Var.q = hb2Var.g;
                        ib2Var.r = hb2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            u67 u67Var = currentMessagesGroup.m;
                            boolean z5 = u67Var.o;
                            if (z4 != z5) {
                                u67Var.n = z5 ? 1.0f : f;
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
                        fc2Var.x3(ib2Var.o, ib2Var.p, ib2Var.q, ib2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((O3 = fc2Var.getMessageObject().O3())) {
                        ib2Var.v = fc2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ib2Var.u = fc2Var.getBackgroundDrawableTop() - rect.top;
                        if (fc2Var.Y6 == transitionParams.F0) {
                            ib2Var.s = fc2Var.getBackgroundDrawableLeft() - rect.left;
                            ib2Var.t = fc2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (O3) {
                            ib2Var.s = fc2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            ib2Var.t = fc2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        ib2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ib2Var.s;
                        transitionParams.i0 = -ib2Var.t;
                        transitionParams.k0 = -ib2Var.u;
                        transitionParams.j0 = -ib2Var.v;
                        ra9Var.setClipChildren(false);
                        ra9Var.invalidate();
                    } else {
                        ib2Var.v = fc2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ib2Var.u = fc2Var.getBackgroundDrawableTop() - rect.top;
                        if (fc2Var.Y6 == transitionParams.F0) {
                        }
                        ib2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ib2Var.s;
                        transitionParams.i0 = -ib2Var.t;
                        transitionParams.k0 = -ib2Var.u;
                        transitionParams.j0 = -ib2Var.v;
                        ra9Var.setClipChildren(false);
                        ra9Var.invalidate();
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
                    ra9 ra9Var2 = (ra9) view.getParent();
                    u67 u67Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < ra9Var2.getChildCount()) {
                        View childAt = ra9Var2.getChildAt(i15);
                        if (childAt instanceof fc2) {
                            fc2 fc2Var3 = (fc2) childAt;
                            if (fc2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !fc2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = fc2Var3.getBackgroundDrawableLeft() + fc2Var3.getLeft();
                                v67Var = currentMessagesGroup;
                                int backgroundDrawableRight = fc2Var3.getBackgroundDrawableRight() + fc2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = fc2Var3.getBackgroundDrawableTop() + fc2Var3.getPaddingTop() + fc2Var3.getTop();
                                int backgroundDrawableBottom = fc2Var3.getBackgroundDrawableBottom() + fc2Var3.getPaddingTop() + fc2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (fc2Var3.getTransitionParams().w0 || u67Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = v67Var;
                            }
                        }
                        v67Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = v67Var;
                    }
                    u67Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        ib2Var.j = false;
                        u67Var2.j = false;
                    } else {
                        int i20 = (-i16) + u67Var2.b;
                        ib2Var.f = i20;
                        int i21 = (-i17) + u67Var2.d;
                        ib2Var.g = i21;
                        int i22 = (-i18) + u67Var2.a;
                        ib2Var.h = i22;
                        int i23 = (-i19) + u67Var2.c;
                        ib2Var.i = i23;
                        ib2Var.j = true;
                        u67Var2.j = true;
                        u67Var2.f = i20;
                        u67Var2.h = i21;
                        u67Var2.e = i22;
                        u67Var2.g = i23;
                        u67Var2.n = u67Var2.o ? 1.0f : f;
                        ra9Var2.setClipChildren(false);
                        ra9Var2.invalidate();
                    }
                    u67Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(fc2Var.getMessageObject().e1());
            HashMap hashMap = this.H;
            v67 v67Var2 = (v67) hashMap.get(valueOf);
            if (v67Var2 != null) {
                u67 u67Var3 = v67Var2.m;
                hashMap.remove(Integer.valueOf(fc2Var.getMessageObject().e1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = fc2Var.getBackgroundDrawableLeft() + fc2Var.getLeft();
                    int backgroundDrawableRight2 = fc2Var.getBackgroundDrawableRight() + fc2Var.getLeft();
                    int backgroundDrawableTop2 = fc2Var.getBackgroundDrawableTop() + fc2Var.getPaddingTop() + fc2Var.getTop();
                    int backgroundDrawableBottom2 = fc2Var.getBackgroundDrawableBottom() + fc2Var.getPaddingTop() + fc2Var.getTop();
                    ib2Var.w = true;
                    transitionParams.x0 = true;
                    ib2Var.s = backgroundDrawableLeft2 - u67Var3.a;
                    ib2Var.t = backgroundDrawableRight2 - u67Var3.c;
                    ib2Var.u = backgroundDrawableTop2 - u67Var3.b;
                    ib2Var.v = backgroundDrawableBottom2 - u67Var3.d;
                    ib2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - fc2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-ib2Var.t) - fc2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-ib2Var.u) - fc2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-ib2Var.v) - fc2Var.getTranslationY());
                    transitionParams.D0 = true;
                    ra9Var.setClipChildren(false);
                    ra9Var.invalidate();
                } else {
                    u67Var3.i = true;
                }
            }
            s67 s67Var = fc2Var.M;
            if (transitionParams.z0 != (fc2Var.C6 || fc2Var.K || (s67Var != null && (s67Var.l & 8) == 0 && fc2Var.L.i))) {
                z = true;
                ib2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            ib2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.L1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !ib2Var.n && !ib2Var.w && !ib2Var.j && !ib2Var.k && !ib2Var.l && !a) {
                v(ub9Var);
                return false;
            }
        } else if (fl1Var2 != null) {
            el1 transitionParams2 = fl1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean a2 = !transitionParams2.a ? false : transitionParams2.d.F0.a();
            ib2Var.m = a2;
            if (a2) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !a2) {
                v(ub9Var);
                return false;
            }
        } else if (view2 instanceof eq0) {
            ((eq0) view2).setAnimating(true);
        } else if (view2 instanceof efc) {
            ((efc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(ub9Var);
            return false;
        }
        this.r.add(ib2Var);
        F();
        return true;
    }

    @Override // lc3, vpa
    public final void s(ub9 ub9Var, a49 a49Var) {
        if (g11.a) {
            ed4.b("animate remove");
        }
        super.s(ub9Var, a49Var);
        View view = ub9Var.a;
        if (a49Var != null) {
            int i = a49Var.c;
            int top = view.getTop();
            int left = view.getLeft() - a49Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof fc2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            fc2 fc2Var = (fc2) view;
            if (left != 0) {
                fc2Var.setAnimationOffsetX(-left);
            }
            if (a49Var instanceof hb2) {
                hb2 hb2Var = (hb2) a49Var;
                fc2Var.x3(hb2Var.e, hb2Var.f, hb2Var.g, hb2Var.h);
            }
        }
    }
}
