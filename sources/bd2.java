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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class bd2 extends qe3 {
    public static final a73 V = new a73(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final zv1 F;
    public final bi9 G;
    public boolean N;
    public cj9 O;
    public yb2 P;
    public boolean Q;
    public final k0c R;
    public eo1 T;
    public pm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public bd2(zv1 zv1Var, bi9 bi9Var, k0c k0cVar) {
        this.R = k0cVar;
        this.F = zv1Var;
        this.G = bi9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override // qe3
    public final void B(oe3 oe3Var) {
        bd2 bd2Var;
        oe3 oe3Var2;
        cj9 cj9Var = oe3Var.a;
        View view = cj9Var == null ? null : cj9Var.a;
        cj9 cj9Var2 = oe3Var.b;
        View view2 = cj9Var2 != null ? cj9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(oe3Var.a);
            duration.translationX(oe3Var.e - oe3Var.c);
            duration.translationY(oe3Var.f - oe3Var.d);
            bd2Var = this;
            oe3Var2 = oe3Var;
            duration.alpha(0.0f).setListener(new yc2(bd2Var, oe3Var2, duration, view, (byte) 0)).start();
        } else {
            bd2Var = this;
            oe3Var2 = oe3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(oe3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new yc2(bd2Var, oe3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // qe3
    public final void C(cj9 cj9Var, pe3 pe3Var) {
        S(cj9Var, pe3Var, false);
    }

    @Override // qe3
    public final boolean J(oe3 oe3Var, cj9 cj9Var) {
        wzb wzbVar;
        if (l21.a) {
            zf4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(cj9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = cj9Var.a;
        if (this.K.contains(view) && (wzbVar = (wzb) this.U.run()) != null) {
            wzbVar.a(view);
        }
        if (oe3Var.b == cj9Var) {
            oe3Var.b = null;
        } else {
            if (oe3Var.a != cj9Var) {
                return false;
            }
            oe3Var.a = null;
        }
        W(view);
        d(cj9Var);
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
    public final void S(final cj9 cj9Var, pe3 pe3Var, boolean z) {
        cj9 cj9Var2;
        fe2 fe2Var;
        int i;
        yd2 yd2Var;
        boolean z2;
        float f;
        boolean z3;
        final ad2 ad2Var;
        final yd2 yd2Var2;
        fe2 fe2Var2;
        final byte b;
        final fe2 fe2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = pe3Var.c;
        int i3 = pe3Var.e;
        View view = cj9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(cj9Var);
        final ad2 ad2Var2 = (ad2) pe3Var;
        if (this.F != null) {
            if (view instanceof lr0) {
                lr0 lr0Var = (lr0) view;
                float translationY = lr0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new xc2(this, lr0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof hoc) {
                hoc hocVar = (hoc) view;
                float translationY2 = hocVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new xc2(this, hocVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            cj9Var2 = cj9Var;
            if (z) {
                a73 a73Var = this.o;
                if (a73Var != null) {
                    animatorSet.setInterpolator(a73Var);
                }
            } else {
                animatorSet.setInterpolator(a73.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new gr1(this, cj9Var2, i4, view));
            animatorSet.start();
            this.J.put(cj9Var2, animatorSet);
        }
        if (view instanceof yd2) {
            final yd2 yd2Var3 = (yd2) view;
            final fe2 transitionParams = yd2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(yd2Var3, yd2Var3.de, 0.0f));
            if (ad2Var2.n) {
                yd2Var3.I3(ad2Var2.o, ad2Var2.p, ad2Var2.q, ad2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = yd2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : yd2Var3.getCurrentMessagesGroup().m.n;
                final float l2 = yd2Var3.getCurrentMessagesGroup() == null ? yd2Var3.l2() : yd2Var3.getCurrentMessagesGroup().c;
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
                        iArr[i5] = yd2Var3.getPhotoImage().X0[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: rc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ad2 ad2Var3 = ad2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = ad2Var3.o * f3;
                        fe2 fe2Var4 = transitionParams;
                        float f5 = (fe2Var4.n0 * floatValue) + f4;
                        float f6 = (fe2Var4.o0 * floatValue) + (ad2Var3.p * f3);
                        float f7 = (fe2Var4.p0 * floatValue) + (ad2Var3.q * f3);
                        float f8 = (fe2Var4.q0 * floatValue) + (ad2Var3.r * f3);
                        boolean z5 = z4;
                        yd2 yd2Var4 = yd2Var3;
                        if (z5) {
                            float f9 = (l2 * floatValue) + (f2 * f3);
                            fe2Var4.v0 = f9;
                            if (yd2Var4.getCurrentMessagesGroup() != null) {
                                yd2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (fe2Var4.C0) {
                            ImageReceiver photoImage = yd2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = fe2Var4.B0;
                            photoImage.p0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        yd2Var4.I3(f5, f6, f7, f8);
                        cj9Var.a.invalidate();
                    }
                };
                fe2Var = transitionParams;
                yd2Var = yd2Var3;
                cj9Var2 = cj9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                fe2Var = transitionParams;
                i = 2;
                yd2Var = yd2Var3;
                cj9Var2 = cj9Var;
                z2 = false;
            }
            if (ad2Var2.v == 0 && ad2Var2.t == 0 && ad2Var2.u == 0 && ad2Var2.s == 0) {
                f = 0.0f;
                fe2Var.l0 = 0.0f;
                fe2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                bi9 bi9Var = this.G;
                bi9Var.setClipChildren(z2);
                bi9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = ad2Var2.l;
                int i7 = ad2Var2.s;
                if (z5) {
                    fe2Var.l0 = -i7;
                    fe2Var.m0 = -ad2Var2.t;
                } else {
                    fe2Var.l0 = (-i7) - yd2Var.getAnimationOffsetX();
                    fe2Var.m0 = (-ad2Var2.t) - yd2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new hl(ad2Var2, fe2Var, yd2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                ad2Var2.j = z3;
            }
            if (ad2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                fe2 fe2Var4 = fe2Var;
                final zb7 zb7Var = currentMessagesGroup.m;
                final bi9 bi9Var2 = (bi9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                fe2Var2 = fe2Var4;
                final float f4 = f;
                ad2Var = ad2Var2;
                yd2Var2 = yd2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ad2 ad2Var3 = ad2Var;
                        zb7 zb7Var2 = zb7.this;
                        zb7Var2.f = ad2Var3.f * floatValue;
                        zb7Var2.h = ad2Var3.g * floatValue;
                        zb7Var2.e = ad2Var3.h * floatValue;
                        zb7Var2.g = ad2Var3.i * floatValue;
                        if (z6) {
                            zb7Var2.n = ho4.z(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        bi9 bi9Var3 = bi9Var2;
                        if (bi9Var3 != null) {
                            bi9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new l91((Object) zb7Var, (byte) 23));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                ad2Var = ad2Var2;
                yd2Var2 = yd2Var;
                fe2Var2 = fe2Var;
                b = 0;
            }
            if (ad2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                fe2Var3 = fe2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        yd2 yd2Var4 = yd2Var2;
                        fe2 fe2Var5 = fe2Var3;
                        switch (b4) {
                            case 0:
                                fe2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                yd2Var4.invalidate();
                                break;
                            default:
                                fe2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                yd2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                fe2Var3 = fe2Var2;
            }
            if (ad2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                fe2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        yd2 yd2Var4 = yd2Var2;
                        fe2 fe2Var5 = fe2Var3;
                        switch (b4) {
                            case 0:
                                fe2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                yd2Var4.invalidate();
                                break;
                            default:
                                fe2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                yd2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            cj9Var2 = cj9Var;
            if (view instanceof im1) {
                im1 im1Var = (im1) view;
                hm1 transitionParams2 = im1Var.getTransitionParams();
                if (ad2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new fl(transitionParams2, im1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new gr1(this, cj9Var2, i4, view));
        animatorSet.start();
        this.J.put(cj9Var2, animatorSet);
    }

    public final void T() {
        wzb wzbVar;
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
        if (this.K.isEmpty() || (wzbVar = (wzb) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = wzbVar.c;
        if (wzbVar.e) {
            return;
        }
        wzbVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            vzb vzbVar = (vzb) obj2;
            Runnable runnable = vzbVar.d;
            if (runnable != null) {
                wzb.b(runnable);
                vzbVar.d = null;
            }
        }
        arrayList2.clear();
        uzb uzbVar = wzbVar.a;
        if (uzbVar != null) {
            uzbVar.g();
        }
        Runnable runnable2 = wzbVar.d;
        if (runnable2 != null) {
            wzbVar.d = null;
            wzb.b(runnable2);
        }
    }

    public final void U(ac7 ac7Var) {
        if (ac7Var == null) {
            return;
        }
        ArrayList arrayList = ac7Var.d;
        zb7 zb7Var = ac7Var.m;
        if (arrayList.size() == 0) {
            zb7Var.i = true;
            return;
        }
        if (zb7Var.b == 0 && zb7Var.d == 0 && zb7Var.a == 0 && zb7Var.c == 0) {
            bi9 bi9Var = this.G;
            int childCount = bi9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = bi9Var.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    fc7 messageObject = yd2Var.getMessageObject();
                    if (yd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        zb7Var.b = yd2Var.getBackgroundDrawableTop() + yd2Var.getPaddingTop() + yd2Var.getTop();
                        zb7Var.d = yd2Var.getBackgroundDrawableBottom() + yd2Var.getPaddingTop() + yd2Var.getTop();
                        zb7Var.a = yd2Var.getBackgroundDrawableLeft() + yd2Var.getLeft();
                        zb7Var.c = yd2Var.getBackgroundDrawableRight() + yd2Var.getLeft();
                        zb7Var.o = yd2Var.l2();
                        zb7Var.k = yd2Var.V2();
                        zb7Var.l = yd2Var.U2();
                        zb7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(ac7Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof lr0;
        bi9 bi9Var = this.G;
        if (z) {
            int measuredHeight = (bi9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((lr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof hoc) {
            int measuredHeight2 = (bi9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((hoc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.getTransitionParams().e();
            yd2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof im1)) {
                view.setTranslationX(0.0f);
                return;
            }
            hm1 transitionParams = ((im1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void X(eo1 eo1Var, pm1 pm1Var) {
        this.T = eo1Var;
        this.U = pm1Var;
    }

    public final boolean Y(View view) {
        cj9 W;
        if (this.N || (W = this.G.W(view)) == null) {
            return false;
        }
        return this.q.contains(W) || this.y.contains(W);
    }

    public final boolean Z(View view) {
        cj9 W = this.G.W(view);
        if (W != null) {
            return this.p.contains(W) || this.A.contains(W);
        }
        return false;
    }

    @Override // vxa, li9
    public final boolean a(cj9 cj9Var, mb9 mb9Var, mb9 mb9Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(cj9Var, mb9Var, mb9Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((cj9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((cj9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((cj9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override // qe3, li9
    public final void f(cj9 cj9Var) {
        wzb wzbVar;
        Animator animator = (Animator) this.J.remove(cj9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = cj9Var.a;
        if (this.K.contains(view) && (wzbVar = (wzb) this.U.run()) != null) {
            wzbVar.a(view);
        }
        if (this.A.remove(cj9Var)) {
            view.setVisibility(0);
            d(cj9Var);
        }
        super.f(cj9Var);
        W(view);
    }

    @Override // qe3, li9
    public void g() {
        if (l21.a) {
            zf4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ac7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        yb2 yb2Var = this.P;
        if (yb2Var != null) {
            yb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            pe3 pe3Var = (pe3) arrayList2.get(size2);
            W(pe3Var.a.a);
            v(pe3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            cj9 cj9Var = (cj9) arrayList3.get(size3);
            W(cj9Var.a);
            d(cj9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            cj9 cj9Var2 = (cj9) arrayList4.get(size4);
            W(cj9Var2.a);
            u(cj9Var2);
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
                    W(pe3Var2.a.a);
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
                    cj9 cj9Var3 = (cj9) arrayList9.get(size9);
                    W(cj9Var3.a);
                    u(cj9Var3);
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
                cj9 cj9Var4 = (cj9) arrayList12.remove(size12);
                cj9Var4.a.setVisibility(0);
                W(cj9Var4.a);
                d(cj9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // li9
    public final long i() {
        return 250L;
    }

    @Override // li9
    public final long j() {
        return 250L;
    }

    @Override // li9
    public final mb9 l(zi9 zi9Var, cj9 cj9Var, int i, List list) {
        mb9 l = super.l(zi9Var, cj9Var, i, list);
        View view = cj9Var.a;
        if (!(view instanceof yd2)) {
            return l;
        }
        zc2 zc2Var = new zc2((byte) 4);
        zc2Var.b = l.b;
        zc2Var.c = l.c;
        fe2 transitionParams = ((yd2) view).getTransitionParams();
        zc2Var.e = transitionParams.b;
        zc2Var.f = transitionParams.c;
        zc2Var.g = transitionParams.d;
        zc2Var.h = transitionParams.e;
        return zc2Var;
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
    @Override // qe3, li9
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
        pm1 pm1Var;
        int i5;
        ac7 currentMessagesGroup;
        boolean z8;
        boolean z9;
        ArrayList arrayList5;
        boolean z10;
        fc7 messageObject;
        eo1 eo1Var;
        int i6;
        int i7;
        boolean z11;
        zv1 zv1Var;
        Runnable runnable;
        fe7 fe7Var;
        int i8;
        bd2 bd2Var = this;
        ArrayList arrayList6 = bd2Var.p;
        boolean isEmpty = arrayList6.isEmpty();
        ArrayList arrayList7 = bd2Var.r;
        boolean isEmpty2 = arrayList7.isEmpty();
        ArrayList arrayList8 = bd2Var.s;
        boolean isEmpty3 = arrayList8.isEmpty();
        ArrayList arrayList9 = bd2Var.q;
        boolean isEmpty4 = arrayList9.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z12 = bd2Var.N;
        bi9 bi9Var = bd2Var.G;
        byte b = 1;
        if (z12) {
            z = false;
            for (0; i8 < arrayList9.size(); i8 + 1) {
                if (bd2Var.Q) {
                    i8 = ((cj9) arrayList9.get(i8)).c() != (bi9Var.getAdapter() == null ? 0 : bi9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((cj9) arrayList9.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        bd2Var.V();
        ArrayList arrayList10 = bd2Var.y;
        float f = 1.0f;
        if (z) {
            boolean isEmpty5 = arrayList6.isEmpty();
            boolean isEmpty6 = arrayList7.isEmpty();
            boolean isEmpty7 = arrayList8.isEmpty();
            boolean isEmpty8 = arrayList9.isEmpty();
            if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                int i9 = 0;
                for (0; i6 < arrayList9.size(); i6 + 1) {
                    View view = ((cj9) arrayList9.get(i6)).a;
                    if (view instanceof yd2) {
                        yd2 yd2Var = (yd2) view;
                        i6 = (yd2Var.getCurrentPosition() != null && (yd2Var.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                    }
                    i9 += ((cj9) arrayList9.get(i6)).a.getHeight();
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList6.get(i10);
                    i10++;
                    bd2Var.D((cj9) obj);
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
                        pe3 pe3Var = (pe3) obj2;
                        bd2Var.S(pe3Var.a, pe3Var, false);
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
                        cj9 cj9Var = (cj9) arrayList12.get(i12);
                        View view2 = cj9Var.a;
                        ViewPropertyAnimator animate = view2.animate();
                        arrayList10.add(cj9Var);
                        view2.setTranslationY(i9);
                        View view3 = cj9Var.a;
                        view3.setScaleX(f);
                        view3.setScaleY(f);
                        yd2 yd2Var2 = view3 instanceof yd2 ? (yd2) view3 : null;
                        if (yd2Var2 == null || !yd2Var2.getTransitionParams().y0) {
                            view3.setAlpha(f);
                        }
                        zv1 zv1Var2 = bd2Var.F;
                        if (zv1Var2 != null) {
                            ArrayList arrayList13 = zv1Var2.L4;
                            if (yd2Var2 != null && arrayList13.contains(yd2Var2.getMessageObject())) {
                                arrayList13.remove(yd2Var2.getMessageObject());
                                ps1 ps1Var = zv1Var2.b0;
                                if (ps1Var.g0 == null || !((fe7Var = ps1Var.M0) == null || fe7Var.u0)) {
                                    i7 = size4;
                                } else {
                                    i7 = size4;
                                    if (System.currentTimeMillis() - ps1Var.N0 > 300) {
                                        z11 = true;
                                        ps1Var.N0 = -1L;
                                        if (z11) {
                                            if (fc7.b5(yd2Var2.getMessageObject().k)) {
                                                if (Math.abs(view2.getTranslationY()) < view2.getMeasuredHeight() * 3.0f) {
                                                    new w1d(yd2Var2, zv1Var2.b0, bd2Var.G, zv1Var2.qa, bd2Var.R).f.start();
                                                }
                                            } else if (hqa.o() != 0 && Math.abs(view2.getTranslationY()) < bi9Var.getMeasuredHeight()) {
                                                zv1Var = zv1Var2;
                                                ValueAnimator valueAnimator = new yxb(yd2Var2, zv1Var2, bd2Var.G, zv1Var2.qa, bd2Var.R).d;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                                ps1 ps1Var2 = zv1Var.b0;
                                                runnable = ps1Var2.g0;
                                                if (runnable != null) {
                                                    bm.r(runnable);
                                                    ps1Var2.h0 = true;
                                                    ps1Var2.g0.run();
                                                    ps1Var2.g0 = null;
                                                }
                                            }
                                            zv1Var = zv1Var2;
                                            ps1 ps1Var22 = zv1Var.b0;
                                            runnable = ps1Var22.g0;
                                            if (runnable != null) {
                                            }
                                        }
                                        animate.translationY(0.0f).setDuration(250L).setInterpolator(bd2Var.o).setListener(new z12(bd2Var, cj9Var, view2, animate, (byte) 1)).start();
                                        i9 = i9;
                                        i12 = i13;
                                        f = 1.0f;
                                    }
                                }
                                z11 = false;
                                ps1Var.N0 = -1L;
                                if (z11) {
                                }
                                animate.translationY(0.0f).setDuration(250L).setInterpolator(bd2Var.o).setListener(new z12(bd2Var, cj9Var, view2, animate, (byte) 1)).start();
                                i9 = i9;
                                i12 = i13;
                                f = 1.0f;
                            }
                        }
                        i7 = size4;
                        animate.translationY(0.0f).setDuration(250L).setInterpolator(bd2Var.o).setListener(new z12(bd2Var, cj9Var, view2, animate, (byte) 1)).start();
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
                boolean z13 = (bd2Var.U == null || (eo1Var = bd2Var.T) == null || !((Boolean) eo1Var.run()).booleanValue()) ? false : true;
                ArrayList arrayList14 = bd2Var.K;
                ArrayList arrayList15 = bd2Var.A;
                ArrayList arrayList16 = bd2Var.S;
                if (z13) {
                    LongSparseArray longSparseArray = null;
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        cj9 cj9Var2 = (cj9) arrayList6.get(i14);
                        if (arrayList16.contains(cj9Var2)) {
                            z8 = isEmpty10;
                            View view4 = cj9Var2.a;
                            z9 = isEmpty11;
                            if ((view4 instanceof yd2) && ((yd2) view4).getCurrentMessagesGroup() != null && (messageObject = ((yd2) cj9Var2.a).getMessageObject()) != null && messageObject.g1() != 0) {
                                if (longSparseArray == null) {
                                    longSparseArray = new LongSparseArray();
                                }
                                arrayList5 = arrayList10;
                                z10 = z13;
                                ArrayList arrayList17 = (ArrayList) longSparseArray.get(messageObject.g1());
                                if (arrayList17 == null) {
                                    long g1 = messageObject.g1();
                                    ArrayList arrayList18 = new ArrayList();
                                    longSparseArray.put(g1, arrayList18);
                                    arrayList17 = arrayList18;
                                }
                                arrayList16.remove(cj9Var2);
                                arrayList6.remove(i14);
                                i14--;
                                arrayList17.add(cj9Var2);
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
                                View view5 = ((cj9) arrayList19.get(0)).a;
                                if (!(view5 instanceof yd2) || (currentMessagesGroup = ((yd2) view5).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                    if (l21.a) {
                                        zf4.b("animate remove group impl with thanos");
                                    }
                                    arrayList15.addAll(arrayList19);
                                    wzb wzbVar = (wzb) bd2Var.U.run();
                                    for (int i16 = 0; i16 < arrayList19.size(); i16++) {
                                    }
                                    ArrayList arrayList20 = new ArrayList();
                                    i5 = i15;
                                    for (int i17 = 0; i17 < arrayList19.size(); i17++) {
                                        arrayList20.add(((cj9) arrayList19.get(i17)).a);
                                    }
                                    op1 op1Var = new op1(bd2Var, arrayList20, arrayList19, (byte) 17);
                                    uzb uzbVar = wzbVar.a;
                                    if (uzbVar != null) {
                                        uzbVar.d(arrayList20, op1Var);
                                        Choreographer.getInstance().postFrameCallback(wzbVar.b);
                                    } else {
                                        wzbVar.c.add(new vzb(arrayList20, op1Var));
                                    }
                                    arrayList14.add((View) arrayList20.get(0));
                                    bi9Var.I0();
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
                            hashMap = bd2Var.J;
                            if (i < size) {
                                break;
                            }
                            Object obj3 = arrayList6.get(i);
                            int i18 = i + 1;
                            cj9 cj9Var3 = (cj9) obj3;
                            boolean z15 = arrayList16.remove(cj9Var3) && z4;
                            if (l21.a) {
                                arrayList2 = arrayList6;
                                i3 = size;
                                zf4.b("animate remove impl ".concat(z15 ? " with thanos" : ""));
                            } else {
                                arrayList2 = arrayList6;
                                i3 = size;
                            }
                            View view6 = cj9Var3.a;
                            arrayList15.add(cj9Var3);
                            if (!z15 || (pm1Var = bd2Var.U) == null) {
                                i4 = i18;
                                z7 = z4;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 0.0f);
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                ofFloat.setDuration(bd2Var.d);
                                ofFloat.addListener(new wc2(bd2Var, view6, cj9Var3));
                                hashMap.put(cj9Var3, ofFloat);
                                ofFloat.start();
                            } else {
                                wzb wzbVar2 = (wzb) pm1Var.run();
                                i4 = i18;
                                op1 op1Var2 = new op1(bd2Var, view6, cj9Var3, (byte) 18);
                                uzb uzbVar2 = wzbVar2.a;
                                if (uzbVar2 != null) {
                                    uzbVar2.b(1.0f, view6, op1Var2);
                                    Choreographer.getInstance().postFrameCallback(wzbVar2.b);
                                } else {
                                    wzbVar2.c.add(new vzb(view6, op1Var2));
                                }
                                arrayList14.add(view6);
                                z7 = z4;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                            }
                            bi9Var.I0();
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
                            bd2Var.u.add(arrayList21);
                            arrayList7.clear();
                            q6 q6Var = new q6(bd2Var, arrayList21, z14, b);
                            if (!bd2Var.C || isEmpty9) {
                                q6Var.run();
                            } else {
                                View view7 = ((pe3) arrayList21.get(0)).a.a;
                                WeakHashMap weakHashMap = cvc.a;
                                view7.postOnAnimationDelayed(q6Var, 0L);
                            }
                        }
                        if (!z3) {
                            ArrayList arrayList22 = new ArrayList();
                            arrayList22.addAll(arrayList8);
                            bd2Var.v.add(arrayList22);
                            arrayList8.clear();
                            y4e y4eVar = new y4e((Object) bd2Var, (Object) arrayList22, false, (byte) 4);
                            if (!bd2Var.C || isEmpty9) {
                                y4eVar.run();
                            } else {
                                View view8 = ((oe3) arrayList22.get(0)).a.a;
                                WeakHashMap weakHashMap2 = cvc.a;
                                view8.postOnAnimationDelayed(y4eVar, 0L);
                            }
                        }
                        if (!isEmpty12) {
                            ArrayList arrayList23 = new ArrayList();
                            arrayList23.addAll(arrayList9);
                            arrayList9.clear();
                            Collections.sort(arrayList23, new wa((byte) 23));
                            int i19 = 0;
                            for (int size5 = arrayList23.size(); i19 < size5; size5 = i2) {
                                int i20 = i19 + 1;
                                cj9 cj9Var4 = (cj9) arrayList23.get(i19);
                                if (l21.a) {
                                    zf4.b("animate add impl");
                                }
                                View view9 = cj9Var4.a;
                                ArrayList arrayList24 = arrayList;
                                arrayList24.add(cj9Var4);
                                if (cj9Var4 == bd2Var.O) {
                                    view9.setAlpha(1.0f);
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                if (view9 instanceof yd2) {
                                    yd2 yd2Var3 = (yd2) view9;
                                    if (yd2Var3.getAnimationOffsetX() != 0.0f) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(yd2Var3, yd2Var3.de, yd2Var3.getAnimationOffsetX(), 0.0f));
                                    }
                                    yd2Var3.setPivotX(((yd2Var3.getBackgroundDrawableRight() - yd2Var3.getBackgroundDrawableLeft()) / 2.0f) + yd2Var3.getBackgroundDrawableLeft());
                                    view9.animate().translationY(0.0f).setDuration(bd2Var.c).start();
                                } else {
                                    view9.animate().translationX(0.0f).translationY(0.0f).setDuration(bd2Var.c).start();
                                }
                                long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view9.getBottom() / bi9Var.getMeasuredHeight()))) * 100.0f);
                                if (!(view9 instanceof yd2)) {
                                    i2 = size5;
                                } else if (cj9Var4 == bd2Var.O) {
                                    yb2 yb2Var = bd2Var.P;
                                    if (yb2Var != null) {
                                        yb2Var.h.setAlpha(0.0f);
                                    }
                                    bi9Var.setClipChildren(false);
                                    final yd2 yd2Var4 = (yd2) view9;
                                    View view10 = (View) bd2Var.P.getParent();
                                    float x = view10.getX() + bd2Var.P.getX() + bd2Var.P.h.getX();
                                    float y = view10.getY() + bd2Var.P.getY() + bd2Var.P.h.getY();
                                    float x2 = yd2Var4.getX() + bi9Var.getX() + yd2Var4.getPhotoImage().L0;
                                    float y2 = yd2Var4.getY() + bi9Var.getY() + yd2Var4.getPhotoImage().M0;
                                    final float width = bd2Var.P.h.getWidth();
                                    final float height = bd2Var.P.h.getHeight();
                                    final float f2 = yd2Var4.getPhotoImage().N0;
                                    final float f3 = yd2Var4.getPhotoImage().O0;
                                    final float f4 = x - x2;
                                    final float f5 = y - y2;
                                    final float f6 = yd2Var4.getPhotoImage().L0;
                                    final float f7 = yd2Var4.getPhotoImage().M0;
                                    yd2Var4.getTransitionParams().g0 = true;
                                    yd2Var4.getTransitionParams().K1 = true;
                                    yd2Var4.getPhotoImage().g0(f6 + f4, f6 + f5, width, height);
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uc2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            yd2 yd2Var5 = yd2.this;
                                            yd2Var5.getTransitionParams().L1 = floatValue;
                                            if (yd2Var5.getTransitionParams().L1 > 1.0f) {
                                                yd2Var5.getTransitionParams().L1 = 1.0f;
                                            }
                                            float f8 = 1.0f - floatValue;
                                            yd2Var5.getPhotoImage().g0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                            yd2Var5.invalidate();
                                        }
                                    });
                                    i2 = size5;
                                    bd2Var = this;
                                    ofFloat2.addListener(new vc2(bd2Var, yd2Var4, f6, f7, f2, f3));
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
                                    if (cj9Var4 != bd2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new wc2(bd2Var, cj9Var4, view9));
                                    hashMap.put(cj9Var4, animatorSet);
                                    animatorSet.start();
                                    i19 = i20;
                                    arrayList = arrayList24;
                                } else {
                                    i2 = size5;
                                    ac7 currentMessagesGroup2 = ((yd2) view9).getCurrentMessagesGroup();
                                    if (currentMessagesGroup2 != null) {
                                        Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                        HashMap hashMap2 = bd2Var.M;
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
                                if (cj9Var4 != bd2Var.O) {
                                }
                                animatorSet.addListener(new wc2(bd2Var, cj9Var4, view9));
                                hashMap.put(cj9Var4, animatorSet);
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
                    hashMap = bd2Var.J;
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
        ofFloat3.addUpdateListener(new a02(bd2Var, (byte) 7));
        ofFloat3.setDuration(bd2Var.d + 250);
        ofFloat3.start();
    }

    @Override // qe3, vxa
    public final void p(cj9 cj9Var) {
        R(cj9Var);
        View view = cj9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof yd2) {
            ((yd2) view).getTransitionParams().i = true;
        }
        this.q.add(cj9Var);
    }

    @Override // qe3, vxa
    public final boolean q(cj9 cj9Var, cj9 cj9Var2, mb9 mb9Var, int i, int i2, int i3, int i4) {
        if (cj9Var == cj9Var2) {
            return r(cj9Var, mb9Var, i, i2, i3, i4);
        }
        View view = cj9Var.a;
        float animationOffsetX = view instanceof yd2 ? ((yd2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(cj9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof yd2) {
            ((yd2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = cj9Var2.a;
        R(cj9Var2);
        if (view2 instanceof yd2) {
            ((yd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new oe3(cj9Var, cj9Var2, i, i2, i3, i4));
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
    @Override // qe3, vxa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(cj9 cj9Var, mb9 mb9Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        yd2 yd2Var;
        im1 im1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        ac7 ac7Var;
        int i7;
        boolean Y3;
        View view2 = cj9Var.a;
        if (view2 instanceof yd2) {
            yd2 yd2Var2 = (yd2) view2;
            translationX = i + ((int) yd2Var2.getAnimationOffsetX());
            i5 = yd2Var2.getTransitionParams().t2 != yd2Var2.getTopMediaOffset() ? (yd2Var2.getTransitionParams().t2 - yd2Var2.getTopMediaOffset()) + i2 : i2;
            yd2Var = yd2Var2;
            im1Var = null;
        } else if (view2 instanceof im1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            im1Var = (im1) view2;
            yd2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            yd2Var = null;
            im1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (yd2Var != null) {
            float f7 = yd2Var.getPhotoImage().L0;
            float f8 = yd2Var.getPhotoImage().M0;
            float f9 = yd2Var.getPhotoImage().N0;
            float f10 = yd2Var.getPhotoImage().O0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = yd2Var.getPhotoImage().X0[i9];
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
        R(cj9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        im1 im1Var2 = im1Var;
        ad2 ad2Var = new ad2(cj9Var, i8, translationY, i3, i4);
        if (yd2Var != null) {
            fe2 transitionParams = yd2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                yd2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = mb9Var instanceof zc2;
            bi9 bi9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = yd2Var.getPhotoImage();
                view = view2;
                zc2 zc2Var = (zc2) mb9Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || zc2Var.h == f || zc2Var.g == f) ? false : true;
                ad2Var.n = z3;
                if (z3) {
                    bi9Var.setClipChildren(false);
                    bi9Var.invalidate();
                    transitionParams.g0 = true;
                    if (yd2Var.getMessageObject().q4()) {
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
                    float f13 = zc2Var.e;
                    if (f12 == f13 && transitionParams.o0 == zc2Var.f && transitionParams.q0 == zc2Var.h && transitionParams.p0 == zc2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        ad2Var.n = false;
                    } else {
                        ad2Var.o = f13;
                        ad2Var.p = zc2Var.f;
                        ad2Var.q = zc2Var.g;
                        ad2Var.r = zc2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            zb7 zb7Var = currentMessagesGroup.m;
                            boolean z5 = zb7Var.o;
                            if (z4 != z5) {
                                zb7Var.n = z5 ? 1.0f : f;
                            }
                        }
                        if (transitionParams.C0) {
                            if (transitionParams.B0 == photoImage.X0) {
                                transitionParams.B0 = new int[4];
                                for (int i14 = 0; i14 < 4; i14++) {
                                    transitionParams.B0[i14] = photoImage.X0[i14];
                                }
                            }
                            photoImage.q0(iArr2);
                        }
                        yd2Var.I3(ad2Var.o, ad2Var.p, ad2Var.q, ad2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((Y3 = yd2Var.getMessageObject().Y3())) {
                        ad2Var.v = yd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ad2Var.u = yd2Var.getBackgroundDrawableTop() - rect.top;
                        if (yd2Var.d7 == transitionParams.F0) {
                            ad2Var.s = yd2Var.getBackgroundDrawableLeft() - rect.left;
                            ad2Var.t = yd2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (Y3) {
                            ad2Var.s = yd2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            ad2Var.t = yd2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        ad2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ad2Var.s;
                        transitionParams.i0 = -ad2Var.t;
                        transitionParams.k0 = -ad2Var.u;
                        transitionParams.j0 = -ad2Var.v;
                        bi9Var.setClipChildren(false);
                        bi9Var.invalidate();
                    } else {
                        ad2Var.v = yd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ad2Var.u = yd2Var.getBackgroundDrawableTop() - rect.top;
                        if (yd2Var.d7 == transitionParams.F0) {
                        }
                        ad2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ad2Var.s;
                        transitionParams.i0 = -ad2Var.t;
                        transitionParams.k0 = -ad2Var.u;
                        transitionParams.j0 = -ad2Var.v;
                        bi9Var.setClipChildren(false);
                        bi9Var.invalidate();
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
                    bi9 bi9Var2 = (bi9) view.getParent();
                    zb7 zb7Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < bi9Var2.getChildCount()) {
                        View childAt = bi9Var2.getChildAt(i15);
                        if (childAt instanceof yd2) {
                            yd2 yd2Var3 = (yd2) childAt;
                            if (yd2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !yd2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = yd2Var3.getBackgroundDrawableLeft() + yd2Var3.getLeft();
                                ac7Var = currentMessagesGroup;
                                int backgroundDrawableRight = yd2Var3.getBackgroundDrawableRight() + yd2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = yd2Var3.getBackgroundDrawableTop() + yd2Var3.getPaddingTop() + yd2Var3.getTop();
                                int backgroundDrawableBottom = yd2Var3.getBackgroundDrawableBottom() + yd2Var3.getPaddingTop() + yd2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (yd2Var3.getTransitionParams().w0 || zb7Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = ac7Var;
                            }
                        }
                        ac7Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = ac7Var;
                    }
                    zb7Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        ad2Var.j = false;
                        zb7Var2.j = false;
                    } else {
                        int i20 = (-i16) + zb7Var2.b;
                        ad2Var.f = i20;
                        int i21 = (-i17) + zb7Var2.d;
                        ad2Var.g = i21;
                        int i22 = (-i18) + zb7Var2.a;
                        ad2Var.h = i22;
                        int i23 = (-i19) + zb7Var2.c;
                        ad2Var.i = i23;
                        ad2Var.j = true;
                        zb7Var2.j = true;
                        zb7Var2.f = i20;
                        zb7Var2.h = i21;
                        zb7Var2.e = i22;
                        zb7Var2.g = i23;
                        zb7Var2.n = zb7Var2.o ? 1.0f : f;
                        bi9Var2.setClipChildren(false);
                        bi9Var2.invalidate();
                    }
                    zb7Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(yd2Var.getMessageObject().i1());
            HashMap hashMap = this.H;
            ac7 ac7Var2 = (ac7) hashMap.get(valueOf);
            if (ac7Var2 != null) {
                zb7 zb7Var3 = ac7Var2.m;
                hashMap.remove(Integer.valueOf(yd2Var.getMessageObject().i1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = yd2Var.getBackgroundDrawableLeft() + yd2Var.getLeft();
                    int backgroundDrawableRight2 = yd2Var.getBackgroundDrawableRight() + yd2Var.getLeft();
                    int backgroundDrawableTop2 = yd2Var.getBackgroundDrawableTop() + yd2Var.getPaddingTop() + yd2Var.getTop();
                    int backgroundDrawableBottom2 = yd2Var.getBackgroundDrawableBottom() + yd2Var.getPaddingTop() + yd2Var.getTop();
                    ad2Var.w = true;
                    transitionParams.x0 = true;
                    ad2Var.s = backgroundDrawableLeft2 - zb7Var3.a;
                    ad2Var.t = backgroundDrawableRight2 - zb7Var3.c;
                    ad2Var.u = backgroundDrawableTop2 - zb7Var3.b;
                    ad2Var.v = backgroundDrawableBottom2 - zb7Var3.d;
                    ad2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - yd2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-ad2Var.t) - yd2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-ad2Var.u) - yd2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-ad2Var.v) - yd2Var.getTranslationY());
                    transitionParams.D0 = true;
                    bi9Var.setClipChildren(false);
                    bi9Var.invalidate();
                } else {
                    zb7Var3.i = true;
                }
            }
            xb7 xb7Var = yd2Var.L;
            if (transitionParams.z0 != (yd2Var.F6 || yd2Var.J || (xb7Var != null && (xb7Var.l & 8) == 0 && yd2Var.K.i))) {
                z = true;
                ad2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            ad2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.L1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !ad2Var.n && !ad2Var.w && !ad2Var.j && !ad2Var.k && !ad2Var.l && !a) {
                v(cj9Var);
                return false;
            }
        } else if (im1Var2 != null) {
            hm1 transitionParams2 = im1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean z7 = transitionParams2.a && transitionParams2.d.a0.a();
            ad2Var.m = z7;
            if (z7) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !z7) {
                v(cj9Var);
                return false;
            }
        } else if (view2 instanceof lr0) {
            ((lr0) view2).setAnimating(true);
        } else if (view2 instanceof hoc) {
            ((hoc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(cj9Var);
            return false;
        }
        this.r.add(ad2Var);
        F();
        return true;
    }

    @Override // qe3, vxa
    public final void s(cj9 cj9Var, mb9 mb9Var) {
        if (l21.a) {
            zf4.b("animate remove");
        }
        super.s(cj9Var, mb9Var);
        View view = cj9Var.a;
        if (mb9Var != null) {
            int i = mb9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - mb9Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof yd2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            yd2 yd2Var = (yd2) view;
            if (left != 0) {
                yd2Var.setAnimationOffsetX(-left);
            }
            if (mb9Var instanceof zc2) {
                zc2 zc2Var = (zc2) mb9Var;
                yd2Var.I3(zc2Var.e, zc2Var.f, zc2Var.g, zc2Var.h);
            }
        }
    }
}
