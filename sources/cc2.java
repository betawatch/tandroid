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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class cc2 extends fd3 {
    public static final q53 V = new q53(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final ov1 F;
    public final tb9 G;
    public boolean N;
    public yc9 O;
    public ab2 P;
    public boolean Q;
    public final ysb R;
    public kp1 T;
    public tl1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public cc2(ov1 ov1Var, tb9 tb9Var, ysb ysbVar) {
        this.R = ysbVar;
        this.F = ov1Var;
        this.G = tb9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override // fd3
    public final void B(dd3 dd3Var) {
        cc2 cc2Var;
        dd3 dd3Var2;
        yc9 yc9Var = dd3Var.a;
        View view = yc9Var == null ? null : yc9Var.a;
        yc9 yc9Var2 = dd3Var.b;
        View view2 = yc9Var2 != null ? yc9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(dd3Var.a);
            duration.translationX(dd3Var.e - dd3Var.c);
            duration.translationY(dd3Var.f - dd3Var.d);
            cc2Var = this;
            dd3Var2 = dd3Var;
            duration.alpha(0.0f).setListener(new zb2(cc2Var, dd3Var2, duration, view, (byte) 0)).start();
        } else {
            cc2Var = this;
            dd3Var2 = dd3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(dd3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new zb2(cc2Var, dd3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // fd3
    public final void C(yc9 yc9Var, ed3 ed3Var) {
        S(yc9Var, ed3Var, false);
    }

    @Override // fd3
    public final boolean J(dd3 dd3Var, yc9 yc9Var) {
        ksb ksbVar;
        if (r11.a) {
            ae4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(yc9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = yc9Var.a;
        if (this.K.contains(view) && (ksbVar = (ksb) this.U.run()) != null) {
            ksbVar.a(view);
        }
        if (dd3Var.b == yc9Var) {
            dd3Var.b = null;
        } else {
            if (dd3Var.a != yc9Var) {
                return false;
            }
            dd3Var.a = null;
        }
        W(view);
        d(yc9Var);
        return true;
    }

    @Override // fd3
    public final long L() {
        return 0L;
    }

    @Override // fd3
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
    public final void S(final yc9 yc9Var, ed3 ed3Var, boolean z) {
        yc9 yc9Var2;
        fd2 fd2Var;
        int i;
        yc2 yc2Var;
        boolean z2;
        float f;
        boolean z3;
        final bc2 bc2Var;
        final yc2 yc2Var2;
        fd2 fd2Var2;
        final byte b;
        final fd2 fd2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = ed3Var.c;
        int i3 = ed3Var.e;
        View view = yc9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(yc9Var);
        final bc2 bc2Var2 = (bc2) ed3Var;
        if (this.F != null) {
            if (view instanceof pq0) {
                pq0 pq0Var = (pq0) view;
                float translationY = pq0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new yb2(this, pq0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof jgc) {
                jgc jgcVar = (jgc) view;
                float translationY2 = jgcVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new yb2(this, jgcVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            yc9Var2 = yc9Var;
            if (z) {
                q53 q53Var = this.o;
                if (q53Var != null) {
                    animatorSet.setInterpolator(q53Var);
                }
            } else {
                animatorSet.setInterpolator(q53.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new sq1(this, yc9Var2, i4, view));
            animatorSet.start();
            this.J.put(yc9Var2, animatorSet);
        }
        if (view instanceof yc2) {
            final yc2 yc2Var3 = (yc2) view;
            final fd2 transitionParams = yc2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(yc2Var3, yc2Var3.yd, 0.0f));
            if (bc2Var2.n) {
                yc2Var3.x3(bc2Var2.o, bc2Var2.p, bc2Var2.q, bc2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = yc2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : yc2Var3.getCurrentMessagesGroup().m.n;
                final float f22 = yc2Var3.getCurrentMessagesGroup() == null ? yc2Var3.f2() : yc2Var3.getCurrentMessagesGroup().c;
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
                        iArr[i5] = yc2Var3.getPhotoImage().X0[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: sb2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        bc2 bc2Var3 = bc2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = bc2Var3.o * f3;
                        fd2 fd2Var4 = transitionParams;
                        float f5 = (fd2Var4.n0 * floatValue) + f4;
                        float f6 = (fd2Var4.o0 * floatValue) + (bc2Var3.p * f3);
                        float f7 = (fd2Var4.p0 * floatValue) + (bc2Var3.q * f3);
                        float f8 = (fd2Var4.q0 * floatValue) + (bc2Var3.r * f3);
                        boolean z5 = z4;
                        yc2 yc2Var4 = yc2Var3;
                        if (z5) {
                            float f9 = (f22 * floatValue) + (f2 * f3);
                            fd2Var4.v0 = f9;
                            if (yc2Var4.getCurrentMessagesGroup() != null) {
                                yc2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (fd2Var4.C0) {
                            ImageReceiver photoImage = yc2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = fd2Var4.B0;
                            photoImage.r0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        yc2Var4.x3(f5, f6, f7, f8);
                        yc9Var.a.invalidate();
                    }
                };
                fd2Var = transitionParams;
                yc2Var = yc2Var3;
                yc9Var2 = yc9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                fd2Var = transitionParams;
                i = 2;
                yc2Var = yc2Var3;
                yc9Var2 = yc9Var;
                z2 = false;
            }
            if (bc2Var2.v == 0 && bc2Var2.t == 0 && bc2Var2.u == 0 && bc2Var2.s == 0) {
                f = 0.0f;
                fd2Var.l0 = 0.0f;
                fd2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                tb9 tb9Var = this.G;
                tb9Var.setClipChildren(z2);
                tb9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = bc2Var2.l;
                int i7 = bc2Var2.s;
                if (z5) {
                    fd2Var.l0 = -i7;
                    fd2Var.m0 = -bc2Var2.t;
                } else {
                    fd2Var.l0 = (-i7) - yc2Var.getAnimationOffsetX();
                    fd2Var.m0 = (-bc2Var2.t) - yc2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new mk(bc2Var2, fd2Var, yc2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            v77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                bc2Var2.j = z3;
            }
            if (bc2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                fd2 fd2Var4 = fd2Var;
                final u77 u77Var = currentMessagesGroup.m;
                final tb9 tb9Var2 = (tb9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                fd2Var2 = fd2Var4;
                final float f4 = f;
                bc2Var = bc2Var2;
                yc2Var2 = yc2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tb2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        bc2 bc2Var3 = bc2Var;
                        u77 u77Var2 = u77.this;
                        u77Var2.f = bc2Var3.f * floatValue;
                        u77Var2.h = bc2Var3.g * floatValue;
                        u77Var2.e = bc2Var3.h * floatValue;
                        u77Var2.g = bc2Var3.i * floatValue;
                        if (z6) {
                            u77Var2.n = of4.A(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        tb9 tb9Var3 = tb9Var2;
                        if (tb9Var3 != null) {
                            tb9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new n81((Object) u77Var, (byte) 23));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                bc2Var = bc2Var2;
                yc2Var2 = yc2Var;
                fd2Var2 = fd2Var;
                b = 0;
            }
            if (bc2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                fd2Var3 = fd2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ub2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        yc2 yc2Var4 = yc2Var2;
                        fd2 fd2Var5 = fd2Var3;
                        switch (b4) {
                            case 0:
                                fd2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                yc2Var4.invalidate();
                                break;
                            default:
                                fd2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                yc2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                fd2Var3 = fd2Var2;
            }
            if (bc2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                fd2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ub2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        yc2 yc2Var4 = yc2Var2;
                        fd2 fd2Var5 = fd2Var3;
                        switch (b4) {
                            case 0:
                                fd2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                yc2Var4.invalidate();
                                break;
                            default:
                                fd2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                yc2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            yc9Var2 = yc9Var;
            if (view instanceof rl1) {
                rl1 rl1Var = (rl1) view;
                ql1 transitionParams2 = rl1Var.getTransitionParams();
                if (bc2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new kk(transitionParams2, rl1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new sq1(this, yc9Var2, i4, view));
        animatorSet.start();
        this.J.put(yc9Var2, animatorSet);
    }

    public final void T() {
        ksb ksbVar;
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
        if (this.K.isEmpty() || (ksbVar = (ksb) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = ksbVar.c;
        if (ksbVar.e) {
            return;
        }
        ksbVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            jsb jsbVar = (jsb) obj2;
            Runnable runnable = jsbVar.d;
            if (runnable != null) {
                ksb.b(runnable);
                jsbVar.d = null;
            }
        }
        arrayList2.clear();
        isb isbVar = ksbVar.a;
        if (isbVar != null) {
            isbVar.g();
        }
        Runnable runnable2 = ksbVar.d;
        if (runnable2 != null) {
            ksbVar.d = null;
            ksb.b(runnable2);
        }
    }

    public final void U(v77 v77Var) {
        if (v77Var == null) {
            return;
        }
        ArrayList arrayList = v77Var.d;
        u77 u77Var = v77Var.m;
        if (arrayList.size() == 0) {
            u77Var.i = true;
            return;
        }
        if (u77Var.b == 0 && u77Var.d == 0 && u77Var.a == 0 && u77Var.c == 0) {
            tb9 tb9Var = this.G;
            int childCount = tb9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = tb9Var.getChildAt(i);
                if (childAt instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt;
                    a87 messageObject = yc2Var.getMessageObject();
                    if (yc2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        u77Var.b = yc2Var.getBackgroundDrawableTop() + yc2Var.getPaddingTop() + yc2Var.getTop();
                        u77Var.d = yc2Var.getBackgroundDrawableBottom() + yc2Var.getPaddingTop() + yc2Var.getTop();
                        u77Var.a = yc2Var.getBackgroundDrawableLeft() + yc2Var.getLeft();
                        u77Var.c = yc2Var.getBackgroundDrawableRight() + yc2Var.getLeft();
                        u77Var.o = yc2Var.f2();
                        u77Var.k = yc2Var.L2();
                        u77Var.l = yc2Var.K2();
                        u77Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(v77Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof pq0;
        tb9 tb9Var = this.G;
        if (z) {
            int measuredHeight = (tb9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((pq0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof jgc) {
            int measuredHeight2 = (tb9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((jgc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            yc2Var.getTransitionParams().e();
            yc2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof rl1)) {
                view.setTranslationX(0.0f);
                return;
            }
            ql1 transitionParams = ((rl1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void X(kp1 kp1Var, tl1 tl1Var) {
        this.T = kp1Var;
        this.U = tl1Var;
    }

    public final boolean Y(View view) {
        yc9 U;
        if (this.N || (U = this.G.U(view)) == null) {
            return false;
        }
        return this.q.contains(U) || this.y.contains(U);
    }

    public final boolean Z(View view) {
        yc9 U = this.G.U(view);
        if (U != null) {
            return this.p.contains(U) || this.A.contains(U);
        }
        return false;
    }

    @Override // bra, gc9
    public final boolean a(yc9 yc9Var, c59 c59Var, c59 c59Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(yc9Var, c59Var, c59Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((yc9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((yc9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((yc9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override // fd3, gc9
    public final void f(yc9 yc9Var) {
        ksb ksbVar;
        Animator animator = (Animator) this.J.remove(yc9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = yc9Var.a;
        if (this.K.contains(view) && (ksbVar = (ksb) this.U.run()) != null) {
            ksbVar.a(view);
        }
        super.f(yc9Var);
        W(view);
    }

    @Override // fd3, gc9
    public void g() {
        if (r11.a) {
            ae4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((v77) obj).m.p = false;
        }
        arrayList.clear();
        T();
        ab2 ab2Var = this.P;
        if (ab2Var != null) {
            ab2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ed3 ed3Var = (ed3) arrayList2.get(size2);
            W(ed3Var.a.a);
            v(ed3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            yc9 yc9Var = (yc9) arrayList3.get(size3);
            W(yc9Var.a);
            d(yc9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            yc9 yc9Var2 = (yc9) arrayList4.get(size4);
            W(yc9Var2.a);
            u(yc9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((dd3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    ed3 ed3Var2 = (ed3) arrayList7.get(size7);
                    W(ed3Var2.a.a);
                    v(ed3Var2.a);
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
                    yc9 yc9Var3 = (yc9) arrayList9.get(size9);
                    W(yc9Var3.a);
                    u(yc9Var3);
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
                    I((dd3) arrayList11.get(size11));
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

    @Override // gc9
    public final long i() {
        return 250L;
    }

    @Override // gc9
    public final long j() {
        return 250L;
    }

    @Override // gc9
    public final c59 l(vc9 vc9Var, yc9 yc9Var, int i, List list) {
        c59 l = super.l(vc9Var, yc9Var, i, list);
        View view = yc9Var.a;
        if (!(view instanceof yc2)) {
            return l;
        }
        ac2 ac2Var = new ac2((byte) 4);
        ac2Var.b = l.b;
        ac2Var.c = l.c;
        fd2 transitionParams = ((yc2) view).getTransitionParams();
        ac2Var.e = transitionParams.b;
        ac2Var.f = transitionParams.c;
        ac2Var.g = transitionParams.d;
        ac2Var.h = transitionParams.e;
        return ac2Var;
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
    @Override // fd3, gc9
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
        tl1 tl1Var;
        int i5;
        v77 currentMessagesGroup;
        boolean z8;
        boolean z9;
        ArrayList arrayList5;
        boolean z10;
        a87 messageObject;
        kp1 kp1Var;
        int i6;
        int i7;
        boolean z11;
        ov1 ov1Var;
        Runnable runnable;
        aa7 aa7Var;
        int i8;
        cc2 cc2Var = this;
        ArrayList arrayList6 = cc2Var.p;
        boolean isEmpty = arrayList6.isEmpty();
        ArrayList arrayList7 = cc2Var.r;
        boolean isEmpty2 = arrayList7.isEmpty();
        ArrayList arrayList8 = cc2Var.s;
        boolean isEmpty3 = arrayList8.isEmpty();
        ArrayList arrayList9 = cc2Var.q;
        boolean isEmpty4 = arrayList9.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z12 = cc2Var.N;
        tb9 tb9Var = cc2Var.G;
        byte b = 1;
        if (z12) {
            z = false;
            for (0; i8 < arrayList9.size(); i8 + 1) {
                if (cc2Var.Q) {
                    i8 = ((yc9) arrayList9.get(i8)).c() != (tb9Var.getAdapter() == null ? 0 : tb9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((yc9) arrayList9.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        cc2Var.V();
        ArrayList arrayList10 = cc2Var.y;
        float f = 1.0f;
        if (z) {
            boolean isEmpty5 = arrayList6.isEmpty();
            boolean isEmpty6 = arrayList7.isEmpty();
            boolean isEmpty7 = arrayList8.isEmpty();
            boolean isEmpty8 = arrayList9.isEmpty();
            if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                int i9 = 0;
                for (0; i6 < arrayList9.size(); i6 + 1) {
                    View view = ((yc9) arrayList9.get(i6)).a;
                    if (view instanceof yc2) {
                        yc2 yc2Var = (yc2) view;
                        i6 = (yc2Var.getCurrentPosition() != null && (yc2Var.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                    }
                    i9 += ((yc9) arrayList9.get(i6)).a.getHeight();
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList6.get(i10);
                    i10++;
                    cc2Var.D((yc9) obj);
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
                        ed3 ed3Var = (ed3) obj2;
                        cc2Var.S(ed3Var.a, ed3Var, false);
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
                        yc9 yc9Var = (yc9) arrayList12.get(i12);
                        View view2 = yc9Var.a;
                        ViewPropertyAnimator animate = view2.animate();
                        arrayList10.add(yc9Var);
                        view2.setTranslationY(i9);
                        View view3 = yc9Var.a;
                        view3.setScaleX(f);
                        view3.setScaleY(f);
                        yc2 yc2Var2 = view3 instanceof yc2 ? (yc2) view3 : null;
                        if (yc2Var2 == null || !yc2Var2.getTransitionParams().y0) {
                            view3.setAlpha(f);
                        }
                        ov1 ov1Var2 = cc2Var.F;
                        if (ov1Var2 != null) {
                            ArrayList arrayList13 = ov1Var2.K4;
                            if (yc2Var2 != null && arrayList13.contains(yc2Var2.getMessageObject())) {
                                arrayList13.remove(yc2Var2.getMessageObject());
                                as1 as1Var = ov1Var2.a0;
                                if (as1Var.g0 == null || !((aa7Var = as1Var.M0) == null || aa7Var.u0)) {
                                    i7 = size4;
                                } else {
                                    i7 = size4;
                                    if (System.currentTimeMillis() - as1Var.N0 > 300) {
                                        z11 = true;
                                        as1Var.N0 = -1L;
                                        if (z11) {
                                            if (a87.Q4(yc2Var2.getMessageObject().k)) {
                                                if (Math.abs(view2.getTranslationY()) < view2.getMeasuredHeight() * 3.0f) {
                                                    new ftc(yc2Var2, ov1Var2.a0, cc2Var.G, ov1Var2.la, cc2Var.R).f.start();
                                                }
                                            } else if (vja.o() != 0 && Math.abs(view2.getTranslationY()) < tb9Var.getMeasuredHeight()) {
                                                ov1Var = ov1Var2;
                                                ValueAnimator valueAnimator = new nqb(yc2Var2, ov1Var2, cc2Var.G, ov1Var2.la, cc2Var.R).d;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                                as1 as1Var2 = ov1Var.a0;
                                                runnable = as1Var2.g0;
                                                if (runnable != null) {
                                                    gl.r(runnable);
                                                    as1Var2.h0 = true;
                                                    as1Var2.g0.run();
                                                    as1Var2.g0 = null;
                                                }
                                            }
                                            ov1Var = ov1Var2;
                                            as1 as1Var22 = ov1Var.a0;
                                            runnable = as1Var22.g0;
                                            if (runnable != null) {
                                            }
                                        }
                                        animate.translationY(0.0f).setDuration(250L).setInterpolator(cc2Var.o).setListener(new o12(cc2Var, yc9Var, view2, animate, (byte) 1)).start();
                                        i9 = i9;
                                        i12 = i13;
                                        f = 1.0f;
                                    }
                                }
                                z11 = false;
                                as1Var.N0 = -1L;
                                if (z11) {
                                }
                                animate.translationY(0.0f).setDuration(250L).setInterpolator(cc2Var.o).setListener(new o12(cc2Var, yc9Var, view2, animate, (byte) 1)).start();
                                i9 = i9;
                                i12 = i13;
                                f = 1.0f;
                            }
                        }
                        i7 = size4;
                        animate.translationY(0.0f).setDuration(250L).setInterpolator(cc2Var.o).setListener(new o12(cc2Var, yc9Var, view2, animate, (byte) 1)).start();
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
                boolean z13 = (cc2Var.U == null || (kp1Var = cc2Var.T) == null || !((Boolean) kp1Var.run()).booleanValue()) ? false : true;
                ArrayList arrayList14 = cc2Var.K;
                ArrayList arrayList15 = cc2Var.A;
                ArrayList arrayList16 = cc2Var.S;
                if (z13) {
                    LongSparseArray longSparseArray = null;
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        yc9 yc9Var2 = (yc9) arrayList6.get(i14);
                        if (arrayList16.contains(yc9Var2)) {
                            z8 = isEmpty10;
                            View view4 = yc9Var2.a;
                            z9 = isEmpty11;
                            if ((view4 instanceof yc2) && ((yc2) view4).getCurrentMessagesGroup() != null && (messageObject = ((yc2) yc9Var2.a).getMessageObject()) != null && messageObject.c1() != 0) {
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
                                arrayList16.remove(yc9Var2);
                                arrayList6.remove(i14);
                                i14--;
                                arrayList17.add(yc9Var2);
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
                                View view5 = ((yc9) arrayList19.get(0)).a;
                                if (!(view5 instanceof yc2) || (currentMessagesGroup = ((yc2) view5).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                    if (r11.a) {
                                        ae4.b("animate remove group impl with thanos");
                                    }
                                    arrayList15.addAll(arrayList19);
                                    ksb ksbVar = (ksb) cc2Var.U.run();
                                    for (int i16 = 0; i16 < arrayList19.size(); i16++) {
                                    }
                                    ArrayList arrayList20 = new ArrayList();
                                    i5 = i15;
                                    for (int i17 = 0; i17 < arrayList19.size(); i17++) {
                                        arrayList20.add(((yc9) arrayList19.get(i17)).a);
                                    }
                                    co1 co1Var = new co1(cc2Var, arrayList20, arrayList19, (byte) 19);
                                    isb isbVar = ksbVar.a;
                                    if (isbVar != null) {
                                        isbVar.d(arrayList20, co1Var);
                                        Choreographer.getInstance().postFrameCallback(ksbVar.b);
                                    } else {
                                        ksbVar.c.add(new jsb(arrayList20, co1Var));
                                    }
                                    arrayList14.add((View) arrayList20.get(0));
                                    tb9Var.G0();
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
                            hashMap = cc2Var.J;
                            if (i < size) {
                                break;
                            }
                            Object obj3 = arrayList6.get(i);
                            int i18 = i + 1;
                            yc9 yc9Var3 = (yc9) obj3;
                            boolean z15 = arrayList16.remove(yc9Var3) && z4;
                            if (r11.a) {
                                arrayList2 = arrayList6;
                                i3 = size;
                                ae4.b("animate remove impl ".concat(z15 ? " with thanos" : ""));
                            } else {
                                arrayList2 = arrayList6;
                                i3 = size;
                            }
                            View view6 = yc9Var3.a;
                            arrayList15.add(yc9Var3);
                            if (!z15 || (tl1Var = cc2Var.U) == null) {
                                i4 = i18;
                                z7 = z4;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 0.0f);
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                ofFloat.setDuration(cc2Var.d);
                                ofFloat.addListener(new xb2(cc2Var, view6, yc9Var3));
                                hashMap.put(yc9Var3, ofFloat);
                                ofFloat.start();
                            } else {
                                ksb ksbVar2 = (ksb) tl1Var.run();
                                i4 = i18;
                                co1 co1Var2 = new co1(cc2Var, view6, yc9Var3, (byte) 20);
                                isb isbVar2 = ksbVar2.a;
                                if (isbVar2 != null) {
                                    isbVar2.b(1.0f, view6, co1Var2);
                                    Choreographer.getInstance().postFrameCallback(ksbVar2.b);
                                } else {
                                    ksbVar2.c.add(new jsb(view6, co1Var2));
                                }
                                arrayList14.add(view6);
                                z7 = z4;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                            }
                            tb9Var.G0();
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
                            cc2Var.u.add(arrayList21);
                            arrayList7.clear();
                            p6 p6Var = new p6(cc2Var, arrayList21, z14, b);
                            if (!cc2Var.C || isEmpty9) {
                                p6Var.run();
                            } else {
                                View view7 = ((ed3) arrayList21.get(0)).a.a;
                                WeakHashMap weakHashMap = lmc.a;
                                view7.postOnAnimationDelayed(p6Var, 0L);
                            }
                        }
                        if (!z3) {
                            ArrayList arrayList22 = new ArrayList();
                            arrayList22.addAll(arrayList8);
                            cc2Var.v.add(arrayList22);
                            arrayList8.clear();
                            dwd dwdVar = new dwd((Object) cc2Var, (Object) arrayList22, false, (byte) 4);
                            if (!cc2Var.C || isEmpty9) {
                                dwdVar.run();
                            } else {
                                View view8 = ((dd3) arrayList22.get(0)).a.a;
                                WeakHashMap weakHashMap2 = lmc.a;
                                view8.postOnAnimationDelayed(dwdVar, 0L);
                            }
                        }
                        if (!isEmpty12) {
                            ArrayList arrayList23 = new ArrayList();
                            arrayList23.addAll(arrayList9);
                            arrayList9.clear();
                            Collections.sort(arrayList23, new sa((byte) 23));
                            int i19 = 0;
                            for (int size5 = arrayList23.size(); i19 < size5; size5 = i2) {
                                int i20 = i19 + 1;
                                yc9 yc9Var4 = (yc9) arrayList23.get(i19);
                                if (r11.a) {
                                    ae4.b("animate add impl");
                                }
                                View view9 = yc9Var4.a;
                                ArrayList arrayList24 = arrayList;
                                arrayList24.add(yc9Var4);
                                if (yc9Var4 == cc2Var.O) {
                                    view9.setAlpha(1.0f);
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                if (view9 instanceof yc2) {
                                    yc2 yc2Var3 = (yc2) view9;
                                    if (yc2Var3.getAnimationOffsetX() != 0.0f) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(yc2Var3, yc2Var3.yd, yc2Var3.getAnimationOffsetX(), 0.0f));
                                    }
                                    yc2Var3.setPivotX(((yc2Var3.getBackgroundDrawableRight() - yc2Var3.getBackgroundDrawableLeft()) / 2.0f) + yc2Var3.getBackgroundDrawableLeft());
                                    view9.animate().translationY(0.0f).setDuration(cc2Var.c).start();
                                } else {
                                    view9.animate().translationX(0.0f).translationY(0.0f).setDuration(cc2Var.c).start();
                                }
                                long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view9.getBottom() / tb9Var.getMeasuredHeight()))) * 100.0f);
                                if (!(view9 instanceof yc2)) {
                                    i2 = size5;
                                } else if (yc9Var4 == cc2Var.O) {
                                    ab2 ab2Var = cc2Var.P;
                                    if (ab2Var != null) {
                                        ab2Var.h.setAlpha(0.0f);
                                    }
                                    tb9Var.setClipChildren(false);
                                    final yc2 yc2Var4 = (yc2) view9;
                                    View view10 = (View) cc2Var.P.getParent();
                                    float x = view10.getX() + cc2Var.P.getX() + cc2Var.P.h.getX();
                                    float y = view10.getY() + cc2Var.P.getY() + cc2Var.P.h.getY();
                                    float x2 = yc2Var4.getX() + tb9Var.getX() + yc2Var4.getPhotoImage().L0;
                                    float y2 = yc2Var4.getY() + tb9Var.getY() + yc2Var4.getPhotoImage().M0;
                                    final float width = cc2Var.P.h.getWidth();
                                    final float height = cc2Var.P.h.getHeight();
                                    final float f2 = yc2Var4.getPhotoImage().N0;
                                    final float f3 = yc2Var4.getPhotoImage().O0;
                                    final float f4 = x - x2;
                                    final float f5 = y - y2;
                                    final float f6 = yc2Var4.getPhotoImage().L0;
                                    final float f7 = yc2Var4.getPhotoImage().M0;
                                    yc2Var4.getTransitionParams().g0 = true;
                                    yc2Var4.getTransitionParams().K1 = true;
                                    yc2Var4.getPhotoImage().i0(f6 + f4, f6 + f5, width, height);
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vb2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            yc2 yc2Var5 = yc2.this;
                                            yc2Var5.getTransitionParams().L1 = floatValue;
                                            if (yc2Var5.getTransitionParams().L1 > 1.0f) {
                                                yc2Var5.getTransitionParams().L1 = 1.0f;
                                            }
                                            float f8 = 1.0f - floatValue;
                                            yc2Var5.getPhotoImage().i0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                            yc2Var5.invalidate();
                                        }
                                    });
                                    i2 = size5;
                                    cc2Var = this;
                                    ofFloat2.addListener(new wb2(cc2Var, yc2Var4, f6, f7, f2, f3));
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
                                    if (yc9Var4 != cc2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new xb2(cc2Var, yc9Var4, view9));
                                    hashMap.put(yc9Var4, animatorSet);
                                    animatorSet.start();
                                    i19 = i20;
                                    arrayList = arrayList24;
                                } else {
                                    i2 = size5;
                                    v77 currentMessagesGroup2 = ((yc2) view9).getCurrentMessagesGroup();
                                    if (currentMessagesGroup2 != null) {
                                        Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                        HashMap hashMap2 = cc2Var.M;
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
                                if (yc9Var4 != cc2Var.O) {
                                }
                                animatorSet.addListener(new xb2(cc2Var, yc9Var4, view9));
                                hashMap.put(yc9Var4, animatorSet);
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
                    hashMap = cc2Var.J;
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
        ofFloat3.addUpdateListener(new ts1(cc2Var, (byte) 8));
        ofFloat3.setDuration(cc2Var.d + 250);
        ofFloat3.start();
    }

    @Override // fd3, bra
    public final void p(yc9 yc9Var) {
        R(yc9Var);
        View view = yc9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof yc2) {
            ((yc2) view).getTransitionParams().i = true;
        }
        this.q.add(yc9Var);
    }

    @Override // fd3, bra
    public final boolean q(yc9 yc9Var, yc9 yc9Var2, c59 c59Var, int i, int i2, int i3, int i4) {
        if (yc9Var == yc9Var2) {
            return r(yc9Var, c59Var, i, i2, i3, i4);
        }
        View view = yc9Var.a;
        float animationOffsetX = view instanceof yc2 ? ((yc2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(yc9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof yc2) {
            ((yc2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = yc9Var2.a;
        R(yc9Var2);
        if (view2 instanceof yc2) {
            ((yc2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new dd3(yc9Var, yc9Var2, i, i2, i3, i4));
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
    @Override // fd3, bra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(yc9 yc9Var, c59 c59Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        yc2 yc2Var;
        rl1 rl1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        v77 v77Var;
        int i7;
        boolean O3;
        View view2 = yc9Var.a;
        if (view2 instanceof yc2) {
            yc2 yc2Var2 = (yc2) view2;
            translationX = i + ((int) yc2Var2.getAnimationOffsetX());
            i5 = yc2Var2.getTransitionParams().t2 != yc2Var2.getTopMediaOffset() ? (yc2Var2.getTransitionParams().t2 - yc2Var2.getTopMediaOffset()) + i2 : i2;
            yc2Var = yc2Var2;
            rl1Var = null;
        } else if (view2 instanceof rl1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            rl1Var = (rl1) view2;
            yc2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            yc2Var = null;
            rl1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (yc2Var != null) {
            float f7 = yc2Var.getPhotoImage().L0;
            float f8 = yc2Var.getPhotoImage().M0;
            float f9 = yc2Var.getPhotoImage().N0;
            float f10 = yc2Var.getPhotoImage().O0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = yc2Var.getPhotoImage().X0[i9];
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
        R(yc9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        rl1 rl1Var2 = rl1Var;
        bc2 bc2Var = new bc2(yc9Var, i8, translationY, i3, i4);
        if (yc2Var != null) {
            fd2 transitionParams = yc2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            v77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                yc2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = c59Var instanceof ac2;
            tb9 tb9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = yc2Var.getPhotoImage();
                view = view2;
                ac2 ac2Var = (ac2) c59Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || ac2Var.h == f || ac2Var.g == f) ? false : true;
                bc2Var.n = z3;
                if (z3) {
                    tb9Var.setClipChildren(false);
                    tb9Var.invalidate();
                    transitionParams.g0 = true;
                    if (yc2Var.getMessageObject().g4()) {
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
                    float f13 = ac2Var.e;
                    if (f12 == f13 && transitionParams.o0 == ac2Var.f && transitionParams.q0 == ac2Var.h && transitionParams.p0 == ac2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        bc2Var.n = false;
                    } else {
                        bc2Var.o = f13;
                        bc2Var.p = ac2Var.f;
                        bc2Var.q = ac2Var.g;
                        bc2Var.r = ac2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            u77 u77Var = currentMessagesGroup.m;
                            boolean z5 = u77Var.o;
                            if (z4 != z5) {
                                u77Var.n = z5 ? 1.0f : f;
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
                        yc2Var.x3(bc2Var.o, bc2Var.p, bc2Var.q, bc2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((O3 = yc2Var.getMessageObject().O3())) {
                        bc2Var.v = yc2Var.getBackgroundDrawableBottom() - rect.bottom;
                        bc2Var.u = yc2Var.getBackgroundDrawableTop() - rect.top;
                        if (yc2Var.Y6 == transitionParams.F0) {
                            bc2Var.s = yc2Var.getBackgroundDrawableLeft() - rect.left;
                            bc2Var.t = yc2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (O3) {
                            bc2Var.s = yc2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            bc2Var.t = yc2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        bc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -bc2Var.s;
                        transitionParams.i0 = -bc2Var.t;
                        transitionParams.k0 = -bc2Var.u;
                        transitionParams.j0 = -bc2Var.v;
                        tb9Var.setClipChildren(false);
                        tb9Var.invalidate();
                    } else {
                        bc2Var.v = yc2Var.getBackgroundDrawableBottom() - rect.bottom;
                        bc2Var.u = yc2Var.getBackgroundDrawableTop() - rect.top;
                        if (yc2Var.Y6 == transitionParams.F0) {
                        }
                        bc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -bc2Var.s;
                        transitionParams.i0 = -bc2Var.t;
                        transitionParams.k0 = -bc2Var.u;
                        transitionParams.j0 = -bc2Var.v;
                        tb9Var.setClipChildren(false);
                        tb9Var.invalidate();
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
                    tb9 tb9Var2 = (tb9) view.getParent();
                    u77 u77Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < tb9Var2.getChildCount()) {
                        View childAt = tb9Var2.getChildAt(i15);
                        if (childAt instanceof yc2) {
                            yc2 yc2Var3 = (yc2) childAt;
                            if (yc2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !yc2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = yc2Var3.getBackgroundDrawableLeft() + yc2Var3.getLeft();
                                v77Var = currentMessagesGroup;
                                int backgroundDrawableRight = yc2Var3.getBackgroundDrawableRight() + yc2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = yc2Var3.getBackgroundDrawableTop() + yc2Var3.getPaddingTop() + yc2Var3.getTop();
                                int backgroundDrawableBottom = yc2Var3.getBackgroundDrawableBottom() + yc2Var3.getPaddingTop() + yc2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (yc2Var3.getTransitionParams().w0 || u77Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = v77Var;
                            }
                        }
                        v77Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = v77Var;
                    }
                    u77Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        bc2Var.j = false;
                        u77Var2.j = false;
                    } else {
                        int i20 = (-i16) + u77Var2.b;
                        bc2Var.f = i20;
                        int i21 = (-i17) + u77Var2.d;
                        bc2Var.g = i21;
                        int i22 = (-i18) + u77Var2.a;
                        bc2Var.h = i22;
                        int i23 = (-i19) + u77Var2.c;
                        bc2Var.i = i23;
                        bc2Var.j = true;
                        u77Var2.j = true;
                        u77Var2.f = i20;
                        u77Var2.h = i21;
                        u77Var2.e = i22;
                        u77Var2.g = i23;
                        u77Var2.n = u77Var2.o ? 1.0f : f;
                        tb9Var2.setClipChildren(false);
                        tb9Var2.invalidate();
                    }
                    u77Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(yc2Var.getMessageObject().e1());
            HashMap hashMap = this.H;
            v77 v77Var2 = (v77) hashMap.get(valueOf);
            if (v77Var2 != null) {
                u77 u77Var3 = v77Var2.m;
                hashMap.remove(Integer.valueOf(yc2Var.getMessageObject().e1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = yc2Var.getBackgroundDrawableLeft() + yc2Var.getLeft();
                    int backgroundDrawableRight2 = yc2Var.getBackgroundDrawableRight() + yc2Var.getLeft();
                    int backgroundDrawableTop2 = yc2Var.getBackgroundDrawableTop() + yc2Var.getPaddingTop() + yc2Var.getTop();
                    int backgroundDrawableBottom2 = yc2Var.getBackgroundDrawableBottom() + yc2Var.getPaddingTop() + yc2Var.getTop();
                    bc2Var.w = true;
                    transitionParams.x0 = true;
                    bc2Var.s = backgroundDrawableLeft2 - u77Var3.a;
                    bc2Var.t = backgroundDrawableRight2 - u77Var3.c;
                    bc2Var.u = backgroundDrawableTop2 - u77Var3.b;
                    bc2Var.v = backgroundDrawableBottom2 - u77Var3.d;
                    bc2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - yc2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-bc2Var.t) - yc2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-bc2Var.u) - yc2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-bc2Var.v) - yc2Var.getTranslationY());
                    transitionParams.D0 = true;
                    tb9Var.setClipChildren(false);
                    tb9Var.invalidate();
                } else {
                    u77Var3.i = true;
                }
            }
            s77 s77Var = yc2Var.M;
            if (transitionParams.z0 != (yc2Var.C6 || yc2Var.K || (s77Var != null && (s77Var.l & 8) == 0 && yc2Var.L.i))) {
                z = true;
                bc2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            bc2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.L1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !bc2Var.n && !bc2Var.w && !bc2Var.j && !bc2Var.k && !bc2Var.l && !a) {
                v(yc9Var);
                return false;
            }
        } else if (rl1Var2 != null) {
            ql1 transitionParams2 = rl1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean a2 = !transitionParams2.a ? false : transitionParams2.d.F0.a();
            bc2Var.m = a2;
            if (a2) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !a2) {
                v(yc9Var);
                return false;
            }
        } else if (view2 instanceof pq0) {
            ((pq0) view2).setAnimating(true);
        } else if (view2 instanceof jgc) {
            ((jgc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(yc9Var);
            return false;
        }
        this.r.add(bc2Var);
        F();
        return true;
    }

    @Override // fd3, bra
    public final void s(yc9 yc9Var, c59 c59Var) {
        if (r11.a) {
            ae4.b("animate remove");
        }
        super.s(yc9Var, c59Var);
        View view = yc9Var.a;
        if (c59Var != null) {
            int i = c59Var.c;
            int top = view.getTop();
            int left = view.getLeft() - c59Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof yc2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            yc2 yc2Var = (yc2) view;
            if (left != 0) {
                yc2Var.setAnimationOffsetX(-left);
            }
            if (c59Var instanceof ac2) {
                ac2 ac2Var = (ac2) c59Var;
                yc2Var.x3(ac2Var.e, ac2Var.f, ac2Var.g, ac2Var.h);
            }
        }
    }
}
