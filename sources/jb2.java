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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class jb2 extends ad3 {
    public static final t43 V = new t43(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final wu1 F;
    public final rb9 G;
    public boolean N;
    public rc9 O;
    public la2 P;
    public boolean Q;
    public final wue R;
    public qn1 T;
    public dm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public jb2(wu1 wu1Var, rb9 rb9Var, wue wueVar) {
        this.R = wueVar;
        this.F = wu1Var;
        this.G = rb9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(rc9 rc9Var) {
        View view = rc9Var.a;
        if (!(view instanceof hc2)) {
            return false;
        }
        hc2 hc2Var = (hc2) view;
        return (hc2Var.getAdditionalPaddingHeight() <= 0 || hc2Var.getMessageObject() == null || hc2Var.getMessageObject().c4()) ? false : true;
    }

    @Override // ad3
    public final void B(yc3 yc3Var) {
        jb2 jb2Var;
        yc3 yc3Var2;
        rc9 rc9Var = yc3Var.a;
        View view = rc9Var == null ? null : rc9Var.a;
        rc9 rc9Var2 = yc3Var.b;
        View view2 = rc9Var2 != null ? rc9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(yc3Var.a);
            duration.translationX(yc3Var.e - yc3Var.c);
            duration.translationY(yc3Var.f - yc3Var.d);
            jb2Var = this;
            yc3Var2 = yc3Var;
            duration.alpha(0.0f).setListener(new gb2(jb2Var, yc3Var2, duration, view, (byte) 0)).start();
        } else {
            jb2Var = this;
            yc3Var2 = yc3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(yc3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new gb2(jb2Var, yc3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // ad3
    public final void C(rc9 rc9Var, zc3 zc3Var) {
        S(rc9Var, zc3Var, false);
    }

    @Override // ad3
    public final boolean J(yc3 yc3Var, rc9 rc9Var) {
        jue jueVar;
        if (n21.a) {
            qe4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(rc9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = rc9Var.a;
        if (this.K.contains(view) && (jueVar = (jue) this.U.run()) != null) {
            jueVar.a(view);
        }
        if (yc3Var.b == rc9Var) {
            yc3Var.b = null;
        } else {
            if (yc3Var.a != rc9Var) {
                return false;
            }
            yc3Var.a = null;
        }
        X(view);
        d(rc9Var);
        return true;
    }

    @Override // ad3
    public final long L() {
        return 0L;
    }

    @Override // ad3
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
    public final void S(final rc9 rc9Var, zc3 zc3Var, boolean z) {
        rc9 rc9Var2;
        nc2 nc2Var;
        int i;
        hc2 hc2Var;
        boolean z2;
        float f;
        boolean z3;
        final ib2 ib2Var;
        final hc2 hc2Var2;
        nc2 nc2Var2;
        final byte b;
        final nc2 nc2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = zc3Var.c;
        int i3 = zc3Var.e;
        View view = rc9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(rc9Var);
        final ib2 ib2Var2 = (ib2) zc3Var;
        if (this.F != null) {
            if (view instanceof sr0) {
                sr0 sr0Var = (sr0) view;
                float translationY = sr0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new fb2(this, sr0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof gif) {
                gif gifVar = (gif) view;
                float translationY2 = gifVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new fb2(this, gifVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            rc9Var2 = rc9Var;
            if (z) {
                t43 t43Var = this.o;
                if (t43Var != null) {
                    animatorSet.setInterpolator(t43Var);
                }
            } else {
                animatorSet.setInterpolator(t43.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new vq1(this, rc9Var2, i4, view));
            animatorSet.start();
            this.J.put(rc9Var2, animatorSet);
        }
        if (view instanceof hc2) {
            final hc2 hc2Var3 = (hc2) view;
            final nc2 transitionParams = hc2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(hc2Var3, hc2Var3.Ae, 0.0f));
            if (ib2Var2.n) {
                hc2Var3.M3(ib2Var2.o, ib2Var2.p, ib2Var2.q, ib2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = hc2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : hc2Var3.getCurrentMessagesGroup().m.n;
                final float o2 = hc2Var3.getCurrentMessagesGroup() == null ? hc2Var3.o2() : hc2Var3.getCurrentMessagesGroup().c;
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
                        iArr[i5] = hc2Var3.getPhotoImage().a1[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: za2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ib2 ib2Var3 = ib2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = ib2Var3.o * f3;
                        nc2 nc2Var4 = transitionParams;
                        float f5 = (nc2Var4.n0 * floatValue) + f4;
                        float f6 = (nc2Var4.o0 * floatValue) + (ib2Var3.p * f3);
                        float f7 = (nc2Var4.p0 * floatValue) + (ib2Var3.q * f3);
                        float f8 = (nc2Var4.q0 * floatValue) + (ib2Var3.r * f3);
                        boolean z5 = z4;
                        hc2 hc2Var4 = hc2Var3;
                        if (z5) {
                            float f9 = (o2 * floatValue) + (f2 * f3);
                            nc2Var4.v0 = f9;
                            if (hc2Var4.getCurrentMessagesGroup() != null) {
                                hc2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (nc2Var4.C0) {
                            ImageReceiver photoImage = hc2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = nc2Var4.B0;
                            photoImage.p0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        hc2Var4.M3(f5, f6, f7, f8);
                        rc9Var.a.invalidate();
                    }
                };
                nc2Var = transitionParams;
                hc2Var = hc2Var3;
                rc9Var2 = rc9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                nc2Var = transitionParams;
                i = 2;
                hc2Var = hc2Var3;
                rc9Var2 = rc9Var;
                z2 = false;
            }
            if (ib2Var2.v == 0 && ib2Var2.t == 0 && ib2Var2.u == 0 && ib2Var2.s == 0) {
                f = 0.0f;
                nc2Var.l0 = 0.0f;
                nc2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                rb9 rb9Var = this.G;
                rb9Var.setClipChildren(z2);
                rb9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = ib2Var2.l;
                int i7 = ib2Var2.s;
                if (z5) {
                    nc2Var.l0 = -i7;
                    nc2Var.m0 = -ib2Var2.t;
                } else {
                    nc2Var.l0 = (-i7) - hc2Var.getAnimationOffsetX();
                    nc2Var.m0 = (-ib2Var2.t) - hc2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new vl(ib2Var2, nc2Var, hc2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                ib2Var2.j = z3;
            }
            if (ib2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                nc2 nc2Var4 = nc2Var;
                final t77 t77Var = currentMessagesGroup.m;
                final rb9 rb9Var2 = (rb9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                nc2Var2 = nc2Var4;
                final float f4 = f;
                ib2Var = ib2Var2;
                hc2Var2 = hc2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ab2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ib2 ib2Var3 = ib2Var;
                        t77 t77Var2 = t77.this;
                        t77Var2.f = ib2Var3.f * floatValue;
                        t77Var2.h = ib2Var3.g * floatValue;
                        t77Var2.e = ib2Var3.h * floatValue;
                        t77Var2.g = ib2Var3.i * floatValue;
                        if (z6) {
                            t77Var2.n = of4.A(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        rb9 rb9Var3 = rb9Var2;
                        if (rb9Var3 != null) {
                            rb9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new hz0(t77Var, (byte) 25));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                ib2Var = ib2Var2;
                hc2Var2 = hc2Var;
                nc2Var2 = nc2Var;
                b = 0;
            }
            if (ib2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                nc2Var3 = nc2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bb2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        hc2 hc2Var4 = hc2Var2;
                        nc2 nc2Var5 = nc2Var3;
                        switch (b4) {
                            case 0:
                                nc2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                hc2Var4.invalidate();
                                break;
                            default:
                                nc2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                hc2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                nc2Var3 = nc2Var2;
            }
            if (ib2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                nc2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bb2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        hc2 hc2Var4 = hc2Var2;
                        nc2 nc2Var5 = nc2Var3;
                        switch (b4) {
                            case 0:
                                nc2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                hc2Var4.invalidate();
                                break;
                            default:
                                nc2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                hc2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            rc9Var2 = rc9Var;
            if (view instanceof wl1) {
                wl1 wl1Var = (wl1) view;
                vl1 transitionParams2 = wl1Var.getTransitionParams();
                if (ib2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new tl(transitionParams2, wl1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new vq1(this, rc9Var2, i4, view));
        animatorSet.start();
        this.J.put(rc9Var2, animatorSet);
    }

    public final void T() {
        jue jueVar;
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
        if (this.K.isEmpty() || (jueVar = (jue) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = jueVar.c;
        if (jueVar.e) {
            return;
        }
        jueVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            iue iueVar = (iue) obj2;
            Runnable runnable = iueVar.d;
            if (runnable != null) {
                jue.b(runnable);
                iueVar.d = null;
            }
        }
        arrayList2.clear();
        hue hueVar = jueVar.a;
        if (hueVar != null) {
            hueVar.g();
        }
        Runnable runnable2 = jueVar.d;
        if (runnable2 != null) {
            jueVar.d = null;
            jue.b(runnable2);
        }
    }

    public final void U(u77 u77Var) {
        if (u77Var == null) {
            return;
        }
        ArrayList arrayList = u77Var.d;
        t77 t77Var = u77Var.m;
        if (arrayList.size() == 0) {
            t77Var.i = true;
            return;
        }
        if (t77Var.b == 0 && t77Var.d == 0 && t77Var.a == 0 && t77Var.c == 0) {
            rb9 rb9Var = this.G;
            int childCount = rb9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = rb9Var.getChildAt(i);
                if (childAt instanceof hc2) {
                    hc2 hc2Var = (hc2) childAt;
                    z77 messageObject = hc2Var.getMessageObject();
                    if (hc2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        t77Var.b = hc2Var.getBackgroundDrawableTop() + hc2Var.getPaddingTop() + hc2Var.getTop();
                        t77Var.d = hc2Var.getBackgroundDrawableBottom() + hc2Var.getPaddingTop() + hc2Var.getTop();
                        t77Var.a = hc2Var.getBackgroundDrawableLeft() + hc2Var.getLeft();
                        t77Var.c = hc2Var.getBackgroundDrawableRight() + hc2Var.getLeft();
                        t77Var.o = hc2Var.o2();
                        t77Var.k = hc2Var.Y2();
                        t77Var.l = hc2Var.X2();
                        t77Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(u77Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof sr0;
        rb9 rb9Var = this.G;
        if (z) {
            int measuredHeight = (rb9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((sr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof gif) {
            int measuredHeight2 = (rb9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((gif) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            hc2Var.getTransitionParams().e();
            hc2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof wl1)) {
                view.setTranslationX(0.0f);
                return;
            }
            vl1 transitionParams = ((wl1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void Y(qn1 qn1Var, dm1 dm1Var) {
        this.T = qn1Var;
        this.U = dm1Var;
    }

    public final boolean Z(View view) {
        rc9 W;
        if (this.N || (W = this.G.W(view)) == null) {
            return false;
        }
        return this.q.contains(W) || this.y.contains(W);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005c A[LOOP:3: B:30:0x0056->B:32:0x005c, LOOP_END] */
    @Override // ipa, ac9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(rc9 rc9Var, n59 n59Var, n59 n59Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(rc9Var, n59Var, n59Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((rc9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (!V((rc9) arrayList.get(i3))) {
                    }
                }
                i = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    i += ((rc9) arrayList.get(i4)).a.getHeight();
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((rc9) arrayList.get(i5)).a.setTranslationY(i);
                }
            }
            i = 0;
            while (i5 < arrayList.size()) {
            }
        }
        return a;
    }

    public final boolean a0(View view) {
        rc9 W = this.G.W(view);
        if (W != null) {
            return this.p.contains(W) || this.A.contains(W);
        }
        return false;
    }

    @Override // ad3, ac9
    public final boolean c(rc9 rc9Var, List list) {
        return (rc9Var.a instanceof sr0) || super.c(rc9Var, list);
    }

    @Override // ad3, ac9
    public final void f(rc9 rc9Var) {
        jue jueVar;
        Animator animator = (Animator) this.J.remove(rc9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = rc9Var.a;
        if (this.K.contains(view) && (jueVar = (jue) this.U.run()) != null) {
            jueVar.a(view);
        }
        if (this.A.remove(rc9Var)) {
            view.setVisibility(0);
            d(rc9Var);
        }
        super.f(rc9Var);
        X(view);
    }

    @Override // ad3, ac9
    public void g() {
        if (n21.a) {
            qe4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((u77) obj).m.p = false;
        }
        arrayList.clear();
        T();
        la2 la2Var = this.P;
        if (la2Var != null) {
            la2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            zc3 zc3Var = (zc3) arrayList2.get(size2);
            X(zc3Var.a.a);
            v(zc3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            rc9 rc9Var = (rc9) arrayList3.get(size3);
            X(rc9Var.a);
            d(rc9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            rc9 rc9Var2 = (rc9) arrayList4.get(size4);
            X(rc9Var2.a);
            u(rc9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((yc3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    zc3 zc3Var2 = (zc3) arrayList7.get(size7);
                    X(zc3Var2.a.a);
                    v(zc3Var2.a);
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
                    rc9 rc9Var3 = (rc9) arrayList9.get(size9);
                    X(rc9Var3.a);
                    u(rc9Var3);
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
                    I((yc3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                rc9 rc9Var4 = (rc9) arrayList12.remove(size12);
                rc9Var4.a.setVisibility(0);
                X(rc9Var4.a);
                d(rc9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // ac9
    public final long i() {
        return 250L;
    }

    @Override // ac9
    public final long j() {
        return 250L;
    }

    @Override // ac9
    public final n59 l(oc9 oc9Var, rc9 rc9Var, int i, List list) {
        n59 l = super.l(oc9Var, rc9Var, i, list);
        View view = rc9Var.a;
        if (!(view instanceof hc2)) {
            return l;
        }
        hb2 hb2Var = new hb2((byte) 4);
        hb2Var.b = l.b;
        hb2Var.c = l.c;
        nc2 transitionParams = ((hc2) view).getTransitionParams();
        hb2Var.e = transitionParams.b;
        hb2Var.f = transitionParams.c;
        hb2Var.g = transitionParams.d;
        hb2Var.h = transitionParams.e;
        return hb2Var;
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
    @Override // ad3, ac9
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
        dm1 dm1Var;
        int i5;
        ArrayList arrayList6;
        u77 currentMessagesGroup;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList7;
        z77 messageObject;
        qn1 qn1Var;
        int i6;
        int i7;
        boolean z12;
        wu1 wu1Var;
        Runnable runnable;
        w97 w97Var;
        int i8;
        jb2 jb2Var = this;
        ArrayList arrayList8 = jb2Var.p;
        boolean isEmpty = arrayList8.isEmpty();
        ArrayList arrayList9 = jb2Var.r;
        boolean isEmpty2 = arrayList9.isEmpty();
        ArrayList arrayList10 = jb2Var.s;
        boolean isEmpty3 = arrayList10.isEmpty();
        ArrayList arrayList11 = jb2Var.q;
        boolean isEmpty4 = arrayList11.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z13 = jb2Var.N;
        rb9 rb9Var = jb2Var.G;
        if (z13) {
            z = false;
            for (0; i8 < arrayList11.size(); i8 + 1) {
                if (jb2Var.Q) {
                    i8 = ((rc9) arrayList11.get(i8)).c() != (rb9Var.getAdapter() == null ? 0 : rb9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((rc9) arrayList11.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
            for (int i9 = 0; i9 < arrayList11.size(); i9++) {
                if (!V((rc9) arrayList11.get(i9))) {
                }
            }
            jb2Var.W();
            ArrayList arrayList12 = jb2Var.y;
            float f = 1.0f;
            if (z) {
                boolean isEmpty5 = arrayList8.isEmpty();
                boolean isEmpty6 = arrayList9.isEmpty();
                boolean isEmpty7 = arrayList10.isEmpty();
                boolean isEmpty8 = arrayList11.isEmpty();
                if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                    boolean z14 = (jb2Var.U == null || (qn1Var = jb2Var.T) == null || !((Boolean) qn1Var.run()).booleanValue()) ? false : true;
                    ArrayList arrayList13 = jb2Var.K;
                    ArrayList arrayList14 = jb2Var.A;
                    ArrayList arrayList15 = arrayList13;
                    ArrayList arrayList16 = jb2Var.S;
                    if (z14) {
                        boolean z15 = true;
                        int i10 = 0;
                        LongSparseArray longSparseArray = null;
                        while (i10 < arrayList8.size()) {
                            rc9 rc9Var = (rc9) arrayList8.get(i10);
                            if (arrayList16.contains(rc9Var)) {
                                z9 = isEmpty6;
                                View view = rc9Var.a;
                                z10 = isEmpty7;
                                if ((view instanceof hc2) && ((hc2) view).getCurrentMessagesGroup() != null && (messageObject = ((hc2) rc9Var.a).getMessageObject()) != null && messageObject.h1() != 0) {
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
                                    arrayList16.remove(rc9Var);
                                    arrayList8.remove(i10);
                                    i10--;
                                    arrayList17.add(rc9Var);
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
                                    View view2 = ((rc9) arrayList19.get(0)).a;
                                    if (!(view2 instanceof hc2) || (currentMessagesGroup = ((hc2) view2).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                        if (n21.a) {
                                            qe4.b("animate remove group impl with thanos");
                                        }
                                        arrayList14.addAll(arrayList19);
                                        jue jueVar = (jue) jb2Var.U.run();
                                        for (int i12 = 0; i12 < arrayList19.size(); i12++) {
                                        }
                                        ArrayList arrayList20 = new ArrayList();
                                        i5 = i11;
                                        for (int i13 = 0; i13 < arrayList19.size(); i13++) {
                                            arrayList20.add(((rc9) arrayList19.get(i13)).a);
                                        }
                                        qo1 qo1Var = new qo1((Object) jb2Var, (Object) arrayList20, (Object) arrayList19, (byte) 18);
                                        hue hueVar = jueVar.a;
                                        if (hueVar != null) {
                                            hueVar.d(arrayList20, qo1Var);
                                            Choreographer.getInstance().postFrameCallback(jueVar.b);
                                        } else {
                                            jueVar.c.add(new iue(arrayList20, qo1Var));
                                        }
                                        arrayList6 = arrayList15;
                                        arrayList6.add((View) arrayList20.get(0));
                                        rb9Var.I0();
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
                                hashMap = jb2Var.J;
                                if (i < size) {
                                    break;
                                }
                                Object obj = arrayList8.get(i);
                                int i14 = i + 1;
                                rc9 rc9Var2 = (rc9) obj;
                                boolean z17 = (arrayList16.remove(rc9Var2) && z14) ? b : false;
                                if (n21.a) {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                    qe4.b("animate remove impl ".concat(z17 ? " with thanos" : ""));
                                } else {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                }
                                View view3 = rc9Var2.a;
                                arrayList14.add(rc9Var2);
                                if (!z17 || (dm1Var = jb2Var.U) == null) {
                                    z8 = z5;
                                    Property property = View.ALPHA;
                                    arrayList4 = arrayList2;
                                    float[] fArr = new float[2];
                                    fArr[0] = view3.getAlpha();
                                    fArr[b] = 0.0f;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, fArr);
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                    ofFloat.setDuration(jb2Var.d);
                                    ofFloat.addListener(new eb2(jb2Var, view3, rc9Var2));
                                    hashMap.put(rc9Var2, ofFloat);
                                    ofFloat.start();
                                } else {
                                    jue jueVar2 = (jue) dm1Var.run();
                                    z8 = z5;
                                    qo1 qo1Var2 = new qo1((Object) jb2Var, (Object) view3, (Object) rc9Var2, (byte) 19);
                                    hue hueVar2 = jueVar2.a;
                                    if (hueVar2 != null) {
                                        hueVar2.b(1.0f, view3, qo1Var2);
                                        Choreographer.getInstance().postFrameCallback(jueVar2.b);
                                    } else {
                                        jueVar2.c.add(new iue(view3, qo1Var2));
                                    }
                                    arrayList2.add(view3);
                                    arrayList4 = arrayList2;
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                }
                                rb9Var.I0();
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
                                jb2Var.u.add(arrayList21);
                                arrayList9.clear();
                                r6 r6Var = new r6(jb2Var, arrayList21, z16, b);
                                if (!jb2Var.C || isEmpty5) {
                                    r6Var.run();
                                } else {
                                    View view4 = ((zc3) arrayList21.get(0)).a.a;
                                    WeakHashMap weakHashMap = fqf.a;
                                    view4.postOnAnimationDelayed(r6Var, 0L);
                                }
                            }
                            if (!z3) {
                                ArrayList arrayList22 = new ArrayList();
                                arrayList22.addAll(arrayList10);
                                jb2Var.v.add(arrayList22);
                                arrayList10.clear();
                                hzg hzgVar = new hzg(jb2Var, arrayList22, false, (byte) 4);
                                if (!jb2Var.C || isEmpty5) {
                                    hzgVar.run();
                                } else {
                                    View view5 = ((yc3) arrayList22.get(0)).a.a;
                                    WeakHashMap weakHashMap2 = fqf.a;
                                    view5.postOnAnimationDelayed(hzgVar, 0L);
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
                                    rc9 rc9Var3 = (rc9) arrayList23.get(i15);
                                    if (n21.a) {
                                        qe4.b("animate add impl");
                                    }
                                    View view6 = rc9Var3.a;
                                    ArrayList arrayList24 = arrayList;
                                    arrayList24.add(rc9Var3);
                                    if (rc9Var3 == jb2Var.O) {
                                        view6.setAlpha(1.0f);
                                    }
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    if (view6 instanceof hc2) {
                                        hc2 hc2Var = (hc2) view6;
                                        if (hc2Var.getAnimationOffsetX() != 0.0f) {
                                            animatorSet.playTogether(ObjectAnimator.ofFloat(hc2Var, hc2Var.Ae, hc2Var.getAnimationOffsetX(), 0.0f));
                                        }
                                        hc2Var.setPivotX(((hc2Var.getBackgroundDrawableRight() - hc2Var.getBackgroundDrawableLeft()) / 2.0f) + hc2Var.getBackgroundDrawableLeft());
                                        view6.animate().translationY(0.0f).setDuration(jb2Var.c).start();
                                    } else {
                                        view6.animate().translationX(0.0f).translationY(0.0f).setDuration(jb2Var.c).start();
                                    }
                                    boolean z18 = !V(rc9Var3);
                                    long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view6.getBottom() / rb9Var.getMeasuredHeight()))) * 100.0f);
                                    if (!(view6 instanceof hc2)) {
                                        i2 = size2;
                                    } else if (rc9Var3 == jb2Var.O) {
                                        la2 la2Var = jb2Var.P;
                                        if (la2Var != null) {
                                            la2Var.h.setAlpha(0.0f);
                                        }
                                        rb9Var.setClipChildren(false);
                                        final hc2 hc2Var2 = (hc2) view6;
                                        View view7 = (View) jb2Var.P.getParent();
                                        float x = view7.getX() + jb2Var.P.getX() + jb2Var.P.h.getX();
                                        float y = view7.getY() + jb2Var.P.getY() + jb2Var.P.h.getY();
                                        float x2 = hc2Var2.getX() + rb9Var.getX() + hc2Var2.getPhotoImage().O0;
                                        float y2 = hc2Var2.getY() + rb9Var.getY() + hc2Var2.getPhotoImage().P0;
                                        final float width = jb2Var.P.h.getWidth();
                                        final float height = jb2Var.P.h.getHeight();
                                        final float f2 = hc2Var2.getPhotoImage().Q0;
                                        final float f3 = hc2Var2.getPhotoImage().R0;
                                        final float f4 = x - x2;
                                        final float f5 = y - y2;
                                        final float f6 = hc2Var2.getPhotoImage().O0;
                                        final float f7 = hc2Var2.getPhotoImage().P0;
                                        hc2Var2.getTransitionParams().g0 = true;
                                        hc2Var2.getTransitionParams().M1 = true;
                                        hc2Var2.getPhotoImage().g0(f6 + f4, f6 + f5, width, height);
                                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cb2
                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                hc2 hc2Var3 = hc2.this;
                                                hc2Var3.getTransitionParams().N1 = floatValue;
                                                if (hc2Var3.getTransitionParams().N1 > 1.0f) {
                                                    hc2Var3.getTransitionParams().N1 = 1.0f;
                                                }
                                                float f8 = 1.0f - floatValue;
                                                hc2Var3.getPhotoImage().g0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                                hc2Var3.invalidate();
                                            }
                                        });
                                        i2 = size2;
                                        jb2Var = this;
                                        ofFloat2.addListener(new db2(jb2Var, hc2Var2, f6, f7, f2, f3));
                                        animatorSet.play(ofFloat2);
                                        max = max;
                                        z18 = false;
                                    } else {
                                        i2 = size2;
                                        u77 currentMessagesGroup2 = ((hc2) view6).getCurrentMessagesGroup();
                                        if (currentMessagesGroup2 != null) {
                                            Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                            HashMap hashMap2 = jb2Var.M;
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
                                    if (rc9Var3 == jb2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new eb2(jb2Var, rc9Var3, view6));
                                    hashMap.put(rc9Var3, animatorSet);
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
                        hashMap = jb2Var.J;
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
                        View view8 = ((rc9) arrayList11.get(i6)).a;
                        if (view8 instanceof hc2) {
                            hc2 hc2Var3 = (hc2) view8;
                            i6 = (hc2Var3.getCurrentPosition() != null && (hc2Var3.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                        }
                        i17 += ((rc9) arrayList11.get(i6)).a.getHeight();
                    }
                    int size3 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj2 = arrayList8.get(i18);
                        i18++;
                        jb2Var.D((rc9) obj2);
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
                            zc3 zc3Var = (zc3) obj3;
                            jb2Var.S(zc3Var.a, zc3Var, false);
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
                            rc9 rc9Var4 = (rc9) arrayList26.get(i20);
                            View view9 = rc9Var4.a;
                            ViewPropertyAnimator animate = view9.animate();
                            arrayList12.add(rc9Var4);
                            view9.setTranslationY(i17);
                            View view10 = rc9Var4.a;
                            view10.setScaleX(f);
                            view10.setScaleY(f);
                            hc2 hc2Var4 = view10 instanceof hc2 ? (hc2) view10 : null;
                            if (hc2Var4 == null || !hc2Var4.getTransitionParams().y0) {
                                view10.setAlpha(f);
                            }
                            wu1 wu1Var2 = jb2Var.F;
                            if (wu1Var2 != null) {
                                ArrayList arrayList27 = wu1Var2.P4;
                                if (hc2Var4 != null && arrayList27.contains(hc2Var4.getMessageObject())) {
                                    arrayList27.remove(hc2Var4.getMessageObject());
                                    xr1 xr1Var = wu1Var2.e0;
                                    if (xr1Var.j0 == null || !((w97Var = xr1Var.P0) == null || w97Var.x0)) {
                                        i7 = size5;
                                    } else {
                                        i7 = size5;
                                        if (System.currentTimeMillis() - xr1Var.Q0 > 300) {
                                            z12 = true;
                                            xr1Var.Q0 = -1L;
                                            if (z12) {
                                                if (z77.f5(hc2Var4.getMessageObject().k)) {
                                                    if (Math.abs(view9.getTranslationY()) < view9.getMeasuredHeight() * 3.0f) {
                                                        new bxf(hc2Var4, wu1Var2.e0, jb2Var.G, wu1Var2.va, jb2Var.R).f.start();
                                                    }
                                                } else if (oia.o() != 0 && Math.abs(view9.getTranslationY()) < rb9Var.getMeasuredHeight()) {
                                                    wu1Var = wu1Var2;
                                                    ValueAnimator valueAnimator = new jse(hc2Var4, wu1Var2, jb2Var.G, wu1Var2.va, jb2Var.R).d;
                                                    if (valueAnimator != null) {
                                                        valueAnimator.start();
                                                    }
                                                    xr1 xr1Var2 = wu1Var.e0;
                                                    runnable = xr1Var2.j0;
                                                    if (runnable != null) {
                                                        pm.r(runnable);
                                                        xr1Var2.k0 = true;
                                                        xr1Var2.j0.run();
                                                        xr1Var2.j0 = null;
                                                    }
                                                }
                                                wu1Var = wu1Var2;
                                                xr1 xr1Var22 = wu1Var.e0;
                                                runnable = xr1Var22.j0;
                                                if (runnable != null) {
                                                }
                                            }
                                            animate.translationY(0.0f).setDuration(250L).setInterpolator(jb2Var.o).setListener(new z02(jb2Var, rc9Var4, view9, animate, (byte) 1)).start();
                                            i17 = i17;
                                            i20 = i21;
                                            f = 1.0f;
                                        }
                                    }
                                    z12 = false;
                                    xr1Var.Q0 = -1L;
                                    if (z12) {
                                    }
                                    animate.translationY(0.0f).setDuration(250L).setInterpolator(jb2Var.o).setListener(new z02(jb2Var, rc9Var4, view9, animate, (byte) 1)).start();
                                    i17 = i17;
                                    i20 = i21;
                                    f = 1.0f;
                                }
                            }
                            i7 = size5;
                            animate.translationY(0.0f).setDuration(250L).setInterpolator(jb2Var.o).setListener(new z02(jb2Var, rc9Var4, view9, animate, (byte) 1)).start();
                            i17 = i17;
                            i20 = i21;
                            f = 1.0f;
                        }
                        arrayList26.clear();
                    }
                }
            }
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat3.addUpdateListener(new ls1(jb2Var, (byte) 9));
            ofFloat3.setDuration(jb2Var.d + 250);
            ofFloat3.start();
        }
        z = false;
        jb2Var.W();
        ArrayList arrayList122 = jb2Var.y;
        float f8 = 1.0f;
        if (z) {
        }
        ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat32.addUpdateListener(new ls1(jb2Var, (byte) 9));
        ofFloat32.setDuration(jb2Var.d + 250);
        ofFloat32.start();
    }

    @Override // ad3, ipa
    public final void p(rc9 rc9Var) {
        R(rc9Var);
        View view = rc9Var.a;
        view.setAlpha(0.0f);
        if (V(rc9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof hc2) {
            ((hc2) view).getTransitionParams().i = true;
        }
        this.q.add(rc9Var);
    }

    @Override // ad3, ipa
    public final boolean q(rc9 rc9Var, rc9 rc9Var2, n59 n59Var, int i, int i2, int i3, int i4) {
        if (rc9Var == rc9Var2) {
            return r(rc9Var, n59Var, i, i2, i3, i4);
        }
        View view = rc9Var.a;
        float animationOffsetX = view instanceof hc2 ? ((hc2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(rc9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof hc2) {
            ((hc2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = rc9Var2.a;
        R(rc9Var2);
        if (view2 instanceof hc2) {
            ((hc2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new yc3(rc9Var, rc9Var2, i, i2, i3, i4));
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
    @Override // ad3, ipa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(rc9 rc9Var, n59 n59Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        hc2 hc2Var;
        wl1 wl1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        u77 u77Var;
        int i7;
        boolean c4;
        View view2 = rc9Var.a;
        if (view2 instanceof hc2) {
            hc2 hc2Var2 = (hc2) view2;
            translationX = i + ((int) hc2Var2.getAnimationOffsetX());
            i5 = hc2Var2.getTransitionParams().v2 != hc2Var2.getTopMediaOffset() ? (hc2Var2.getTransitionParams().v2 - hc2Var2.getTopMediaOffset()) + i2 : i2;
            hc2Var = hc2Var2;
            wl1Var = null;
        } else if (view2 instanceof wl1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            wl1Var = (wl1) view2;
            hc2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            hc2Var = null;
            wl1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (hc2Var != null) {
            float f7 = hc2Var.getPhotoImage().O0;
            float f8 = hc2Var.getPhotoImage().P0;
            float f9 = hc2Var.getPhotoImage().Q0;
            float f10 = hc2Var.getPhotoImage().R0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = hc2Var.getPhotoImage().a1[i9];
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
        R(rc9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        wl1 wl1Var2 = wl1Var;
        ib2 ib2Var = new ib2(rc9Var, i8, translationY, i3, i4);
        if (hc2Var != null) {
            nc2 transitionParams = hc2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                hc2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = n59Var instanceof hb2;
            rb9 rb9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = hc2Var.getPhotoImage();
                view = view2;
                hb2 hb2Var = (hb2) n59Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || hb2Var.h == f || hb2Var.g == f) ? false : true;
                ib2Var.n = z3;
                if (z3) {
                    rb9Var.setClipChildren(false);
                    rb9Var.invalidate();
                    transitionParams.g0 = true;
                    if (hc2Var.getMessageObject().u4()) {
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
                            t77 t77Var = currentMessagesGroup.m;
                            boolean z5 = t77Var.o;
                            if (z4 != z5) {
                                t77Var.n = z5 ? 1.0f : f;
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
                        hc2Var.M3(ib2Var.o, ib2Var.p, ib2Var.q, ib2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((c4 = hc2Var.getMessageObject().c4())) {
                        ib2Var.v = hc2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ib2Var.u = hc2Var.getBackgroundDrawableTop() - rect.top;
                        if (hc2Var.g7 == transitionParams.F0) {
                            ib2Var.s = hc2Var.getBackgroundDrawableLeft() - rect.left;
                            ib2Var.t = hc2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (c4) {
                            ib2Var.s = hc2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            ib2Var.t = hc2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        ib2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ib2Var.s;
                        transitionParams.i0 = -ib2Var.t;
                        transitionParams.k0 = -ib2Var.u;
                        transitionParams.j0 = -ib2Var.v;
                        rb9Var.setClipChildren(false);
                        rb9Var.invalidate();
                    } else {
                        ib2Var.v = hc2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ib2Var.u = hc2Var.getBackgroundDrawableTop() - rect.top;
                        if (hc2Var.g7 == transitionParams.F0) {
                        }
                        ib2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ib2Var.s;
                        transitionParams.i0 = -ib2Var.t;
                        transitionParams.k0 = -ib2Var.u;
                        transitionParams.j0 = -ib2Var.v;
                        rb9Var.setClipChildren(false);
                        rb9Var.invalidate();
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
                    rb9 rb9Var2 = (rb9) view.getParent();
                    t77 t77Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < rb9Var2.getChildCount()) {
                        View childAt = rb9Var2.getChildAt(i15);
                        if (childAt instanceof hc2) {
                            hc2 hc2Var3 = (hc2) childAt;
                            if (hc2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !hc2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = hc2Var3.getBackgroundDrawableLeft() + hc2Var3.getLeft();
                                u77Var = currentMessagesGroup;
                                int backgroundDrawableRight = hc2Var3.getBackgroundDrawableRight() + hc2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = hc2Var3.getBackgroundDrawableTop() + hc2Var3.getPaddingTop() + hc2Var3.getTop();
                                int backgroundDrawableBottom = hc2Var3.getBackgroundDrawableBottom() + hc2Var3.getPaddingTop() + hc2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (hc2Var3.getTransitionParams().w0 || t77Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = u77Var;
                            }
                        }
                        u77Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = u77Var;
                    }
                    t77Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        ib2Var.j = false;
                        t77Var2.j = false;
                    } else {
                        int i20 = (-i16) + t77Var2.b;
                        ib2Var.f = i20;
                        int i21 = (-i17) + t77Var2.d;
                        ib2Var.g = i21;
                        int i22 = (-i18) + t77Var2.a;
                        ib2Var.h = i22;
                        int i23 = (-i19) + t77Var2.c;
                        ib2Var.i = i23;
                        ib2Var.j = true;
                        t77Var2.j = true;
                        t77Var2.f = i20;
                        t77Var2.h = i21;
                        t77Var2.e = i22;
                        t77Var2.g = i23;
                        t77Var2.n = t77Var2.o ? 1.0f : f;
                        rb9Var2.setClipChildren(false);
                        rb9Var2.invalidate();
                    }
                    t77Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(hc2Var.getMessageObject().j1());
            HashMap hashMap = this.H;
            u77 u77Var2 = (u77) hashMap.get(valueOf);
            if (u77Var2 != null) {
                t77 t77Var3 = u77Var2.m;
                hashMap.remove(Integer.valueOf(hc2Var.getMessageObject().j1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = hc2Var.getBackgroundDrawableLeft() + hc2Var.getLeft();
                    int backgroundDrawableRight2 = hc2Var.getBackgroundDrawableRight() + hc2Var.getLeft();
                    int backgroundDrawableTop2 = hc2Var.getBackgroundDrawableTop() + hc2Var.getPaddingTop() + hc2Var.getTop();
                    int backgroundDrawableBottom2 = hc2Var.getBackgroundDrawableBottom() + hc2Var.getPaddingTop() + hc2Var.getTop();
                    ib2Var.w = true;
                    transitionParams.x0 = true;
                    ib2Var.s = backgroundDrawableLeft2 - t77Var3.a;
                    ib2Var.t = backgroundDrawableRight2 - t77Var3.c;
                    ib2Var.u = backgroundDrawableTop2 - t77Var3.b;
                    ib2Var.v = backgroundDrawableBottom2 - t77Var3.d;
                    ib2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - hc2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-ib2Var.t) - hc2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-ib2Var.u) - hc2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-ib2Var.v) - hc2Var.getTranslationY());
                    transitionParams.D0 = true;
                    rb9Var.setClipChildren(false);
                    rb9Var.invalidate();
                } else {
                    t77Var3.i = true;
                }
            }
            r77 r77Var = hc2Var.O;
            if (transitionParams.z0 != (hc2Var.I6 || hc2Var.M || (r77Var != null && (r77Var.l & 8) == 0 && hc2Var.N.i))) {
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
                transitionParams.N1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !ib2Var.n && !ib2Var.w && !ib2Var.j && !ib2Var.k && !ib2Var.l && !a) {
                v(rc9Var);
                return false;
            }
        } else if (wl1Var2 != null) {
            vl1 transitionParams2 = wl1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean z7 = transitionParams2.a && transitionParams2.d.d0.a();
            ib2Var.m = z7;
            if (z7) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !z7) {
                v(rc9Var);
                return false;
            }
        } else if (view2 instanceof sr0) {
            ((sr0) view2).setAnimating(true);
        } else if (view2 instanceof gif) {
            ((gif) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(rc9Var);
            return false;
        }
        this.r.add(ib2Var);
        F();
        return true;
    }

    @Override // ad3, ipa
    public final void s(rc9 rc9Var, n59 n59Var) {
        if (n21.a) {
            qe4.b("animate remove");
        }
        super.s(rc9Var, n59Var);
        View view = rc9Var.a;
        if (n59Var != null) {
            int i = n59Var.c;
            int top = view.getTop();
            int left = view.getLeft() - n59Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof hc2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            hc2 hc2Var = (hc2) view;
            if (left != 0) {
                hc2Var.setAnimationOffsetX(-left);
            }
            if (n59Var instanceof hb2) {
                hb2 hb2Var = (hb2) n59Var;
                hc2Var.M3(hb2Var.e, hb2Var.f, hb2Var.g, hb2Var.h);
            }
        }
    }
}
