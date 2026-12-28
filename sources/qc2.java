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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class qc2 extends qe3 {
    public static final h63 V = new h63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final yv1 F;
    public final kf9 G;
    public boolean N;
    public kg9 O;
    public sb2 P;
    public boolean Q;
    public final wie R;
    public ko1 T;
    public vm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public qc2(yv1 yv1Var, kf9 kf9Var, wie wieVar) {
        this.R = wieVar;
        this.F = yv1Var;
        this.G = kf9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(kg9 kg9Var) {
        View view = kg9Var.a;
        if (!(view instanceof od2)) {
            return false;
        }
        od2 od2Var = (od2) view;
        return (od2Var.getAdditionalPaddingHeight() <= 0 || od2Var.getMessageObject() == null || od2Var.getMessageObject().b4()) ? false : true;
    }

    @Override // qe3
    public final void B(oe3 oe3Var) {
        qc2 qc2Var;
        oe3 oe3Var2;
        kg9 kg9Var = oe3Var.a;
        View view = kg9Var == null ? null : kg9Var.a;
        kg9 kg9Var2 = oe3Var.b;
        View view2 = kg9Var2 != null ? kg9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(oe3Var.a);
            duration.translationX(oe3Var.e - oe3Var.c);
            duration.translationY(oe3Var.f - oe3Var.d);
            qc2Var = this;
            oe3Var2 = oe3Var;
            duration.alpha(0.0f).setListener(new nc2(qc2Var, oe3Var2, duration, view, (byte) 0)).start();
        } else {
            qc2Var = this;
            oe3Var2 = oe3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(oe3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new nc2(qc2Var, oe3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // qe3
    public final void C(kg9 kg9Var, pe3 pe3Var) {
        S(kg9Var, pe3Var, false);
    }

    @Override // qe3
    public final boolean J(oe3 oe3Var, kg9 kg9Var) {
        jie jieVar;
        if (y21.a) {
            tg4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(kg9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = kg9Var.a;
        if (this.K.contains(view) && (jieVar = (jie) this.U.run()) != null) {
            jieVar.a(view);
        }
        if (oe3Var.b == kg9Var) {
            oe3Var.b = null;
        } else {
            if (oe3Var.a != kg9Var) {
                return false;
            }
            oe3Var.a = null;
        }
        X(view);
        d(kg9Var);
        return true;
    }

    @Override // qe3
    public final long L() {
        return 0L;
    }

    @Override // qe3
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
    public final void S(final kg9 kg9Var, pe3 pe3Var, boolean z) {
        kg9 kg9Var2;
        vd2 vd2Var;
        int i;
        od2 od2Var;
        boolean z2;
        float f;
        boolean z3;
        final pc2 pc2Var;
        final od2 od2Var2;
        vd2 vd2Var2;
        final byte b;
        final vd2 vd2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = pe3Var.c;
        int i3 = pe3Var.e;
        View view = kg9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(kg9Var);
        final pc2 pc2Var2 = (pc2) pe3Var;
        if (this.F != null) {
            if (view instanceof as0) {
                as0 as0Var = (as0) view;
                float translationY = as0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new mc2(this, as0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof j6f) {
                j6f j6fVar = (j6f) view;
                float translationY2 = j6fVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new mc2(this, j6fVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            kg9Var2 = kg9Var;
            if (z) {
                h63 h63Var = this.o;
                if (h63Var != null) {
                    animatorSet.setInterpolator(h63Var);
                }
            } else {
                animatorSet.setInterpolator(h63.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new mr1(this, kg9Var2, i4, view));
            animatorSet.start();
            this.J.put(kg9Var2, animatorSet);
        }
        if (view instanceof od2) {
            final od2 od2Var3 = (od2) view;
            final vd2 transitionParams = od2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(od2Var3, od2Var3.me, 0.0f));
            if (pc2Var2.n) {
                od2Var3.K3(pc2Var2.o, pc2Var2.p, pc2Var2.q, pc2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = od2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : od2Var3.getCurrentMessagesGroup().m.n;
                final float m2 = od2Var3.getCurrentMessagesGroup() == null ? od2Var3.m2() : od2Var3.getCurrentMessagesGroup().c;
                if (f2 != m2) {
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
                        iArr[i5] = od2Var3.getPhotoImage().a1[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: gc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        pc2 pc2Var3 = pc2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = pc2Var3.o * f3;
                        vd2 vd2Var4 = transitionParams;
                        float f5 = (vd2Var4.n0 * floatValue) + f4;
                        float f6 = (vd2Var4.o0 * floatValue) + (pc2Var3.p * f3);
                        float f7 = (vd2Var4.p0 * floatValue) + (pc2Var3.q * f3);
                        float f8 = (vd2Var4.q0 * floatValue) + (pc2Var3.r * f3);
                        boolean z5 = z4;
                        od2 od2Var4 = od2Var3;
                        if (z5) {
                            float f9 = (m2 * floatValue) + (f2 * f3);
                            vd2Var4.v0 = f9;
                            if (od2Var4.getCurrentMessagesGroup() != null) {
                                od2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (vd2Var4.C0) {
                            ImageReceiver photoImage = od2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = vd2Var4.B0;
                            photoImage.p0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        od2Var4.K3(f5, f6, f7, f8);
                        kg9Var.a.invalidate();
                    }
                };
                vd2Var = transitionParams;
                od2Var = od2Var3;
                kg9Var2 = kg9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                vd2Var = transitionParams;
                i = 2;
                od2Var = od2Var3;
                kg9Var2 = kg9Var;
                z2 = false;
            }
            if (pc2Var2.v == 0 && pc2Var2.t == 0 && pc2Var2.u == 0 && pc2Var2.s == 0) {
                f = 0.0f;
                vd2Var.l0 = 0.0f;
                vd2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                kf9 kf9Var = this.G;
                kf9Var.setClipChildren(z2);
                kf9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = pc2Var2.l;
                int i7 = pc2Var2.s;
                if (z5) {
                    vd2Var.l0 = -i7;
                    vd2Var.m0 = -pc2Var2.t;
                } else {
                    vd2Var.l0 = (-i7) - od2Var.getAnimationOffsetX();
                    vd2Var.m0 = (-pc2Var2.t) - od2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new tl(pc2Var2, vd2Var, od2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                pc2Var2.j = z3;
            }
            if (pc2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                vd2 vd2Var4 = vd2Var;
                final qa7 qa7Var = currentMessagesGroup.m;
                final kf9 kf9Var2 = (kf9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                vd2Var2 = vd2Var4;
                final float f4 = f;
                pc2Var = pc2Var2;
                od2Var2 = od2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        pc2 pc2Var3 = pc2Var;
                        qa7 qa7Var2 = qa7.this;
                        qa7Var2.f = pc2Var3.f * floatValue;
                        qa7Var2.h = pc2Var3.g * floatValue;
                        qa7Var2.e = pc2Var3.h * floatValue;
                        qa7Var2.g = pc2Var3.i * floatValue;
                        if (z6) {
                            qa7Var2.n = rh4.z(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        kf9 kf9Var3 = kf9Var2;
                        if (kf9Var3 != null) {
                            kf9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new sz0(qa7Var, (byte) 25));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                pc2Var = pc2Var2;
                od2Var2 = od2Var;
                vd2Var2 = vd2Var;
                b = 0;
            }
            if (pc2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                vd2Var3 = vd2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ic2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        od2 od2Var4 = od2Var2;
                        vd2 vd2Var5 = vd2Var3;
                        switch (b4) {
                            case 0:
                                vd2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                od2Var4.invalidate();
                                break;
                            default:
                                vd2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                od2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                vd2Var3 = vd2Var2;
            }
            if (pc2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                vd2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ic2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        od2 od2Var4 = od2Var2;
                        vd2 vd2Var5 = vd2Var3;
                        switch (b4) {
                            case 0:
                                vd2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                od2Var4.invalidate();
                                break;
                            default:
                                vd2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                od2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            kg9Var2 = kg9Var;
            if (view instanceof om1) {
                om1 om1Var = (om1) view;
                nm1 transitionParams2 = om1Var.getTransitionParams();
                if (pc2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new rl(transitionParams2, om1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new mr1(this, kg9Var2, i4, view));
        animatorSet.start();
        this.J.put(kg9Var2, animatorSet);
    }

    public final void T() {
        jie jieVar;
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
        if (this.K.isEmpty() || (jieVar = (jie) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = jieVar.c;
        if (jieVar.e) {
            return;
        }
        jieVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            iie iieVar = (iie) obj2;
            Runnable runnable = iieVar.d;
            if (runnable != null) {
                jie.b(runnable);
                iieVar.d = null;
            }
        }
        arrayList2.clear();
        hie hieVar = jieVar.a;
        if (hieVar != null) {
            hieVar.g();
        }
        Runnable runnable2 = jieVar.d;
        if (runnable2 != null) {
            jieVar.d = null;
            jie.b(runnable2);
        }
    }

    public final void U(ra7 ra7Var) {
        if (ra7Var == null) {
            return;
        }
        ArrayList arrayList = ra7Var.d;
        qa7 qa7Var = ra7Var.m;
        if (arrayList.size() == 0) {
            qa7Var.i = true;
            return;
        }
        if (qa7Var.b == 0 && qa7Var.d == 0 && qa7Var.a == 0 && qa7Var.c == 0) {
            kf9 kf9Var = this.G;
            int childCount = kf9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = kf9Var.getChildAt(i);
                if (childAt instanceof od2) {
                    od2 od2Var = (od2) childAt;
                    xa7 messageObject = od2Var.getMessageObject();
                    if (od2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        qa7Var.b = od2Var.getBackgroundDrawableTop() + od2Var.getPaddingTop() + od2Var.getTop();
                        qa7Var.d = od2Var.getBackgroundDrawableBottom() + od2Var.getPaddingTop() + od2Var.getTop();
                        qa7Var.a = od2Var.getBackgroundDrawableLeft() + od2Var.getLeft();
                        qa7Var.c = od2Var.getBackgroundDrawableRight() + od2Var.getLeft();
                        qa7Var.o = od2Var.m2();
                        qa7Var.k = od2Var.W2();
                        qa7Var.l = od2Var.V2();
                        qa7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(ra7Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof as0;
        kf9 kf9Var = this.G;
        if (z) {
            int measuredHeight = (kf9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((as0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof j6f) {
            int measuredHeight2 = (kf9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((j6f) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof od2) {
            od2 od2Var = (od2) view;
            od2Var.getTransitionParams().e();
            od2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof om1)) {
                view.setTranslationX(0.0f);
                return;
            }
            nm1 transitionParams = ((om1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void Y(ko1 ko1Var, vm1 vm1Var) {
        this.T = ko1Var;
        this.U = vm1Var;
    }

    public final boolean Z(View view) {
        kg9 W;
        if (this.N || (W = this.G.W(view)) == null) {
            return false;
        }
        return this.q.contains(W) || this.y.contains(W);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005c A[LOOP:3: B:30:0x0056->B:32:0x005c, LOOP_END] */
    @Override // fua, tf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(kg9 kg9Var, b99 b99Var, b99 b99Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(kg9Var, b99Var, b99Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((kg9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (!V((kg9) arrayList.get(i3))) {
                    }
                }
                i = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    i += ((kg9) arrayList.get(i4)).a.getHeight();
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((kg9) arrayList.get(i5)).a.setTranslationY(i);
                }
            }
            i = 0;
            while (i5 < arrayList.size()) {
            }
        }
        return a;
    }

    public final boolean a0(View view) {
        kg9 W = this.G.W(view);
        if (W != null) {
            return this.p.contains(W) || this.A.contains(W);
        }
        return false;
    }

    @Override // qe3, tf9
    public final boolean c(kg9 kg9Var, List list) {
        return (kg9Var.a instanceof as0) || super.c(kg9Var, list);
    }

    @Override // qe3, tf9
    public final void f(kg9 kg9Var) {
        jie jieVar;
        Animator animator = (Animator) this.J.remove(kg9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = kg9Var.a;
        if (this.K.contains(view) && (jieVar = (jie) this.U.run()) != null) {
            jieVar.a(view);
        }
        if (this.A.remove(kg9Var)) {
            view.setVisibility(0);
            d(kg9Var);
        }
        super.f(kg9Var);
        X(view);
    }

    @Override // qe3, tf9
    public void g() {
        if (y21.a) {
            tg4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ra7) obj).m.p = false;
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
            pe3 pe3Var = (pe3) arrayList2.get(size2);
            X(pe3Var.a.a);
            v(pe3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            kg9 kg9Var = (kg9) arrayList3.get(size3);
            X(kg9Var.a);
            d(kg9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            kg9 kg9Var2 = (kg9) arrayList4.get(size4);
            X(kg9Var2.a);
            u(kg9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((oe3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    pe3 pe3Var2 = (pe3) arrayList7.get(size7);
                    X(pe3Var2.a.a);
                    v(pe3Var2.a);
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
                    kg9 kg9Var3 = (kg9) arrayList9.get(size9);
                    X(kg9Var3.a);
                    u(kg9Var3);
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
                    I((oe3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                kg9 kg9Var4 = (kg9) arrayList12.remove(size12);
                kg9Var4.a.setVisibility(0);
                X(kg9Var4.a);
                d(kg9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // tf9
    public final long i() {
        return 250L;
    }

    @Override // tf9
    public final long j() {
        return 250L;
    }

    @Override // tf9
    public final b99 l(hg9 hg9Var, kg9 kg9Var, int i, List list) {
        b99 l = super.l(hg9Var, kg9Var, i, list);
        View view = kg9Var.a;
        if (!(view instanceof od2)) {
            return l;
        }
        oc2 oc2Var = new oc2((byte) 4);
        oc2Var.b = l.b;
        oc2Var.c = l.c;
        vd2 transitionParams = ((od2) view).getTransitionParams();
        oc2Var.e = transitionParams.b;
        oc2Var.f = transitionParams.c;
        oc2Var.g = transitionParams.d;
        oc2Var.h = transitionParams.e;
        return oc2Var;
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
    @Override // qe3, tf9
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
        vm1 vm1Var;
        int i5;
        ArrayList arrayList6;
        ra7 currentMessagesGroup;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList7;
        xa7 messageObject;
        ko1 ko1Var;
        int i6;
        int i7;
        boolean z12;
        yv1 yv1Var;
        Runnable runnable;
        vc7 vc7Var;
        int i8;
        qc2 qc2Var = this;
        ArrayList arrayList8 = qc2Var.p;
        boolean isEmpty = arrayList8.isEmpty();
        ArrayList arrayList9 = qc2Var.r;
        boolean isEmpty2 = arrayList9.isEmpty();
        ArrayList arrayList10 = qc2Var.s;
        boolean isEmpty3 = arrayList10.isEmpty();
        ArrayList arrayList11 = qc2Var.q;
        boolean isEmpty4 = arrayList11.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z13 = qc2Var.N;
        kf9 kf9Var = qc2Var.G;
        if (z13) {
            z = false;
            for (0; i8 < arrayList11.size(); i8 + 1) {
                if (qc2Var.Q) {
                    i8 = ((kg9) arrayList11.get(i8)).c() != (kf9Var.getAdapter() == null ? 0 : kf9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((kg9) arrayList11.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
            for (int i9 = 0; i9 < arrayList11.size(); i9++) {
                if (!V((kg9) arrayList11.get(i9))) {
                }
            }
            qc2Var.W();
            ArrayList arrayList12 = qc2Var.y;
            float f = 1.0f;
            if (z) {
                boolean isEmpty5 = arrayList8.isEmpty();
                boolean isEmpty6 = arrayList9.isEmpty();
                boolean isEmpty7 = arrayList10.isEmpty();
                boolean isEmpty8 = arrayList11.isEmpty();
                if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                    boolean z14 = (qc2Var.U == null || (ko1Var = qc2Var.T) == null || !((Boolean) ko1Var.run()).booleanValue()) ? false : true;
                    ArrayList arrayList13 = qc2Var.K;
                    ArrayList arrayList14 = qc2Var.A;
                    ArrayList arrayList15 = arrayList13;
                    ArrayList arrayList16 = qc2Var.S;
                    if (z14) {
                        boolean z15 = true;
                        int i10 = 0;
                        LongSparseArray longSparseArray = null;
                        while (i10 < arrayList8.size()) {
                            kg9 kg9Var = (kg9) arrayList8.get(i10);
                            if (arrayList16.contains(kg9Var)) {
                                z9 = isEmpty6;
                                View view = kg9Var.a;
                                z10 = isEmpty7;
                                if ((view instanceof od2) && ((od2) view).getCurrentMessagesGroup() != null && (messageObject = ((od2) kg9Var.a).getMessageObject()) != null && messageObject.h1() != 0) {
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
                                    arrayList16.remove(kg9Var);
                                    arrayList8.remove(i10);
                                    i10--;
                                    arrayList17.add(kg9Var);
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
                                    View view2 = ((kg9) arrayList19.get(0)).a;
                                    if (!(view2 instanceof od2) || (currentMessagesGroup = ((od2) view2).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                        if (y21.a) {
                                            tg4.b("animate remove group impl with thanos");
                                        }
                                        arrayList14.addAll(arrayList19);
                                        jie jieVar = (jie) qc2Var.U.run();
                                        for (int i12 = 0; i12 < arrayList19.size(); i12++) {
                                        }
                                        ArrayList arrayList20 = new ArrayList();
                                        i5 = i11;
                                        for (int i13 = 0; i13 < arrayList19.size(); i13++) {
                                            arrayList20.add(((kg9) arrayList19.get(i13)).a);
                                        }
                                        up1 up1Var = new up1(qc2Var, arrayList20, arrayList19, (byte) 17);
                                        hie hieVar = jieVar.a;
                                        if (hieVar != null) {
                                            hieVar.d(arrayList20, up1Var);
                                            Choreographer.getInstance().postFrameCallback(jieVar.b);
                                        } else {
                                            jieVar.c.add(new iie(arrayList20, up1Var));
                                        }
                                        arrayList6 = arrayList15;
                                        arrayList6.add((View) arrayList20.get(0));
                                        kf9Var.I0();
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
                                hashMap = qc2Var.J;
                                if (i < size) {
                                    break;
                                }
                                Object obj = arrayList8.get(i);
                                int i14 = i + 1;
                                kg9 kg9Var2 = (kg9) obj;
                                boolean z17 = (arrayList16.remove(kg9Var2) && z14) ? b : false;
                                if (y21.a) {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                    tg4.b("animate remove impl ".concat(z17 ? " with thanos" : ""));
                                } else {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                }
                                View view3 = kg9Var2.a;
                                arrayList14.add(kg9Var2);
                                if (!z17 || (vm1Var = qc2Var.U) == null) {
                                    z8 = z5;
                                    Property property = View.ALPHA;
                                    arrayList4 = arrayList2;
                                    float[] fArr = new float[2];
                                    fArr[0] = view3.getAlpha();
                                    fArr[b] = 0.0f;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, fArr);
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                    ofFloat.setDuration(qc2Var.d);
                                    ofFloat.addListener(new lc2(qc2Var, view3, kg9Var2));
                                    hashMap.put(kg9Var2, ofFloat);
                                    ofFloat.start();
                                } else {
                                    jie jieVar2 = (jie) vm1Var.run();
                                    z8 = z5;
                                    up1 up1Var2 = new up1(qc2Var, view3, kg9Var2, (byte) 18);
                                    hie hieVar2 = jieVar2.a;
                                    if (hieVar2 != null) {
                                        hieVar2.b(1.0f, view3, up1Var2);
                                        Choreographer.getInstance().postFrameCallback(jieVar2.b);
                                    } else {
                                        jieVar2.c.add(new iie(view3, up1Var2));
                                    }
                                    arrayList2.add(view3);
                                    arrayList4 = arrayList2;
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                }
                                kf9Var.I0();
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
                                qc2Var.u.add(arrayList21);
                                arrayList9.clear();
                                p6 p6Var = new p6(qc2Var, arrayList21, z16, b);
                                if (!qc2Var.C || isEmpty5) {
                                    p6Var.run();
                                } else {
                                    View view4 = ((pe3) arrayList21.get(0)).a.a;
                                    WeakHashMap weakHashMap = fef.a;
                                    view4.postOnAnimationDelayed(p6Var, 0L);
                                }
                            }
                            if (!z3) {
                                ArrayList arrayList22 = new ArrayList();
                                arrayList22.addAll(arrayList10);
                                qc2Var.v.add(arrayList22);
                                arrayList10.clear();
                                zng zngVar = new zng(qc2Var, arrayList22, false, (byte) 4);
                                if (!qc2Var.C || isEmpty5) {
                                    zngVar.run();
                                } else {
                                    View view5 = ((oe3) arrayList22.get(0)).a.a;
                                    WeakHashMap weakHashMap2 = fef.a;
                                    view5.postOnAnimationDelayed(zngVar, 0L);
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
                                    kg9 kg9Var3 = (kg9) arrayList23.get(i15);
                                    if (y21.a) {
                                        tg4.b("animate add impl");
                                    }
                                    View view6 = kg9Var3.a;
                                    ArrayList arrayList24 = arrayList;
                                    arrayList24.add(kg9Var3);
                                    if (kg9Var3 == qc2Var.O) {
                                        view6.setAlpha(1.0f);
                                    }
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    if (view6 instanceof od2) {
                                        od2 od2Var = (od2) view6;
                                        if (od2Var.getAnimationOffsetX() != 0.0f) {
                                            animatorSet.playTogether(ObjectAnimator.ofFloat(od2Var, od2Var.me, od2Var.getAnimationOffsetX(), 0.0f));
                                        }
                                        od2Var.setPivotX(((od2Var.getBackgroundDrawableRight() - od2Var.getBackgroundDrawableLeft()) / 2.0f) + od2Var.getBackgroundDrawableLeft());
                                        view6.animate().translationY(0.0f).setDuration(qc2Var.c).start();
                                    } else {
                                        view6.animate().translationX(0.0f).translationY(0.0f).setDuration(qc2Var.c).start();
                                    }
                                    boolean z18 = !V(kg9Var3);
                                    long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view6.getBottom() / kf9Var.getMeasuredHeight()))) * 100.0f);
                                    if (!(view6 instanceof od2)) {
                                        i2 = size2;
                                    } else if (kg9Var3 == qc2Var.O) {
                                        sb2 sb2Var = qc2Var.P;
                                        if (sb2Var != null) {
                                            sb2Var.h.setAlpha(0.0f);
                                        }
                                        kf9Var.setClipChildren(false);
                                        final od2 od2Var2 = (od2) view6;
                                        View view7 = (View) qc2Var.P.getParent();
                                        float x = view7.getX() + qc2Var.P.getX() + qc2Var.P.h.getX();
                                        float y = view7.getY() + qc2Var.P.getY() + qc2Var.P.h.getY();
                                        float x2 = od2Var2.getX() + kf9Var.getX() + od2Var2.getPhotoImage().O0;
                                        float y2 = od2Var2.getY() + kf9Var.getY() + od2Var2.getPhotoImage().P0;
                                        final float width = qc2Var.P.h.getWidth();
                                        final float height = qc2Var.P.h.getHeight();
                                        final float f2 = od2Var2.getPhotoImage().Q0;
                                        final float f3 = od2Var2.getPhotoImage().R0;
                                        final float f4 = x - x2;
                                        final float f5 = y - y2;
                                        final float f6 = od2Var2.getPhotoImage().O0;
                                        final float f7 = od2Var2.getPhotoImage().P0;
                                        od2Var2.getTransitionParams().g0 = true;
                                        od2Var2.getTransitionParams().M1 = true;
                                        od2Var2.getPhotoImage().g0(f6 + f4, f6 + f5, width, height);
                                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jc2
                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                od2 od2Var3 = od2.this;
                                                od2Var3.getTransitionParams().N1 = floatValue;
                                                if (od2Var3.getTransitionParams().N1 > 1.0f) {
                                                    od2Var3.getTransitionParams().N1 = 1.0f;
                                                }
                                                float f8 = 1.0f - floatValue;
                                                od2Var3.getPhotoImage().g0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                                od2Var3.invalidate();
                                            }
                                        });
                                        i2 = size2;
                                        qc2Var = this;
                                        ofFloat2.addListener(new kc2(qc2Var, od2Var2, f6, f7, f2, f3));
                                        animatorSet.play(ofFloat2);
                                        max = max;
                                        z18 = false;
                                    } else {
                                        i2 = size2;
                                        ra7 currentMessagesGroup2 = ((od2) view6).getCurrentMessagesGroup();
                                        if (currentMessagesGroup2 != null) {
                                            Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                            HashMap hashMap2 = qc2Var.M;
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
                                    if (kg9Var3 == qc2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new lc2(qc2Var, kg9Var3, view6));
                                    hashMap.put(kg9Var3, animatorSet);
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
                        hashMap = qc2Var.J;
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
                        View view8 = ((kg9) arrayList11.get(i6)).a;
                        if (view8 instanceof od2) {
                            od2 od2Var3 = (od2) view8;
                            i6 = (od2Var3.getCurrentPosition() != null && (od2Var3.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                        }
                        i17 += ((kg9) arrayList11.get(i6)).a.getHeight();
                    }
                    int size3 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj2 = arrayList8.get(i18);
                        i18++;
                        qc2Var.D((kg9) obj2);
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
                            pe3 pe3Var = (pe3) obj3;
                            qc2Var.S(pe3Var.a, pe3Var, false);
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
                            kg9 kg9Var4 = (kg9) arrayList26.get(i20);
                            View view9 = kg9Var4.a;
                            ViewPropertyAnimator animate = view9.animate();
                            arrayList12.add(kg9Var4);
                            view9.setTranslationY(i17);
                            View view10 = kg9Var4.a;
                            view10.setScaleX(f);
                            view10.setScaleY(f);
                            od2 od2Var4 = view10 instanceof od2 ? (od2) view10 : null;
                            if (od2Var4 == null || !od2Var4.getTransitionParams().y0) {
                                view10.setAlpha(f);
                            }
                            yv1 yv1Var2 = qc2Var.F;
                            if (yv1Var2 != null) {
                                ArrayList arrayList27 = yv1Var2.P4;
                                if (od2Var4 != null && arrayList27.contains(od2Var4.getMessageObject())) {
                                    arrayList27.remove(od2Var4.getMessageObject());
                                    rs1 rs1Var = yv1Var2.e0;
                                    if (rs1Var.j0 == null || !((vc7Var = rs1Var.P0) == null || vc7Var.x0)) {
                                        i7 = size5;
                                    } else {
                                        i7 = size5;
                                        if (System.currentTimeMillis() - rs1Var.Q0 > 300) {
                                            z12 = true;
                                            rs1Var.Q0 = -1L;
                                            if (z12) {
                                                if (xa7.e5(od2Var4.getMessageObject().k)) {
                                                    if (Math.abs(view9.getTranslationY()) < view9.getMeasuredHeight() * 3.0f) {
                                                        new elf(od2Var4, yv1Var2.e0, qc2Var.G, yv1Var2.va, qc2Var.R).f.start();
                                                    }
                                                } else if (fna.o() != 0 && Math.abs(view9.getTranslationY()) < kf9Var.getMeasuredHeight()) {
                                                    yv1Var = yv1Var2;
                                                    ValueAnimator valueAnimator = new lge(od2Var4, yv1Var2, qc2Var.G, yv1Var2.va, qc2Var.R).d;
                                                    if (valueAnimator != null) {
                                                        valueAnimator.start();
                                                    }
                                                    rs1 rs1Var2 = yv1Var.e0;
                                                    runnable = rs1Var2.j0;
                                                    if (runnable != null) {
                                                        nm.r(runnable);
                                                        rs1Var2.k0 = true;
                                                        rs1Var2.j0.run();
                                                        rs1Var2.j0 = null;
                                                    }
                                                }
                                                yv1Var = yv1Var2;
                                                rs1 rs1Var22 = yv1Var.e0;
                                                runnable = rs1Var22.j0;
                                                if (runnable != null) {
                                                }
                                            }
                                            animate.translationY(0.0f).setDuration(250L).setInterpolator(qc2Var.o).setListener(new c22(qc2Var, kg9Var4, view9, animate, (byte) 1)).start();
                                            i17 = i17;
                                            i20 = i21;
                                            f = 1.0f;
                                        }
                                    }
                                    z12 = false;
                                    rs1Var.Q0 = -1L;
                                    if (z12) {
                                    }
                                    animate.translationY(0.0f).setDuration(250L).setInterpolator(qc2Var.o).setListener(new c22(qc2Var, kg9Var4, view9, animate, (byte) 1)).start();
                                    i17 = i17;
                                    i20 = i21;
                                    f = 1.0f;
                                }
                            }
                            i7 = size5;
                            animate.translationY(0.0f).setDuration(250L).setInterpolator(qc2Var.o).setListener(new c22(qc2Var, kg9Var4, view9, animate, (byte) 1)).start();
                            i17 = i17;
                            i20 = i21;
                            f = 1.0f;
                        }
                        arrayList26.clear();
                    }
                }
            }
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat3.addUpdateListener(new ht1(qc2Var, (byte) 9));
            ofFloat3.setDuration(qc2Var.d + 250);
            ofFloat3.start();
        }
        z = false;
        qc2Var.W();
        ArrayList arrayList122 = qc2Var.y;
        float f8 = 1.0f;
        if (z) {
        }
        ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat32.addUpdateListener(new ht1(qc2Var, (byte) 9));
        ofFloat32.setDuration(qc2Var.d + 250);
        ofFloat32.start();
    }

    @Override // qe3, fua
    public final void p(kg9 kg9Var) {
        R(kg9Var);
        View view = kg9Var.a;
        view.setAlpha(0.0f);
        if (V(kg9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof od2) {
            ((od2) view).getTransitionParams().i = true;
        }
        this.q.add(kg9Var);
    }

    @Override // qe3, fua
    public final boolean q(kg9 kg9Var, kg9 kg9Var2, b99 b99Var, int i, int i2, int i3, int i4) {
        if (kg9Var == kg9Var2) {
            return r(kg9Var, b99Var, i, i2, i3, i4);
        }
        View view = kg9Var.a;
        float animationOffsetX = view instanceof od2 ? ((od2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(kg9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof od2) {
            ((od2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = kg9Var2.a;
        R(kg9Var2);
        if (view2 instanceof od2) {
            ((od2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new oe3(kg9Var, kg9Var2, i, i2, i3, i4));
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
    @Override // qe3, fua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(kg9 kg9Var, b99 b99Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        od2 od2Var;
        om1 om1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        ra7 ra7Var;
        int i7;
        boolean b4;
        View view2 = kg9Var.a;
        if (view2 instanceof od2) {
            od2 od2Var2 = (od2) view2;
            translationX = i + ((int) od2Var2.getAnimationOffsetX());
            i5 = od2Var2.getTransitionParams().v2 != od2Var2.getTopMediaOffset() ? (od2Var2.getTransitionParams().v2 - od2Var2.getTopMediaOffset()) + i2 : i2;
            od2Var = od2Var2;
            om1Var = null;
        } else if (view2 instanceof om1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            om1Var = (om1) view2;
            od2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            od2Var = null;
            om1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (od2Var != null) {
            float f7 = od2Var.getPhotoImage().O0;
            float f8 = od2Var.getPhotoImage().P0;
            float f9 = od2Var.getPhotoImage().Q0;
            float f10 = od2Var.getPhotoImage().R0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = od2Var.getPhotoImage().a1[i9];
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
        R(kg9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        om1 om1Var2 = om1Var;
        pc2 pc2Var = new pc2(kg9Var, i8, translationY, i3, i4);
        if (od2Var != null) {
            vd2 transitionParams = od2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                od2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = b99Var instanceof oc2;
            kf9 kf9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = od2Var.getPhotoImage();
                view = view2;
                oc2 oc2Var = (oc2) b99Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || oc2Var.h == f || oc2Var.g == f) ? false : true;
                pc2Var.n = z3;
                if (z3) {
                    kf9Var.setClipChildren(false);
                    kf9Var.invalidate();
                    transitionParams.g0 = true;
                    if (od2Var.getMessageObject().t4()) {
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
                    float f13 = oc2Var.e;
                    if (f12 == f13 && transitionParams.o0 == oc2Var.f && transitionParams.q0 == oc2Var.h && transitionParams.p0 == oc2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        pc2Var.n = false;
                    } else {
                        pc2Var.o = f13;
                        pc2Var.p = oc2Var.f;
                        pc2Var.q = oc2Var.g;
                        pc2Var.r = oc2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            qa7 qa7Var = currentMessagesGroup.m;
                            boolean z5 = qa7Var.o;
                            if (z4 != z5) {
                                qa7Var.n = z5 ? 1.0f : f;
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
                        od2Var.K3(pc2Var.o, pc2Var.p, pc2Var.q, pc2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((b4 = od2Var.getMessageObject().b4())) {
                        pc2Var.v = od2Var.getBackgroundDrawableBottom() - rect.bottom;
                        pc2Var.u = od2Var.getBackgroundDrawableTop() - rect.top;
                        if (od2Var.g7 == transitionParams.F0) {
                            pc2Var.s = od2Var.getBackgroundDrawableLeft() - rect.left;
                            pc2Var.t = od2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (b4) {
                            pc2Var.s = od2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            pc2Var.t = od2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        pc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -pc2Var.s;
                        transitionParams.i0 = -pc2Var.t;
                        transitionParams.k0 = -pc2Var.u;
                        transitionParams.j0 = -pc2Var.v;
                        kf9Var.setClipChildren(false);
                        kf9Var.invalidate();
                    } else {
                        pc2Var.v = od2Var.getBackgroundDrawableBottom() - rect.bottom;
                        pc2Var.u = od2Var.getBackgroundDrawableTop() - rect.top;
                        if (od2Var.g7 == transitionParams.F0) {
                        }
                        pc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -pc2Var.s;
                        transitionParams.i0 = -pc2Var.t;
                        transitionParams.k0 = -pc2Var.u;
                        transitionParams.j0 = -pc2Var.v;
                        kf9Var.setClipChildren(false);
                        kf9Var.invalidate();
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
                    kf9 kf9Var2 = (kf9) view.getParent();
                    qa7 qa7Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < kf9Var2.getChildCount()) {
                        View childAt = kf9Var2.getChildAt(i15);
                        if (childAt instanceof od2) {
                            od2 od2Var3 = (od2) childAt;
                            if (od2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !od2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = od2Var3.getBackgroundDrawableLeft() + od2Var3.getLeft();
                                ra7Var = currentMessagesGroup;
                                int backgroundDrawableRight = od2Var3.getBackgroundDrawableRight() + od2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = od2Var3.getBackgroundDrawableTop() + od2Var3.getPaddingTop() + od2Var3.getTop();
                                int backgroundDrawableBottom = od2Var3.getBackgroundDrawableBottom() + od2Var3.getPaddingTop() + od2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (od2Var3.getTransitionParams().w0 || qa7Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = ra7Var;
                            }
                        }
                        ra7Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = ra7Var;
                    }
                    qa7Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        pc2Var.j = false;
                        qa7Var2.j = false;
                    } else {
                        int i20 = (-i16) + qa7Var2.b;
                        pc2Var.f = i20;
                        int i21 = (-i17) + qa7Var2.d;
                        pc2Var.g = i21;
                        int i22 = (-i18) + qa7Var2.a;
                        pc2Var.h = i22;
                        int i23 = (-i19) + qa7Var2.c;
                        pc2Var.i = i23;
                        pc2Var.j = true;
                        qa7Var2.j = true;
                        qa7Var2.f = i20;
                        qa7Var2.h = i21;
                        qa7Var2.e = i22;
                        qa7Var2.g = i23;
                        qa7Var2.n = qa7Var2.o ? 1.0f : f;
                        kf9Var2.setClipChildren(false);
                        kf9Var2.invalidate();
                    }
                    qa7Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(od2Var.getMessageObject().j1());
            HashMap hashMap = this.H;
            ra7 ra7Var2 = (ra7) hashMap.get(valueOf);
            if (ra7Var2 != null) {
                qa7 qa7Var3 = ra7Var2.m;
                hashMap.remove(Integer.valueOf(od2Var.getMessageObject().j1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = od2Var.getBackgroundDrawableLeft() + od2Var.getLeft();
                    int backgroundDrawableRight2 = od2Var.getBackgroundDrawableRight() + od2Var.getLeft();
                    int backgroundDrawableTop2 = od2Var.getBackgroundDrawableTop() + od2Var.getPaddingTop() + od2Var.getTop();
                    int backgroundDrawableBottom2 = od2Var.getBackgroundDrawableBottom() + od2Var.getPaddingTop() + od2Var.getTop();
                    pc2Var.w = true;
                    transitionParams.x0 = true;
                    pc2Var.s = backgroundDrawableLeft2 - qa7Var3.a;
                    pc2Var.t = backgroundDrawableRight2 - qa7Var3.c;
                    pc2Var.u = backgroundDrawableTop2 - qa7Var3.b;
                    pc2Var.v = backgroundDrawableBottom2 - qa7Var3.d;
                    pc2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - od2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-pc2Var.t) - od2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-pc2Var.u) - od2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-pc2Var.v) - od2Var.getTranslationY());
                    transitionParams.D0 = true;
                    kf9Var.setClipChildren(false);
                    kf9Var.invalidate();
                } else {
                    qa7Var3.i = true;
                }
            }
            oa7 oa7Var = od2Var.O;
            if (transitionParams.z0 != (od2Var.I6 || od2Var.M || (oa7Var != null && (oa7Var.l & 8) == 0 && od2Var.N.i))) {
                z = true;
                pc2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            pc2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.N1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !pc2Var.n && !pc2Var.w && !pc2Var.j && !pc2Var.k && !pc2Var.l && !a) {
                v(kg9Var);
                return false;
            }
        } else if (om1Var2 != null) {
            nm1 transitionParams2 = om1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean z7 = transitionParams2.a && transitionParams2.d.d0.a();
            pc2Var.m = z7;
            if (z7) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !z7) {
                v(kg9Var);
                return false;
            }
        } else if (view2 instanceof as0) {
            ((as0) view2).setAnimating(true);
        } else if (view2 instanceof j6f) {
            ((j6f) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(kg9Var);
            return false;
        }
        this.r.add(pc2Var);
        F();
        return true;
    }

    @Override // qe3, fua
    public final void s(kg9 kg9Var, b99 b99Var) {
        if (y21.a) {
            tg4.b("animate remove");
        }
        super.s(kg9Var, b99Var);
        View view = kg9Var.a;
        if (b99Var != null) {
            int i = b99Var.c;
            int top = view.getTop();
            int left = view.getLeft() - b99Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof od2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            od2 od2Var = (od2) view;
            if (left != 0) {
                od2Var.setAnimationOffsetX(-left);
            }
            if (b99Var instanceof oc2) {
                oc2 oc2Var = (oc2) b99Var;
                od2Var.K3(oc2Var.e, oc2Var.f, oc2Var.g, oc2Var.h);
            }
        }
    }
}
