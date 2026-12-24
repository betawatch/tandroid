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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class gf2 extends th3 {
    public static final m93 V = new m93(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final yx1 F;
    public final uo9 G;
    public boolean N;
    public vp9 O;
    public de2 P;
    public boolean Q;
    public final h8c R;
    public bq1 T;
    public mo1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public gf2(yx1 yx1Var, uo9 uo9Var, h8c h8cVar) {
        this.R = h8cVar;
        this.F = yx1Var;
        this.G = uo9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(vp9 vp9Var) {
        View view = vp9Var.a;
        if (!(view instanceof eg2)) {
            return false;
        }
        eg2 eg2Var = (eg2) view;
        return (eg2Var.getAdditionalPaddingHeight() <= 0 || eg2Var.getMessageObject() == null || eg2Var.getMessageObject().a4()) ? false : true;
    }

    @Override // th3
    public final void B(rh3 rh3Var) {
        gf2 gf2Var;
        rh3 rh3Var2;
        vp9 vp9Var = rh3Var.a;
        View view = vp9Var == null ? null : vp9Var.a;
        vp9 vp9Var2 = rh3Var.b;
        View view2 = vp9Var2 != null ? vp9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(rh3Var.a);
            duration.translationX(rh3Var.e - rh3Var.c);
            duration.translationY(rh3Var.f - rh3Var.d);
            gf2Var = this;
            rh3Var2 = rh3Var;
            duration.alpha(0.0f).setListener(new df2(gf2Var, rh3Var2, duration, view, (byte) 0)).start();
        } else {
            gf2Var = this;
            rh3Var2 = rh3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(rh3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new df2(gf2Var, rh3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // th3
    public final void C(vp9 vp9Var, sh3 sh3Var) {
        S(vp9Var, sh3Var, false);
    }

    @Override // th3
    public final boolean J(rh3 rh3Var, vp9 vp9Var) {
        t7c t7cVar;
        if (g41.a) {
            tk4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(vp9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = vp9Var.a;
        if (this.K.contains(view) && (t7cVar = (t7c) this.U.run()) != null) {
            t7cVar.a(view);
        }
        if (rh3Var.b == vp9Var) {
            rh3Var.b = null;
        } else {
            if (rh3Var.a != vp9Var) {
                return false;
            }
            rh3Var.a = null;
        }
        X(view);
        d(vp9Var);
        return true;
    }

    @Override // th3
    public final long L() {
        return 0L;
    }

    @Override // th3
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
    public final void S(final vp9 vp9Var, sh3 sh3Var, boolean z) {
        vp9 vp9Var2;
        lg2 lg2Var;
        int i;
        eg2 eg2Var;
        boolean z2;
        float f;
        boolean z3;
        final ff2 ff2Var;
        final eg2 eg2Var2;
        lg2 lg2Var2;
        final byte b;
        final lg2 lg2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = sh3Var.c;
        int i3 = sh3Var.e;
        View view = vp9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(vp9Var);
        final ff2 ff2Var2 = (ff2) sh3Var;
        if (this.F != null) {
            if (view instanceof dt0) {
                dt0 dt0Var = (dt0) view;
                float translationY = dt0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new cf2(this, dt0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof pwc) {
                pwc pwcVar = (pwc) view;
                float translationY2 = pwcVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new cf2(this, pwcVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            vp9Var2 = vp9Var;
            if (z) {
                m93 m93Var = this.o;
                if (m93Var != null) {
                    animatorSet.setInterpolator(m93Var);
                }
            } else {
                animatorSet.setInterpolator(m93.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new et1(this, vp9Var2, i4, view));
            animatorSet.start();
            this.J.put(vp9Var2, animatorSet);
        }
        if (view instanceof eg2) {
            final eg2 eg2Var3 = (eg2) view;
            final lg2 transitionParams = eg2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(eg2Var3, eg2Var3.me, 0.0f));
            if (ff2Var2.n) {
                eg2Var3.J3(ff2Var2.o, ff2Var2.p, ff2Var2.q, ff2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = eg2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : eg2Var3.getCurrentMessagesGroup().m.n;
                final float l2 = eg2Var3.getCurrentMessagesGroup() == null ? eg2Var3.l2() : eg2Var3.getCurrentMessagesGroup().c;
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
                        iArr[i5] = eg2Var3.getPhotoImage().a1[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: we2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ff2 ff2Var3 = ff2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = ff2Var3.o * f3;
                        lg2 lg2Var4 = transitionParams;
                        float f5 = (lg2Var4.n0 * floatValue) + f4;
                        float f6 = (lg2Var4.o0 * floatValue) + (ff2Var3.p * f3);
                        float f7 = (lg2Var4.p0 * floatValue) + (ff2Var3.q * f3);
                        float f8 = (lg2Var4.q0 * floatValue) + (ff2Var3.r * f3);
                        boolean z5 = z4;
                        eg2 eg2Var4 = eg2Var3;
                        if (z5) {
                            float f9 = (l2 * floatValue) + (f2 * f3);
                            lg2Var4.v0 = f9;
                            if (eg2Var4.getCurrentMessagesGroup() != null) {
                                eg2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (lg2Var4.C0) {
                            ImageReceiver photoImage = eg2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = lg2Var4.B0;
                            photoImage.q0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        eg2Var4.J3(f5, f6, f7, f8);
                        vp9Var.a.invalidate();
                    }
                };
                lg2Var = transitionParams;
                eg2Var = eg2Var3;
                vp9Var2 = vp9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                lg2Var = transitionParams;
                i = 2;
                eg2Var = eg2Var3;
                vp9Var2 = vp9Var;
                z2 = false;
            }
            if (ff2Var2.v == 0 && ff2Var2.t == 0 && ff2Var2.u == 0 && ff2Var2.s == 0) {
                f = 0.0f;
                lg2Var.l0 = 0.0f;
                lg2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                uo9 uo9Var = this.G;
                uo9Var.setClipChildren(z2);
                uo9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = ff2Var2.l;
                int i7 = ff2Var2.s;
                if (z5) {
                    lg2Var.l0 = -i7;
                    lg2Var.m0 = -ff2Var2.t;
                } else {
                    lg2Var.l0 = (-i7) - eg2Var.getAnimationOffsetX();
                    lg2Var.m0 = (-ff2Var2.t) - eg2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new im(ff2Var2, lg2Var, eg2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                ff2Var2.j = z3;
            }
            if (ff2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                lg2 lg2Var4 = lg2Var;
                final zh7 zh7Var = currentMessagesGroup.m;
                final uo9 uo9Var2 = (uo9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                lg2Var2 = lg2Var4;
                final float f4 = f;
                ff2Var = ff2Var2;
                eg2Var2 = eg2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ff2 ff2Var3 = ff2Var;
                        zh7 zh7Var2 = zh7.this;
                        zh7Var2.f = ff2Var3.f * floatValue;
                        zh7Var2.h = ff2Var3.g * floatValue;
                        zh7Var2.e = ff2Var3.h * floatValue;
                        zh7Var2.g = ff2Var3.i * floatValue;
                        if (z6) {
                            zh7Var2.n = rl4.z(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        uo9 uo9Var3 = uo9Var2;
                        if (uo9Var3 != null) {
                            uo9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new q01(zh7Var, (byte) 26));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                ff2Var = ff2Var2;
                eg2Var2 = eg2Var;
                lg2Var2 = lg2Var;
                b = 0;
            }
            if (ff2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                lg2Var3 = lg2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ye2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        eg2 eg2Var4 = eg2Var2;
                        lg2 lg2Var5 = lg2Var3;
                        switch (b4) {
                            case 0:
                                lg2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                eg2Var4.invalidate();
                                break;
                            default:
                                lg2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                eg2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                lg2Var3 = lg2Var2;
            }
            if (ff2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                lg2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ye2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        eg2 eg2Var4 = eg2Var2;
                        lg2 lg2Var5 = lg2Var3;
                        switch (b4) {
                            case 0:
                                lg2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                eg2Var4.invalidate();
                                break;
                            default:
                                lg2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                eg2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            vp9Var2 = vp9Var;
            if (view instanceof fo1) {
                fo1 fo1Var = (fo1) view;
                eo1 transitionParams2 = fo1Var.getTransitionParams();
                if (ff2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new gm(transitionParams2, fo1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new et1(this, vp9Var2, i4, view));
        animatorSet.start();
        this.J.put(vp9Var2, animatorSet);
    }

    public final void T() {
        t7c t7cVar;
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
        if (this.K.isEmpty() || (t7cVar = (t7c) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = t7cVar.c;
        if (t7cVar.e) {
            return;
        }
        t7cVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            s7c s7cVar = (s7c) obj2;
            Runnable runnable = s7cVar.d;
            if (runnable != null) {
                t7c.b(runnable);
                s7cVar.d = null;
            }
        }
        arrayList2.clear();
        r7c r7cVar = t7cVar.a;
        if (r7cVar != null) {
            r7cVar.g();
        }
        Runnable runnable2 = t7cVar.d;
        if (runnable2 != null) {
            t7cVar.d = null;
            t7c.b(runnable2);
        }
    }

    public final void U(ai7 ai7Var) {
        if (ai7Var == null) {
            return;
        }
        ArrayList arrayList = ai7Var.d;
        zh7 zh7Var = ai7Var.m;
        if (arrayList.size() == 0) {
            zh7Var.i = true;
            return;
        }
        if (zh7Var.b == 0 && zh7Var.d == 0 && zh7Var.a == 0 && zh7Var.c == 0) {
            uo9 uo9Var = this.G;
            int childCount = uo9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = uo9Var.getChildAt(i);
                if (childAt instanceof eg2) {
                    eg2 eg2Var = (eg2) childAt;
                    fi7 messageObject = eg2Var.getMessageObject();
                    if (eg2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        zh7Var.b = eg2Var.getBackgroundDrawableTop() + eg2Var.getPaddingTop() + eg2Var.getTop();
                        zh7Var.d = eg2Var.getBackgroundDrawableBottom() + eg2Var.getPaddingTop() + eg2Var.getTop();
                        zh7Var.a = eg2Var.getBackgroundDrawableLeft() + eg2Var.getLeft();
                        zh7Var.c = eg2Var.getBackgroundDrawableRight() + eg2Var.getLeft();
                        zh7Var.o = eg2Var.l2();
                        zh7Var.k = eg2Var.V2();
                        zh7Var.l = eg2Var.U2();
                        zh7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(ai7Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof dt0;
        uo9 uo9Var = this.G;
        if (z) {
            int measuredHeight = (uo9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((dt0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof pwc) {
            int measuredHeight2 = (uo9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((pwc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            eg2Var.getTransitionParams().e();
            eg2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof fo1)) {
                view.setTranslationX(0.0f);
                return;
            }
            eo1 transitionParams = ((fo1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void Y(bq1 bq1Var, mo1 mo1Var) {
        this.T = bq1Var;
        this.U = mo1Var;
    }

    public final boolean Z(View view) {
        vp9 W;
        if (this.N || (W = this.G.W(view)) == null) {
            return false;
        }
        return this.q.contains(W) || this.y.contains(W);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005c A[LOOP:3: B:30:0x0056->B:32:0x005c, LOOP_END] */
    @Override // n5b, ep9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(vp9 vp9Var, gi9 gi9Var, gi9 gi9Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(vp9Var, gi9Var, gi9Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((vp9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (!V((vp9) arrayList.get(i3))) {
                    }
                }
                i = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    i += ((vp9) arrayList.get(i4)).a.getHeight();
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((vp9) arrayList.get(i5)).a.setTranslationY(i);
                }
            }
            i = 0;
            while (i5 < arrayList.size()) {
            }
        }
        return a;
    }

    public final boolean a0(View view) {
        vp9 W = this.G.W(view);
        if (W != null) {
            return this.p.contains(W) || this.A.contains(W);
        }
        return false;
    }

    @Override // th3, ep9
    public final void f(vp9 vp9Var) {
        t7c t7cVar;
        Animator animator = (Animator) this.J.remove(vp9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = vp9Var.a;
        if (this.K.contains(view) && (t7cVar = (t7c) this.U.run()) != null) {
            t7cVar.a(view);
        }
        if (this.A.remove(vp9Var)) {
            view.setVisibility(0);
            d(vp9Var);
        }
        super.f(vp9Var);
        X(view);
    }

    @Override // th3, ep9
    public void g() {
        if (g41.a) {
            tk4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ai7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        de2 de2Var = this.P;
        if (de2Var != null) {
            de2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            sh3 sh3Var = (sh3) arrayList2.get(size2);
            X(sh3Var.a.a);
            v(sh3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            vp9 vp9Var = (vp9) arrayList3.get(size3);
            X(vp9Var.a);
            d(vp9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            vp9 vp9Var2 = (vp9) arrayList4.get(size4);
            X(vp9Var2.a);
            u(vp9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((rh3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    sh3 sh3Var2 = (sh3) arrayList7.get(size7);
                    X(sh3Var2.a.a);
                    v(sh3Var2.a);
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
                    vp9 vp9Var3 = (vp9) arrayList9.get(size9);
                    X(vp9Var3.a);
                    u(vp9Var3);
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
                    I((rh3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                vp9 vp9Var4 = (vp9) arrayList12.remove(size12);
                vp9Var4.a.setVisibility(0);
                X(vp9Var4.a);
                d(vp9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // ep9
    public final long i() {
        return 250L;
    }

    @Override // ep9
    public final long j() {
        return 250L;
    }

    @Override // ep9
    public final gi9 l(sp9 sp9Var, vp9 vp9Var, int i, List list) {
        gi9 l = super.l(sp9Var, vp9Var, i, list);
        View view = vp9Var.a;
        if (!(view instanceof eg2)) {
            return l;
        }
        ef2 ef2Var = new ef2((byte) 4);
        ef2Var.b = l.b;
        ef2Var.c = l.c;
        lg2 transitionParams = ((eg2) view).getTransitionParams();
        ef2Var.e = transitionParams.b;
        ef2Var.f = transitionParams.c;
        ef2Var.g = transitionParams.d;
        ef2Var.h = transitionParams.e;
        return ef2Var;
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
    @Override // th3, ep9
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
        mo1 mo1Var;
        int i5;
        ArrayList arrayList6;
        ai7 currentMessagesGroup;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList7;
        fi7 messageObject;
        bq1 bq1Var;
        int i6;
        int i7;
        boolean z12;
        yx1 yx1Var;
        Runnable runnable;
        fk7 fk7Var;
        int i8;
        gf2 gf2Var = this;
        ArrayList arrayList8 = gf2Var.p;
        boolean isEmpty = arrayList8.isEmpty();
        ArrayList arrayList9 = gf2Var.r;
        boolean isEmpty2 = arrayList9.isEmpty();
        ArrayList arrayList10 = gf2Var.s;
        boolean isEmpty3 = arrayList10.isEmpty();
        ArrayList arrayList11 = gf2Var.q;
        boolean isEmpty4 = arrayList11.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z13 = gf2Var.N;
        uo9 uo9Var = gf2Var.G;
        if (z13) {
            z = false;
            for (0; i8 < arrayList11.size(); i8 + 1) {
                if (gf2Var.Q) {
                    i8 = ((vp9) arrayList11.get(i8)).c() != (uo9Var.getAdapter() == null ? 0 : uo9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((vp9) arrayList11.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
            for (int i9 = 0; i9 < arrayList11.size(); i9++) {
                if (!V((vp9) arrayList11.get(i9))) {
                }
            }
            gf2Var.W();
            ArrayList arrayList12 = gf2Var.y;
            float f = 1.0f;
            if (z) {
                boolean isEmpty5 = arrayList8.isEmpty();
                boolean isEmpty6 = arrayList9.isEmpty();
                boolean isEmpty7 = arrayList10.isEmpty();
                boolean isEmpty8 = arrayList11.isEmpty();
                if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                    boolean z14 = (gf2Var.U == null || (bq1Var = gf2Var.T) == null || !((Boolean) bq1Var.run()).booleanValue()) ? false : true;
                    ArrayList arrayList13 = gf2Var.K;
                    ArrayList arrayList14 = gf2Var.A;
                    ArrayList arrayList15 = arrayList13;
                    ArrayList arrayList16 = gf2Var.S;
                    if (z14) {
                        boolean z15 = true;
                        int i10 = 0;
                        LongSparseArray longSparseArray = null;
                        while (i10 < arrayList8.size()) {
                            vp9 vp9Var = (vp9) arrayList8.get(i10);
                            if (arrayList16.contains(vp9Var)) {
                                z9 = isEmpty6;
                                View view = vp9Var.a;
                                z10 = isEmpty7;
                                if ((view instanceof eg2) && ((eg2) view).getCurrentMessagesGroup() != null && (messageObject = ((eg2) vp9Var.a).getMessageObject()) != null && messageObject.g1() != 0) {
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
                                    arrayList16.remove(vp9Var);
                                    arrayList8.remove(i10);
                                    i10--;
                                    arrayList17.add(vp9Var);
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
                                    View view2 = ((vp9) arrayList19.get(0)).a;
                                    if (!(view2 instanceof eg2) || (currentMessagesGroup = ((eg2) view2).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                        if (g41.a) {
                                            tk4.b("animate remove group impl with thanos");
                                        }
                                        arrayList14.addAll(arrayList19);
                                        t7c t7cVar = (t7c) gf2Var.U.run();
                                        for (int i12 = 0; i12 < arrayList19.size(); i12++) {
                                        }
                                        ArrayList arrayList20 = new ArrayList();
                                        i5 = i11;
                                        for (int i13 = 0; i13 < arrayList19.size(); i13++) {
                                            arrayList20.add(((vp9) arrayList19.get(i13)).a);
                                        }
                                        jr1 jr1Var = new jr1(gf2Var, arrayList20, arrayList19, (byte) 17);
                                        r7c r7cVar = t7cVar.a;
                                        if (r7cVar != null) {
                                            r7cVar.d(arrayList20, jr1Var);
                                            Choreographer.getInstance().postFrameCallback(t7cVar.b);
                                        } else {
                                            t7cVar.c.add(new s7c(arrayList20, jr1Var));
                                        }
                                        arrayList6 = arrayList15;
                                        arrayList6.add((View) arrayList20.get(0));
                                        uo9Var.I0();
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
                                hashMap = gf2Var.J;
                                if (i < size) {
                                    break;
                                }
                                Object obj = arrayList8.get(i);
                                int i14 = i + 1;
                                vp9 vp9Var2 = (vp9) obj;
                                boolean z17 = (arrayList16.remove(vp9Var2) && z14) ? b : false;
                                if (g41.a) {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                    tk4.b("animate remove impl ".concat(z17 ? " with thanos" : ""));
                                } else {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                }
                                View view3 = vp9Var2.a;
                                arrayList14.add(vp9Var2);
                                if (!z17 || (mo1Var = gf2Var.U) == null) {
                                    z8 = z5;
                                    Property property = View.ALPHA;
                                    arrayList4 = arrayList2;
                                    float[] fArr = new float[2];
                                    fArr[0] = view3.getAlpha();
                                    fArr[b] = 0.0f;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, fArr);
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                    ofFloat.setDuration(gf2Var.d);
                                    ofFloat.addListener(new bf2(gf2Var, view3, vp9Var2));
                                    hashMap.put(vp9Var2, ofFloat);
                                    ofFloat.start();
                                } else {
                                    t7c t7cVar2 = (t7c) mo1Var.run();
                                    z8 = z5;
                                    jr1 jr1Var2 = new jr1(gf2Var, view3, vp9Var2, (byte) 18);
                                    r7c r7cVar2 = t7cVar2.a;
                                    if (r7cVar2 != null) {
                                        r7cVar2.b(1.0f, view3, jr1Var2);
                                        Choreographer.getInstance().postFrameCallback(t7cVar2.b);
                                    } else {
                                        t7cVar2.c.add(new s7c(view3, jr1Var2));
                                    }
                                    arrayList2.add(view3);
                                    arrayList4 = arrayList2;
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                }
                                uo9Var.I0();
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
                                gf2Var.u.add(arrayList21);
                                arrayList9.clear();
                                q6 q6Var = new q6(gf2Var, arrayList21, z16, b);
                                if (!gf2Var.C || isEmpty5) {
                                    q6Var.run();
                                } else {
                                    View view4 = ((sh3) arrayList21.get(0)).a.a;
                                    WeakHashMap weakHashMap = m4d.a;
                                    view4.postOnAnimationDelayed(q6Var, 0L);
                                }
                            }
                            if (!z3) {
                                ArrayList arrayList22 = new ArrayList();
                                arrayList22.addAll(arrayList10);
                                gf2Var.v.add(arrayList22);
                                arrayList10.clear();
                                mee meeVar = new mee(gf2Var, arrayList22, false, (byte) 4);
                                if (!gf2Var.C || isEmpty5) {
                                    meeVar.run();
                                } else {
                                    View view5 = ((rh3) arrayList22.get(0)).a.a;
                                    WeakHashMap weakHashMap2 = m4d.a;
                                    view5.postOnAnimationDelayed(meeVar, 0L);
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
                                    vp9 vp9Var3 = (vp9) arrayList23.get(i15);
                                    if (g41.a) {
                                        tk4.b("animate add impl");
                                    }
                                    View view6 = vp9Var3.a;
                                    ArrayList arrayList24 = arrayList;
                                    arrayList24.add(vp9Var3);
                                    if (vp9Var3 == gf2Var.O) {
                                        view6.setAlpha(1.0f);
                                    }
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    if (view6 instanceof eg2) {
                                        eg2 eg2Var = (eg2) view6;
                                        if (eg2Var.getAnimationOffsetX() != 0.0f) {
                                            animatorSet.playTogether(ObjectAnimator.ofFloat(eg2Var, eg2Var.me, eg2Var.getAnimationOffsetX(), 0.0f));
                                        }
                                        eg2Var.setPivotX(((eg2Var.getBackgroundDrawableRight() - eg2Var.getBackgroundDrawableLeft()) / 2.0f) + eg2Var.getBackgroundDrawableLeft());
                                        view6.animate().translationY(0.0f).setDuration(gf2Var.c).start();
                                    } else {
                                        view6.animate().translationX(0.0f).translationY(0.0f).setDuration(gf2Var.c).start();
                                    }
                                    boolean z18 = !V(vp9Var3);
                                    long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view6.getBottom() / uo9Var.getMeasuredHeight()))) * 100.0f);
                                    if (!(view6 instanceof eg2)) {
                                        i2 = size2;
                                    } else if (vp9Var3 == gf2Var.O) {
                                        de2 de2Var = gf2Var.P;
                                        if (de2Var != null) {
                                            de2Var.h.setAlpha(0.0f);
                                        }
                                        uo9Var.setClipChildren(false);
                                        final eg2 eg2Var2 = (eg2) view6;
                                        View view7 = (View) gf2Var.P.getParent();
                                        float x = view7.getX() + gf2Var.P.getX() + gf2Var.P.h.getX();
                                        float y = view7.getY() + gf2Var.P.getY() + gf2Var.P.h.getY();
                                        float x2 = eg2Var2.getX() + uo9Var.getX() + eg2Var2.getPhotoImage().O0;
                                        float y2 = eg2Var2.getY() + uo9Var.getY() + eg2Var2.getPhotoImage().P0;
                                        final float width = gf2Var.P.h.getWidth();
                                        final float height = gf2Var.P.h.getHeight();
                                        final float f2 = eg2Var2.getPhotoImage().Q0;
                                        final float f3 = eg2Var2.getPhotoImage().R0;
                                        final float f4 = x - x2;
                                        final float f5 = y - y2;
                                        final float f6 = eg2Var2.getPhotoImage().O0;
                                        final float f7 = eg2Var2.getPhotoImage().P0;
                                        eg2Var2.getTransitionParams().g0 = true;
                                        eg2Var2.getTransitionParams().M1 = true;
                                        eg2Var2.getPhotoImage().h0(f6 + f4, f6 + f5, width, height);
                                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ze2
                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                eg2 eg2Var3 = eg2.this;
                                                eg2Var3.getTransitionParams().N1 = floatValue;
                                                if (eg2Var3.getTransitionParams().N1 > 1.0f) {
                                                    eg2Var3.getTransitionParams().N1 = 1.0f;
                                                }
                                                float f8 = 1.0f - floatValue;
                                                eg2Var3.getPhotoImage().h0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                                eg2Var3.invalidate();
                                            }
                                        });
                                        i2 = size2;
                                        gf2Var = this;
                                        ofFloat2.addListener(new af2(gf2Var, eg2Var2, f6, f7, f2, f3));
                                        animatorSet.play(ofFloat2);
                                        max = max;
                                        z18 = false;
                                    } else {
                                        i2 = size2;
                                        ai7 currentMessagesGroup2 = ((eg2) view6).getCurrentMessagesGroup();
                                        if (currentMessagesGroup2 != null) {
                                            Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                            HashMap hashMap2 = gf2Var.M;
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
                                    if (vp9Var3 == gf2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new bf2(gf2Var, vp9Var3, view6));
                                    hashMap.put(vp9Var3, animatorSet);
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
                        hashMap = gf2Var.J;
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
                        View view8 = ((vp9) arrayList11.get(i6)).a;
                        if (view8 instanceof eg2) {
                            eg2 eg2Var3 = (eg2) view8;
                            i6 = (eg2Var3.getCurrentPosition() != null && (eg2Var3.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                        }
                        i17 += ((vp9) arrayList11.get(i6)).a.getHeight();
                    }
                    int size3 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj2 = arrayList8.get(i18);
                        i18++;
                        gf2Var.D((vp9) obj2);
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
                            sh3 sh3Var = (sh3) obj3;
                            gf2Var.S(sh3Var.a, sh3Var, false);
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
                            vp9 vp9Var4 = (vp9) arrayList26.get(i20);
                            View view9 = vp9Var4.a;
                            ViewPropertyAnimator animate = view9.animate();
                            arrayList12.add(vp9Var4);
                            view9.setTranslationY(i17);
                            View view10 = vp9Var4.a;
                            view10.setScaleX(f);
                            view10.setScaleY(f);
                            eg2 eg2Var4 = view10 instanceof eg2 ? (eg2) view10 : null;
                            if (eg2Var4 == null || !eg2Var4.getTransitionParams().y0) {
                                view10.setAlpha(f);
                            }
                            yx1 yx1Var2 = gf2Var.F;
                            if (yx1Var2 != null) {
                                ArrayList arrayList27 = yx1Var2.O4;
                                if (eg2Var4 != null && arrayList27.contains(eg2Var4.getMessageObject())) {
                                    arrayList27.remove(eg2Var4.getMessageObject());
                                    lu1 lu1Var = yx1Var2.e0;
                                    if (lu1Var.j0 == null || !((fk7Var = lu1Var.P0) == null || fk7Var.x0)) {
                                        i7 = size5;
                                    } else {
                                        i7 = size5;
                                        if (System.currentTimeMillis() - lu1Var.Q0 > 300) {
                                            z12 = true;
                                            lu1Var.Q0 = -1L;
                                            if (z12) {
                                                if (fi7.d5(eg2Var4.getMessageObject().k)) {
                                                    if (Math.abs(view9.getTranslationY()) < view9.getMeasuredHeight() * 3.0f) {
                                                        new kbd(eg2Var4, yx1Var2.e0, gf2Var.G, yx1Var2.ua, gf2Var.R).f.start();
                                                    }
                                                } else if (yxa.o() != 0 && Math.abs(view9.getTranslationY()) < uo9Var.getMeasuredHeight()) {
                                                    yx1Var = yx1Var2;
                                                    ValueAnimator valueAnimator = new u5c(eg2Var4, yx1Var2, gf2Var.G, yx1Var2.ua, gf2Var.R).d;
                                                    if (valueAnimator != null) {
                                                        valueAnimator.start();
                                                    }
                                                    lu1 lu1Var2 = yx1Var.e0;
                                                    runnable = lu1Var2.j0;
                                                    if (runnable != null) {
                                                        cn.r(runnable);
                                                        lu1Var2.k0 = true;
                                                        lu1Var2.j0.run();
                                                        lu1Var2.j0 = null;
                                                    }
                                                }
                                                yx1Var = yx1Var2;
                                                lu1 lu1Var22 = yx1Var.e0;
                                                runnable = lu1Var22.j0;
                                                if (runnable != null) {
                                                }
                                            }
                                            animate.translationY(0.0f).setDuration(250L).setInterpolator(gf2Var.o).setListener(new f42(gf2Var, vp9Var4, view9, animate, (byte) 1)).start();
                                            i17 = i17;
                                            i20 = i21;
                                            f = 1.0f;
                                        }
                                    }
                                    z12 = false;
                                    lu1Var.Q0 = -1L;
                                    if (z12) {
                                    }
                                    animate.translationY(0.0f).setDuration(250L).setInterpolator(gf2Var.o).setListener(new f42(gf2Var, vp9Var4, view9, animate, (byte) 1)).start();
                                    i17 = i17;
                                    i20 = i21;
                                    f = 1.0f;
                                }
                            }
                            i7 = size5;
                            animate.translationY(0.0f).setDuration(250L).setInterpolator(gf2Var.o).setListener(new f42(gf2Var, vp9Var4, view9, animate, (byte) 1)).start();
                            i17 = i17;
                            i20 = i21;
                            f = 1.0f;
                        }
                        arrayList26.clear();
                    }
                }
            }
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat3.addUpdateListener(new cv1(gf2Var, (byte) 9));
            ofFloat3.setDuration(gf2Var.d + 250);
            ofFloat3.start();
        }
        z = false;
        gf2Var.W();
        ArrayList arrayList122 = gf2Var.y;
        float f8 = 1.0f;
        if (z) {
        }
        ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat32.addUpdateListener(new cv1(gf2Var, (byte) 9));
        ofFloat32.setDuration(gf2Var.d + 250);
        ofFloat32.start();
    }

    @Override // th3, n5b
    public final void p(vp9 vp9Var) {
        R(vp9Var);
        View view = vp9Var.a;
        view.setAlpha(0.0f);
        if (V(vp9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof eg2) {
            ((eg2) view).getTransitionParams().i = true;
        }
        this.q.add(vp9Var);
    }

    @Override // th3, n5b
    public final boolean q(vp9 vp9Var, vp9 vp9Var2, gi9 gi9Var, int i, int i2, int i3, int i4) {
        if (vp9Var == vp9Var2) {
            return r(vp9Var, gi9Var, i, i2, i3, i4);
        }
        View view = vp9Var.a;
        float animationOffsetX = view instanceof eg2 ? ((eg2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(vp9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof eg2) {
            ((eg2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = vp9Var2.a;
        R(vp9Var2);
        if (view2 instanceof eg2) {
            ((eg2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new rh3(vp9Var, vp9Var2, i, i2, i3, i4));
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
    @Override // th3, n5b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(vp9 vp9Var, gi9 gi9Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        eg2 eg2Var;
        fo1 fo1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        ai7 ai7Var;
        int i7;
        boolean a4;
        View view2 = vp9Var.a;
        if (view2 instanceof eg2) {
            eg2 eg2Var2 = (eg2) view2;
            translationX = i + ((int) eg2Var2.getAnimationOffsetX());
            i5 = eg2Var2.getTransitionParams().v2 != eg2Var2.getTopMediaOffset() ? (eg2Var2.getTransitionParams().v2 - eg2Var2.getTopMediaOffset()) + i2 : i2;
            eg2Var = eg2Var2;
            fo1Var = null;
        } else if (view2 instanceof fo1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            fo1Var = (fo1) view2;
            eg2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            eg2Var = null;
            fo1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (eg2Var != null) {
            float f7 = eg2Var.getPhotoImage().O0;
            float f8 = eg2Var.getPhotoImage().P0;
            float f9 = eg2Var.getPhotoImage().Q0;
            float f10 = eg2Var.getPhotoImage().R0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = eg2Var.getPhotoImage().a1[i9];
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
        R(vp9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        fo1 fo1Var2 = fo1Var;
        ff2 ff2Var = new ff2(vp9Var, i8, translationY, i3, i4);
        if (eg2Var != null) {
            lg2 transitionParams = eg2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                eg2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = gi9Var instanceof ef2;
            uo9 uo9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = eg2Var.getPhotoImage();
                view = view2;
                ef2 ef2Var = (ef2) gi9Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || ef2Var.h == f || ef2Var.g == f) ? false : true;
                ff2Var.n = z3;
                if (z3) {
                    uo9Var.setClipChildren(false);
                    uo9Var.invalidate();
                    transitionParams.g0 = true;
                    if (eg2Var.getMessageObject().s4()) {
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
                    float f13 = ef2Var.e;
                    if (f12 == f13 && transitionParams.o0 == ef2Var.f && transitionParams.q0 == ef2Var.h && transitionParams.p0 == ef2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        ff2Var.n = false;
                    } else {
                        ff2Var.o = f13;
                        ff2Var.p = ef2Var.f;
                        ff2Var.q = ef2Var.g;
                        ff2Var.r = ef2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            zh7 zh7Var = currentMessagesGroup.m;
                            boolean z5 = zh7Var.o;
                            if (z4 != z5) {
                                zh7Var.n = z5 ? 1.0f : f;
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
                        eg2Var.J3(ff2Var.o, ff2Var.p, ff2Var.q, ff2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((a4 = eg2Var.getMessageObject().a4())) {
                        ff2Var.v = eg2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ff2Var.u = eg2Var.getBackgroundDrawableTop() - rect.top;
                        if (eg2Var.g7 == transitionParams.F0) {
                            ff2Var.s = eg2Var.getBackgroundDrawableLeft() - rect.left;
                            ff2Var.t = eg2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (a4) {
                            ff2Var.s = eg2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            ff2Var.t = eg2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        ff2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ff2Var.s;
                        transitionParams.i0 = -ff2Var.t;
                        transitionParams.k0 = -ff2Var.u;
                        transitionParams.j0 = -ff2Var.v;
                        uo9Var.setClipChildren(false);
                        uo9Var.invalidate();
                    } else {
                        ff2Var.v = eg2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ff2Var.u = eg2Var.getBackgroundDrawableTop() - rect.top;
                        if (eg2Var.g7 == transitionParams.F0) {
                        }
                        ff2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ff2Var.s;
                        transitionParams.i0 = -ff2Var.t;
                        transitionParams.k0 = -ff2Var.u;
                        transitionParams.j0 = -ff2Var.v;
                        uo9Var.setClipChildren(false);
                        uo9Var.invalidate();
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
                    uo9 uo9Var2 = (uo9) view.getParent();
                    zh7 zh7Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < uo9Var2.getChildCount()) {
                        View childAt = uo9Var2.getChildAt(i15);
                        if (childAt instanceof eg2) {
                            eg2 eg2Var3 = (eg2) childAt;
                            if (eg2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !eg2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = eg2Var3.getBackgroundDrawableLeft() + eg2Var3.getLeft();
                                ai7Var = currentMessagesGroup;
                                int backgroundDrawableRight = eg2Var3.getBackgroundDrawableRight() + eg2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = eg2Var3.getBackgroundDrawableTop() + eg2Var3.getPaddingTop() + eg2Var3.getTop();
                                int backgroundDrawableBottom = eg2Var3.getBackgroundDrawableBottom() + eg2Var3.getPaddingTop() + eg2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (eg2Var3.getTransitionParams().w0 || zh7Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = ai7Var;
                            }
                        }
                        ai7Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = ai7Var;
                    }
                    zh7Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        ff2Var.j = false;
                        zh7Var2.j = false;
                    } else {
                        int i20 = (-i16) + zh7Var2.b;
                        ff2Var.f = i20;
                        int i21 = (-i17) + zh7Var2.d;
                        ff2Var.g = i21;
                        int i22 = (-i18) + zh7Var2.a;
                        ff2Var.h = i22;
                        int i23 = (-i19) + zh7Var2.c;
                        ff2Var.i = i23;
                        ff2Var.j = true;
                        zh7Var2.j = true;
                        zh7Var2.f = i20;
                        zh7Var2.h = i21;
                        zh7Var2.e = i22;
                        zh7Var2.g = i23;
                        zh7Var2.n = zh7Var2.o ? 1.0f : f;
                        uo9Var2.setClipChildren(false);
                        uo9Var2.invalidate();
                    }
                    zh7Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(eg2Var.getMessageObject().i1());
            HashMap hashMap = this.H;
            ai7 ai7Var2 = (ai7) hashMap.get(valueOf);
            if (ai7Var2 != null) {
                zh7 zh7Var3 = ai7Var2.m;
                hashMap.remove(Integer.valueOf(eg2Var.getMessageObject().i1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = eg2Var.getBackgroundDrawableLeft() + eg2Var.getLeft();
                    int backgroundDrawableRight2 = eg2Var.getBackgroundDrawableRight() + eg2Var.getLeft();
                    int backgroundDrawableTop2 = eg2Var.getBackgroundDrawableTop() + eg2Var.getPaddingTop() + eg2Var.getTop();
                    int backgroundDrawableBottom2 = eg2Var.getBackgroundDrawableBottom() + eg2Var.getPaddingTop() + eg2Var.getTop();
                    ff2Var.w = true;
                    transitionParams.x0 = true;
                    ff2Var.s = backgroundDrawableLeft2 - zh7Var3.a;
                    ff2Var.t = backgroundDrawableRight2 - zh7Var3.c;
                    ff2Var.u = backgroundDrawableTop2 - zh7Var3.b;
                    ff2Var.v = backgroundDrawableBottom2 - zh7Var3.d;
                    ff2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - eg2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-ff2Var.t) - eg2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-ff2Var.u) - eg2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-ff2Var.v) - eg2Var.getTranslationY());
                    transitionParams.D0 = true;
                    uo9Var.setClipChildren(false);
                    uo9Var.invalidate();
                } else {
                    zh7Var3.i = true;
                }
            }
            xh7 xh7Var = eg2Var.O;
            if (transitionParams.z0 != (eg2Var.I6 || eg2Var.M || (xh7Var != null && (xh7Var.l & 8) == 0 && eg2Var.N.i))) {
                z = true;
                ff2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            ff2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.N1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !ff2Var.n && !ff2Var.w && !ff2Var.j && !ff2Var.k && !ff2Var.l && !a) {
                v(vp9Var);
                return false;
            }
        } else if (fo1Var2 != null) {
            eo1 transitionParams2 = fo1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean z7 = transitionParams2.a && transitionParams2.d.d0.a();
            ff2Var.m = z7;
            if (z7) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !z7) {
                v(vp9Var);
                return false;
            }
        } else if (view2 instanceof dt0) {
            ((dt0) view2).setAnimating(true);
        } else if (view2 instanceof pwc) {
            ((pwc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(vp9Var);
            return false;
        }
        this.r.add(ff2Var);
        F();
        return true;
    }

    @Override // th3, n5b
    public final void s(vp9 vp9Var, gi9 gi9Var) {
        if (g41.a) {
            tk4.b("animate remove");
        }
        super.s(vp9Var, gi9Var);
        View view = vp9Var.a;
        if (gi9Var != null) {
            int i = gi9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - gi9Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof eg2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            eg2 eg2Var = (eg2) view;
            if (left != 0) {
                eg2Var.setAnimationOffsetX(-left);
            }
            if (gi9Var instanceof ef2) {
                ef2 ef2Var = (ef2) gi9Var;
                eg2Var.J3(ef2Var.e, ef2Var.f, ef2Var.g, ef2Var.h);
            }
        }
    }
}
