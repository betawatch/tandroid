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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class qc2 extends zd3 {
    public static final k63 V = new k63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final cw1 F;
    public final mc9 G;
    public boolean N;
    public pd9 O;
    public ob2 P;
    public boolean Q;
    public final stb R;
    public do1 T;
    public mm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public qc2(cw1 cw1Var, mc9 mc9Var, stb stbVar) {
        this.R = stbVar;
        this.F = cw1Var;
        this.G = mc9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override // zd3
    public final void B(xd3 xd3Var) {
        qc2 qc2Var;
        xd3 xd3Var2;
        pd9 pd9Var = xd3Var.a;
        View view = pd9Var == null ? null : pd9Var.a;
        pd9 pd9Var2 = xd3Var.b;
        View view2 = pd9Var2 != null ? pd9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(xd3Var.a);
            duration.translationX(xd3Var.e - xd3Var.c);
            duration.translationY(xd3Var.f - xd3Var.d);
            qc2Var = this;
            xd3Var2 = xd3Var;
            duration.alpha(0.0f).setListener(new nc2(qc2Var, xd3Var2, duration, view, (byte) 0)).start();
        } else {
            qc2Var = this;
            xd3Var2 = xd3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(xd3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new nc2(qc2Var, xd3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // zd3
    public final void C(pd9 pd9Var, yd3 yd3Var) {
        S(pd9Var, yd3Var, false);
    }

    @Override // zd3
    public final boolean J(xd3 xd3Var, pd9 pd9Var) {
        ftb ftbVar;
        if (e21.a) {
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
        if (xd3Var.b == pd9Var) {
            xd3Var.b = null;
        } else {
            if (xd3Var.a != pd9Var) {
                return false;
            }
            xd3Var.a = null;
        }
        W(view);
        d(pd9Var);
        return true;
    }

    @Override // zd3
    public final long L() {
        return 0L;
    }

    @Override // zd3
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
    public final void S(final pd9 pd9Var, yd3 yd3Var, boolean z) {
        pd9 pd9Var2;
        td2 td2Var;
        int i;
        md2 md2Var;
        boolean z2;
        float f;
        boolean z3;
        final pc2 pc2Var;
        final md2 md2Var2;
        td2 td2Var2;
        final byte b;
        final td2 td2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = yd3Var.c;
        int i3 = yd3Var.e;
        View view = pd9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(pd9Var);
        final pc2 pc2Var2 = (pc2) yd3Var;
        if (this.F != null) {
            if (view instanceof cr0) {
                cr0 cr0Var = (cr0) view;
                float translationY = cr0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new mc2(this, cr0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof ghc) {
                ghc ghcVar = (ghc) view;
                float translationY2 = ghcVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new mc2(this, ghcVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            pd9Var2 = pd9Var;
            if (z) {
                k63 k63Var = this.o;
                if (k63Var != null) {
                    animatorSet.setInterpolator(k63Var);
                }
            } else {
                animatorSet.setInterpolator(k63.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new gr1(this, pd9Var2, i4, view));
            animatorSet.start();
            this.J.put(pd9Var2, animatorSet);
        }
        if (view instanceof md2) {
            final md2 md2Var3 = (md2) view;
            final td2 transitionParams = md2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(md2Var3, md2Var3.Bd, 0.0f));
            if (pc2Var2.n) {
                md2Var3.x3(pc2Var2.o, pc2Var2.p, pc2Var2.q, pc2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = md2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : md2Var3.getCurrentMessagesGroup().m.n;
                final float f22 = md2Var3.getCurrentMessagesGroup() == null ? md2Var3.f2() : md2Var3.getCurrentMessagesGroup().c;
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
                        iArr[i5] = md2Var3.getPhotoImage().X0[i5];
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
                        td2 td2Var4 = transitionParams;
                        float f5 = (td2Var4.n0 * floatValue) + f4;
                        float f6 = (td2Var4.o0 * floatValue) + (pc2Var3.p * f3);
                        float f7 = (td2Var4.p0 * floatValue) + (pc2Var3.q * f3);
                        float f8 = (td2Var4.q0 * floatValue) + (pc2Var3.r * f3);
                        boolean z5 = z4;
                        md2 md2Var4 = md2Var3;
                        if (z5) {
                            float f9 = (f22 * floatValue) + (f2 * f3);
                            td2Var4.v0 = f9;
                            if (md2Var4.getCurrentMessagesGroup() != null) {
                                md2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (td2Var4.C0) {
                            ImageReceiver photoImage = md2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = td2Var4.B0;
                            photoImage.r0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        md2Var4.x3(f5, f6, f7, f8);
                        pd9Var.a.invalidate();
                    }
                };
                td2Var = transitionParams;
                md2Var = md2Var3;
                pd9Var2 = pd9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                td2Var = transitionParams;
                i = 2;
                md2Var = md2Var3;
                pd9Var2 = pd9Var;
                z2 = false;
            }
            if (pc2Var2.v == 0 && pc2Var2.t == 0 && pc2Var2.u == 0 && pc2Var2.s == 0) {
                f = 0.0f;
                td2Var.l0 = 0.0f;
                td2Var.m0 = 0.0f;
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
                boolean z5 = pc2Var2.l;
                int i7 = pc2Var2.s;
                if (z5) {
                    td2Var.l0 = -i7;
                    td2Var.m0 = -pc2Var2.t;
                } else {
                    td2Var.l0 = (-i7) - md2Var.getAnimationOffsetX();
                    td2Var.m0 = (-pc2Var2.t) - md2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new vk(pc2Var2, td2Var, md2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            p87 currentMessagesGroup = md2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                pc2Var2.j = z3;
            }
            if (pc2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                td2 td2Var4 = td2Var;
                final o87 o87Var = currentMessagesGroup.m;
                final mc9 mc9Var2 = (mc9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                td2Var2 = td2Var4;
                final float f4 = f;
                pc2Var = pc2Var2;
                md2Var2 = md2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        pc2 pc2Var3 = pc2Var;
                        o87 o87Var2 = o87.this;
                        o87Var2.f = pc2Var3.f * floatValue;
                        o87Var2.h = pc2Var3.g * floatValue;
                        o87Var2.e = pc2Var3.h * floatValue;
                        o87Var2.g = pc2Var3.i * floatValue;
                        if (z6) {
                            o87Var2.n = en4.z(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        mc9 mc9Var3 = mc9Var2;
                        if (mc9Var3 != null) {
                            mc9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new a91((Object) o87Var, (byte) 23));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                pc2Var = pc2Var2;
                md2Var2 = md2Var;
                td2Var2 = td2Var;
                b = 0;
            }
            if (pc2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                td2Var3 = td2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ic2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        md2 md2Var4 = md2Var2;
                        td2 td2Var5 = td2Var3;
                        switch (b4) {
                            case 0:
                                td2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                md2Var4.invalidate();
                                break;
                            default:
                                td2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                md2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                td2Var3 = td2Var2;
            }
            if (pc2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                td2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ic2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        md2 md2Var4 = md2Var2;
                        td2 td2Var5 = td2Var3;
                        switch (b4) {
                            case 0:
                                td2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                md2Var4.invalidate();
                                break;
                            default:
                                td2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                md2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            pd9Var2 = pd9Var;
            if (view instanceof fm1) {
                fm1 fm1Var = (fm1) view;
                em1 transitionParams2 = fm1Var.getTransitionParams();
                if (pc2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new tk(transitionParams2, fm1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new gr1(this, pd9Var2, i4, view));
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

    public final void U(p87 p87Var) {
        if (p87Var == null) {
            return;
        }
        ArrayList arrayList = p87Var.d;
        o87 o87Var = p87Var.m;
        if (arrayList.size() == 0) {
            o87Var.i = true;
            return;
        }
        if (o87Var.b == 0 && o87Var.d == 0 && o87Var.a == 0 && o87Var.c == 0) {
            mc9 mc9Var = this.G;
            int childCount = mc9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = mc9Var.getChildAt(i);
                if (childAt instanceof md2) {
                    md2 md2Var = (md2) childAt;
                    u87 messageObject = md2Var.getMessageObject();
                    if (md2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        o87Var.b = md2Var.getBackgroundDrawableTop() + md2Var.getPaddingTop() + md2Var.getTop();
                        o87Var.d = md2Var.getBackgroundDrawableBottom() + md2Var.getPaddingTop() + md2Var.getTop();
                        o87Var.a = md2Var.getBackgroundDrawableLeft() + md2Var.getLeft();
                        o87Var.c = md2Var.getBackgroundDrawableRight() + md2Var.getLeft();
                        o87Var.o = md2Var.f2();
                        o87Var.k = md2Var.L2();
                        o87Var.l = md2Var.K2();
                        o87Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(p87Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof cr0;
        mc9 mc9Var = this.G;
        if (z) {
            int measuredHeight = (mc9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((cr0) view).setAnimating(false);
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
        if (view instanceof md2) {
            md2 md2Var = (md2) view;
            md2Var.getTransitionParams().e();
            md2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof fm1)) {
                view.setTranslationX(0.0f);
                return;
            }
            em1 transitionParams = ((fm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void X(do1 do1Var, mm1 mm1Var) {
        this.T = do1Var;
        this.U = mm1Var;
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

    @Override // zd3, xc9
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

    @Override // zd3, xc9
    public void g() {
        if (e21.a) {
            ve4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p87) obj).m.p = false;
        }
        arrayList.clear();
        T();
        ob2 ob2Var = this.P;
        if (ob2Var != null) {
            ob2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            yd3 yd3Var = (yd3) arrayList2.get(size2);
            W(yd3Var.a.a);
            v(yd3Var.a);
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
            I((xd3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    yd3 yd3Var2 = (yd3) arrayList7.get(size7);
                    W(yd3Var2.a.a);
                    v(yd3Var2.a);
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
                    I((xd3) arrayList11.get(size11));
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
        if (!(view instanceof md2)) {
            return l;
        }
        oc2 oc2Var = new oc2((byte) 4);
        oc2Var.b = l.b;
        oc2Var.c = l.c;
        td2 transitionParams = ((md2) view).getTransitionParams();
        oc2Var.e = transitionParams.b;
        oc2Var.f = transitionParams.c;
        oc2Var.g = transitionParams.d;
        oc2Var.h = transitionParams.e;
        return oc2Var;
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
    @Override // zd3, xc9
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
        mm1 mm1Var;
        int i5;
        p87 currentMessagesGroup;
        boolean z8;
        boolean z9;
        ArrayList arrayList5;
        boolean z10;
        u87 messageObject;
        do1 do1Var;
        int i6;
        int i7;
        boolean z11;
        cw1 cw1Var;
        Runnable runnable;
        ua7 ua7Var;
        int i8;
        qc2 qc2Var = this;
        ArrayList arrayList6 = qc2Var.p;
        boolean isEmpty = arrayList6.isEmpty();
        ArrayList arrayList7 = qc2Var.r;
        boolean isEmpty2 = arrayList7.isEmpty();
        ArrayList arrayList8 = qc2Var.s;
        boolean isEmpty3 = arrayList8.isEmpty();
        ArrayList arrayList9 = qc2Var.q;
        boolean isEmpty4 = arrayList9.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z12 = qc2Var.N;
        mc9 mc9Var = qc2Var.G;
        byte b = 1;
        if (z12) {
            z = false;
            for (0; i8 < arrayList9.size(); i8 + 1) {
                if (qc2Var.Q) {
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
        qc2Var.V();
        ArrayList arrayList10 = qc2Var.y;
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
                    if (view instanceof md2) {
                        md2 md2Var = (md2) view;
                        i6 = (md2Var.getCurrentPosition() != null && (md2Var.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                    }
                    i9 += ((pd9) arrayList9.get(i6)).a.getHeight();
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList6.get(i10);
                    i10++;
                    qc2Var.D((pd9) obj);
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
                        yd3 yd3Var = (yd3) obj2;
                        qc2Var.S(yd3Var.a, yd3Var, false);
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
                        md2 md2Var2 = view3 instanceof md2 ? (md2) view3 : null;
                        if (md2Var2 == null || !md2Var2.getTransitionParams().y0) {
                            view3.setAlpha(f);
                        }
                        cw1 cw1Var2 = qc2Var.F;
                        if (cw1Var2 != null) {
                            ArrayList arrayList13 = cw1Var2.K4;
                            if (md2Var2 != null && arrayList13.contains(md2Var2.getMessageObject())) {
                                arrayList13.remove(md2Var2.getMessageObject());
                                os1 os1Var = cw1Var2.a0;
                                if (os1Var.g0 == null || !((ua7Var = os1Var.M0) == null || ua7Var.u0)) {
                                    i7 = size4;
                                } else {
                                    i7 = size4;
                                    if (System.currentTimeMillis() - os1Var.N0 > 300) {
                                        z11 = true;
                                        os1Var.N0 = -1L;
                                        if (z11) {
                                            if (u87.R4(md2Var2.getMessageObject().k)) {
                                                if (Math.abs(view2.getTranslationY()) < view2.getMeasuredHeight() * 3.0f) {
                                                    new cuc(md2Var2, cw1Var2.a0, qc2Var.G, cw1Var2.la, qc2Var.R).f.start();
                                                }
                                            } else if (mka.o() != 0 && Math.abs(view2.getTranslationY()) < mc9Var.getMeasuredHeight()) {
                                                cw1Var = cw1Var2;
                                                ValueAnimator valueAnimator = new irb(md2Var2, cw1Var2, qc2Var.G, cw1Var2.la, qc2Var.R).d;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                                os1 os1Var2 = cw1Var.a0;
                                                runnable = os1Var2.g0;
                                                if (runnable != null) {
                                                    pl.r(runnable);
                                                    os1Var2.h0 = true;
                                                    os1Var2.g0.run();
                                                    os1Var2.g0 = null;
                                                }
                                            }
                                            cw1Var = cw1Var2;
                                            os1 os1Var22 = cw1Var.a0;
                                            runnable = os1Var22.g0;
                                            if (runnable != null) {
                                            }
                                        }
                                        animate.translationY(0.0f).setDuration(250L).setInterpolator(qc2Var.o).setListener(new c22(qc2Var, pd9Var, view2, animate, (byte) 1)).start();
                                        i9 = i9;
                                        i12 = i13;
                                        f = 1.0f;
                                    }
                                }
                                z11 = false;
                                os1Var.N0 = -1L;
                                if (z11) {
                                }
                                animate.translationY(0.0f).setDuration(250L).setInterpolator(qc2Var.o).setListener(new c22(qc2Var, pd9Var, view2, animate, (byte) 1)).start();
                                i9 = i9;
                                i12 = i13;
                                f = 1.0f;
                            }
                        }
                        i7 = size4;
                        animate.translationY(0.0f).setDuration(250L).setInterpolator(qc2Var.o).setListener(new c22(qc2Var, pd9Var, view2, animate, (byte) 1)).start();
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
                boolean z13 = (qc2Var.U == null || (do1Var = qc2Var.T) == null || !((Boolean) do1Var.run()).booleanValue()) ? false : true;
                ArrayList arrayList14 = qc2Var.K;
                ArrayList arrayList15 = qc2Var.A;
                ArrayList arrayList16 = qc2Var.S;
                if (z13) {
                    LongSparseArray longSparseArray = null;
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        pd9 pd9Var2 = (pd9) arrayList6.get(i14);
                        if (arrayList16.contains(pd9Var2)) {
                            z8 = isEmpty10;
                            View view4 = pd9Var2.a;
                            z9 = isEmpty11;
                            if ((view4 instanceof md2) && ((md2) view4).getCurrentMessagesGroup() != null && (messageObject = ((md2) pd9Var2.a).getMessageObject()) != null && messageObject.d1() != 0) {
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
                                if (!(view5 instanceof md2) || (currentMessagesGroup = ((md2) view5).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                    if (e21.a) {
                                        ve4.b("animate remove group impl with thanos");
                                    }
                                    arrayList15.addAll(arrayList19);
                                    ftb ftbVar = (ftb) qc2Var.U.run();
                                    for (int i16 = 0; i16 < arrayList19.size(); i16++) {
                                    }
                                    ArrayList arrayList20 = new ArrayList();
                                    i5 = i15;
                                    for (int i17 = 0; i17 < arrayList19.size(); i17++) {
                                        arrayList20.add(((pd9) arrayList19.get(i17)).a);
                                    }
                                    ko1 ko1Var = new ko1((Object) qc2Var, (Object) arrayList20, (Object) arrayList19, (byte) 19);
                                    dtb dtbVar = ftbVar.a;
                                    if (dtbVar != null) {
                                        dtbVar.d(arrayList20, ko1Var);
                                        Choreographer.getInstance().postFrameCallback(ftbVar.b);
                                    } else {
                                        ftbVar.c.add(new etb(arrayList20, ko1Var));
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
                            hashMap = qc2Var.J;
                            if (i < size) {
                                break;
                            }
                            Object obj3 = arrayList6.get(i);
                            int i18 = i + 1;
                            pd9 pd9Var3 = (pd9) obj3;
                            boolean z15 = arrayList16.remove(pd9Var3) && z4;
                            if (e21.a) {
                                arrayList2 = arrayList6;
                                i3 = size;
                                ve4.b("animate remove impl ".concat(z15 ? " with thanos" : ""));
                            } else {
                                arrayList2 = arrayList6;
                                i3 = size;
                            }
                            View view6 = pd9Var3.a;
                            arrayList15.add(pd9Var3);
                            if (!z15 || (mm1Var = qc2Var.U) == null) {
                                i4 = i18;
                                z7 = z4;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 0.0f);
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                ofFloat.setDuration(qc2Var.d);
                                ofFloat.addListener(new lc2(qc2Var, view6, pd9Var3));
                                hashMap.put(pd9Var3, ofFloat);
                                ofFloat.start();
                            } else {
                                ftb ftbVar2 = (ftb) mm1Var.run();
                                i4 = i18;
                                ko1 ko1Var2 = new ko1((Object) qc2Var, (Object) view6, (Object) pd9Var3, (byte) 20);
                                dtb dtbVar2 = ftbVar2.a;
                                if (dtbVar2 != null) {
                                    dtbVar2.b(1.0f, view6, ko1Var2);
                                    Choreographer.getInstance().postFrameCallback(ftbVar2.b);
                                } else {
                                    ftbVar2.c.add(new etb(view6, ko1Var2));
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
                            qc2Var.u.add(arrayList21);
                            arrayList7.clear();
                            p6 p6Var = new p6(qc2Var, arrayList21, z14, b);
                            if (!qc2Var.C || isEmpty9) {
                                p6Var.run();
                            } else {
                                View view7 = ((yd3) arrayList21.get(0)).a.a;
                                WeakHashMap weakHashMap = knc.a;
                                view7.postOnAnimationDelayed(p6Var, 0L);
                            }
                        }
                        if (!z3) {
                            ArrayList arrayList22 = new ArrayList();
                            arrayList22.addAll(arrayList8);
                            qc2Var.v.add(arrayList22);
                            arrayList8.clear();
                            cxd cxdVar = new cxd((Object) qc2Var, (Object) arrayList22, false, (byte) 4);
                            if (!qc2Var.C || isEmpty9) {
                                cxdVar.run();
                            } else {
                                View view8 = ((xd3) arrayList22.get(0)).a.a;
                                WeakHashMap weakHashMap2 = knc.a;
                                view8.postOnAnimationDelayed(cxdVar, 0L);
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
                                if (e21.a) {
                                    ve4.b("animate add impl");
                                }
                                View view9 = pd9Var4.a;
                                ArrayList arrayList24 = arrayList;
                                arrayList24.add(pd9Var4);
                                if (pd9Var4 == qc2Var.O) {
                                    view9.setAlpha(1.0f);
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                if (view9 instanceof md2) {
                                    md2 md2Var3 = (md2) view9;
                                    if (md2Var3.getAnimationOffsetX() != 0.0f) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(md2Var3, md2Var3.Bd, md2Var3.getAnimationOffsetX(), 0.0f));
                                    }
                                    md2Var3.setPivotX(((md2Var3.getBackgroundDrawableRight() - md2Var3.getBackgroundDrawableLeft()) / 2.0f) + md2Var3.getBackgroundDrawableLeft());
                                    view9.animate().translationY(0.0f).setDuration(qc2Var.c).start();
                                } else {
                                    view9.animate().translationX(0.0f).translationY(0.0f).setDuration(qc2Var.c).start();
                                }
                                long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view9.getBottom() / mc9Var.getMeasuredHeight()))) * 100.0f);
                                if (!(view9 instanceof md2)) {
                                    i2 = size5;
                                } else if (pd9Var4 == qc2Var.O) {
                                    ob2 ob2Var = qc2Var.P;
                                    if (ob2Var != null) {
                                        ob2Var.h.setAlpha(0.0f);
                                    }
                                    mc9Var.setClipChildren(false);
                                    final md2 md2Var4 = (md2) view9;
                                    View view10 = (View) qc2Var.P.getParent();
                                    float x = view10.getX() + qc2Var.P.getX() + qc2Var.P.h.getX();
                                    float y = view10.getY() + qc2Var.P.getY() + qc2Var.P.h.getY();
                                    float x2 = md2Var4.getX() + mc9Var.getX() + md2Var4.getPhotoImage().L0;
                                    float y2 = md2Var4.getY() + mc9Var.getY() + md2Var4.getPhotoImage().M0;
                                    final float width = qc2Var.P.h.getWidth();
                                    final float height = qc2Var.P.h.getHeight();
                                    final float f2 = md2Var4.getPhotoImage().N0;
                                    final float f3 = md2Var4.getPhotoImage().O0;
                                    final float f4 = x - x2;
                                    final float f5 = y - y2;
                                    final float f6 = md2Var4.getPhotoImage().L0;
                                    final float f7 = md2Var4.getPhotoImage().M0;
                                    md2Var4.getTransitionParams().g0 = true;
                                    md2Var4.getTransitionParams().K1 = true;
                                    md2Var4.getPhotoImage().i0(f6 + f4, f6 + f5, width, height);
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jc2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            md2 md2Var5 = md2.this;
                                            md2Var5.getTransitionParams().L1 = floatValue;
                                            if (md2Var5.getTransitionParams().L1 > 1.0f) {
                                                md2Var5.getTransitionParams().L1 = 1.0f;
                                            }
                                            float f8 = 1.0f - floatValue;
                                            md2Var5.getPhotoImage().i0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                            md2Var5.invalidate();
                                        }
                                    });
                                    i2 = size5;
                                    qc2Var = this;
                                    ofFloat2.addListener(new kc2(qc2Var, md2Var4, f6, f7, f2, f3));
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
                                    if (pd9Var4 != qc2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new lc2(qc2Var, pd9Var4, view9));
                                    hashMap.put(pd9Var4, animatorSet);
                                    animatorSet.start();
                                    i19 = i20;
                                    arrayList = arrayList24;
                                } else {
                                    i2 = size5;
                                    p87 currentMessagesGroup2 = ((md2) view9).getCurrentMessagesGroup();
                                    if (currentMessagesGroup2 != null) {
                                        Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                        HashMap hashMap2 = qc2Var.M;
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
                                if (pd9Var4 != qc2Var.O) {
                                }
                                animatorSet.addListener(new lc2(qc2Var, pd9Var4, view9));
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
                    hashMap = qc2Var.J;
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
        ofFloat3.addUpdateListener(new ht1(qc2Var, (byte) 8));
        ofFloat3.setDuration(qc2Var.d + 250);
        ofFloat3.start();
    }

    @Override // zd3, sra
    public final void p(pd9 pd9Var) {
        R(pd9Var);
        View view = pd9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof md2) {
            ((md2) view).getTransitionParams().i = true;
        }
        this.q.add(pd9Var);
    }

    @Override // zd3, sra
    public final boolean q(pd9 pd9Var, pd9 pd9Var2, w59 w59Var, int i, int i2, int i3, int i4) {
        if (pd9Var == pd9Var2) {
            return r(pd9Var, w59Var, i, i2, i3, i4);
        }
        View view = pd9Var.a;
        float animationOffsetX = view instanceof md2 ? ((md2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(pd9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof md2) {
            ((md2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = pd9Var2.a;
        R(pd9Var2);
        if (view2 instanceof md2) {
            ((md2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new xd3(pd9Var, pd9Var2, i, i2, i3, i4));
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
    @Override // zd3, sra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(pd9 pd9Var, w59 w59Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        md2 md2Var;
        fm1 fm1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        p87 p87Var;
        int i7;
        boolean P3;
        View view2 = pd9Var.a;
        if (view2 instanceof md2) {
            md2 md2Var2 = (md2) view2;
            translationX = i + ((int) md2Var2.getAnimationOffsetX());
            i5 = md2Var2.getTransitionParams().t2 != md2Var2.getTopMediaOffset() ? (md2Var2.getTransitionParams().t2 - md2Var2.getTopMediaOffset()) + i2 : i2;
            md2Var = md2Var2;
            fm1Var = null;
        } else if (view2 instanceof fm1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            fm1Var = (fm1) view2;
            md2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            md2Var = null;
            fm1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (md2Var != null) {
            float f7 = md2Var.getPhotoImage().L0;
            float f8 = md2Var.getPhotoImage().M0;
            float f9 = md2Var.getPhotoImage().N0;
            float f10 = md2Var.getPhotoImage().O0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = md2Var.getPhotoImage().X0[i9];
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
        fm1 fm1Var2 = fm1Var;
        pc2 pc2Var = new pc2(pd9Var, i8, translationY, i3, i4);
        if (md2Var != null) {
            td2 transitionParams = md2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            p87 currentMessagesGroup = md2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                md2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = w59Var instanceof oc2;
            mc9 mc9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = md2Var.getPhotoImage();
                view = view2;
                oc2 oc2Var = (oc2) w59Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || oc2Var.h == f || oc2Var.g == f) ? false : true;
                pc2Var.n = z3;
                if (z3) {
                    mc9Var.setClipChildren(false);
                    mc9Var.invalidate();
                    transitionParams.g0 = true;
                    if (md2Var.getMessageObject().h4()) {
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
                            o87 o87Var = currentMessagesGroup.m;
                            boolean z5 = o87Var.o;
                            if (z4 != z5) {
                                o87Var.n = z5 ? 1.0f : f;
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
                        md2Var.x3(pc2Var.o, pc2Var.p, pc2Var.q, pc2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((P3 = md2Var.getMessageObject().P3())) {
                        pc2Var.v = md2Var.getBackgroundDrawableBottom() - rect.bottom;
                        pc2Var.u = md2Var.getBackgroundDrawableTop() - rect.top;
                        if (md2Var.b7 == transitionParams.F0) {
                            pc2Var.s = md2Var.getBackgroundDrawableLeft() - rect.left;
                            pc2Var.t = md2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (P3) {
                            pc2Var.s = md2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            pc2Var.t = md2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        pc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -pc2Var.s;
                        transitionParams.i0 = -pc2Var.t;
                        transitionParams.k0 = -pc2Var.u;
                        transitionParams.j0 = -pc2Var.v;
                        mc9Var.setClipChildren(false);
                        mc9Var.invalidate();
                    } else {
                        pc2Var.v = md2Var.getBackgroundDrawableBottom() - rect.bottom;
                        pc2Var.u = md2Var.getBackgroundDrawableTop() - rect.top;
                        if (md2Var.b7 == transitionParams.F0) {
                        }
                        pc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -pc2Var.s;
                        transitionParams.i0 = -pc2Var.t;
                        transitionParams.k0 = -pc2Var.u;
                        transitionParams.j0 = -pc2Var.v;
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
                    o87 o87Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < mc9Var2.getChildCount()) {
                        View childAt = mc9Var2.getChildAt(i15);
                        if (childAt instanceof md2) {
                            md2 md2Var3 = (md2) childAt;
                            if (md2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !md2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = md2Var3.getBackgroundDrawableLeft() + md2Var3.getLeft();
                                p87Var = currentMessagesGroup;
                                int backgroundDrawableRight = md2Var3.getBackgroundDrawableRight() + md2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = md2Var3.getBackgroundDrawableTop() + md2Var3.getPaddingTop() + md2Var3.getTop();
                                int backgroundDrawableBottom = md2Var3.getBackgroundDrawableBottom() + md2Var3.getPaddingTop() + md2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (md2Var3.getTransitionParams().w0 || o87Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = p87Var;
                            }
                        }
                        p87Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = p87Var;
                    }
                    o87Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        pc2Var.j = false;
                        o87Var2.j = false;
                    } else {
                        int i20 = (-i16) + o87Var2.b;
                        pc2Var.f = i20;
                        int i21 = (-i17) + o87Var2.d;
                        pc2Var.g = i21;
                        int i22 = (-i18) + o87Var2.a;
                        pc2Var.h = i22;
                        int i23 = (-i19) + o87Var2.c;
                        pc2Var.i = i23;
                        pc2Var.j = true;
                        o87Var2.j = true;
                        o87Var2.f = i20;
                        o87Var2.h = i21;
                        o87Var2.e = i22;
                        o87Var2.g = i23;
                        o87Var2.n = o87Var2.o ? 1.0f : f;
                        mc9Var2.setClipChildren(false);
                        mc9Var2.invalidate();
                    }
                    o87Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(md2Var.getMessageObject().f1());
            HashMap hashMap = this.H;
            p87 p87Var2 = (p87) hashMap.get(valueOf);
            if (p87Var2 != null) {
                o87 o87Var3 = p87Var2.m;
                hashMap.remove(Integer.valueOf(md2Var.getMessageObject().f1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = md2Var.getBackgroundDrawableLeft() + md2Var.getLeft();
                    int backgroundDrawableRight2 = md2Var.getBackgroundDrawableRight() + md2Var.getLeft();
                    int backgroundDrawableTop2 = md2Var.getBackgroundDrawableTop() + md2Var.getPaddingTop() + md2Var.getTop();
                    int backgroundDrawableBottom2 = md2Var.getBackgroundDrawableBottom() + md2Var.getPaddingTop() + md2Var.getTop();
                    pc2Var.w = true;
                    transitionParams.x0 = true;
                    pc2Var.s = backgroundDrawableLeft2 - o87Var3.a;
                    pc2Var.t = backgroundDrawableRight2 - o87Var3.c;
                    pc2Var.u = backgroundDrawableTop2 - o87Var3.b;
                    pc2Var.v = backgroundDrawableBottom2 - o87Var3.d;
                    pc2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - md2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-pc2Var.t) - md2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-pc2Var.u) - md2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-pc2Var.v) - md2Var.getTranslationY());
                    transitionParams.D0 = true;
                    mc9Var.setClipChildren(false);
                    mc9Var.invalidate();
                } else {
                    o87Var3.i = true;
                }
            }
            m87 m87Var = md2Var.M;
            if (transitionParams.z0 != (md2Var.F6 || md2Var.K || (m87Var != null && (m87Var.l & 8) == 0 && md2Var.L.i))) {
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
                transitionParams.L1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !pc2Var.n && !pc2Var.w && !pc2Var.j && !pc2Var.k && !pc2Var.l && !a) {
                v(pd9Var);
                return false;
            }
        } else if (fm1Var2 != null) {
            em1 transitionParams2 = fm1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean a2 = !transitionParams2.a ? false : transitionParams2.d.F0.a();
            pc2Var.m = a2;
            if (a2) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !a2) {
                v(pd9Var);
                return false;
            }
        } else if (view2 instanceof cr0) {
            ((cr0) view2).setAnimating(true);
        } else if (view2 instanceof ghc) {
            ((ghc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(pd9Var);
            return false;
        }
        this.r.add(pc2Var);
        F();
        return true;
    }

    @Override // zd3, sra
    public final void s(pd9 pd9Var, w59 w59Var) {
        if (e21.a) {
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
            if (!(view instanceof md2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            md2 md2Var = (md2) view;
            if (left != 0) {
                md2Var.setAnimationOffsetX(-left);
            }
            if (w59Var instanceof oc2) {
                oc2 oc2Var = (oc2) w59Var;
                md2Var.x3(oc2Var.e, oc2Var.f, oc2Var.g, oc2Var.h);
            }
        }
    }
}
