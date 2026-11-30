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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class ib2 extends ic3 {
    public static final t43 V = new t43(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final cv1 F;
    public final l99 G;
    public boolean N;
    public na9 O;
    public fa2 P;
    public boolean Q;
    public final kqb R;
    public yo1 T;
    public hl1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public ib2(cv1 cv1Var, l99 l99Var, kqb kqbVar) {
        this.R = kqbVar;
        this.F = cv1Var;
        this.G = l99Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override // ic3
    public final void B(gc3 gc3Var) {
        ib2 ib2Var;
        gc3 gc3Var2;
        na9 na9Var = gc3Var.a;
        View view = na9Var == null ? null : na9Var.a;
        na9 na9Var2 = gc3Var.b;
        View view2 = na9Var2 != null ? na9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(gc3Var.a);
            duration.translationX(gc3Var.e - gc3Var.c);
            duration.translationY(gc3Var.f - gc3Var.d);
            ib2Var = this;
            gc3Var2 = gc3Var;
            duration.alpha(0.0f).setListener(new fb2(ib2Var, gc3Var2, duration, view, (byte) 0)).start();
        } else {
            ib2Var = this;
            gc3Var2 = gc3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(gc3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new fb2(ib2Var, gc3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // ic3
    public final void C(na9 na9Var, hc3 hc3Var) {
        S(na9Var, hc3Var, false);
    }

    @Override // ic3
    public final boolean J(gc3 gc3Var, na9 na9Var) {
        xpb xpbVar;
        if (g11.a) {
            yc4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(na9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = na9Var.a;
        if (this.K.contains(view) && (xpbVar = (xpb) this.U.run()) != null) {
            xpbVar.a(view);
        }
        if (gc3Var.b == na9Var) {
            gc3Var.b = null;
        } else {
            if (gc3Var.a != na9Var) {
                return false;
            }
            gc3Var.a = null;
        }
        W(view);
        d(na9Var);
        return true;
    }

    @Override // ic3
    public final long L() {
        return 0L;
    }

    @Override // ic3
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
    public final void S(final na9 na9Var, hc3 hc3Var, boolean z) {
        na9 na9Var2;
        lc2 lc2Var;
        int i;
        ec2 ec2Var;
        boolean z2;
        float f;
        boolean z3;
        final hb2 hb2Var;
        final ec2 ec2Var2;
        lc2 lc2Var2;
        final byte b;
        final lc2 lc2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = hc3Var.c;
        int i3 = hc3Var.e;
        View view = na9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(na9Var);
        final hb2 hb2Var2 = (hb2) hc3Var;
        if (this.F != null) {
            if (view instanceof eq0) {
                eq0 eq0Var = (eq0) view;
                float translationY = eq0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new eb2(this, eq0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof xdc) {
                xdc xdcVar = (xdc) view;
                float translationY2 = xdcVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new eb2(this, xdcVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            na9Var2 = na9Var;
            if (z) {
                t43 t43Var = this.o;
                if (t43Var != null) {
                    animatorSet.setInterpolator(t43Var);
                }
            } else {
                animatorSet.setInterpolator(t43.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new gq1(this, na9Var2, i4, view));
            animatorSet.start();
            this.J.put(na9Var2, animatorSet);
        }
        if (view instanceof ec2) {
            final ec2 ec2Var3 = (ec2) view;
            final lc2 transitionParams = ec2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(ec2Var3, ec2Var3.yd, 0.0f));
            if (hb2Var2.n) {
                ec2Var3.x3(hb2Var2.o, hb2Var2.p, hb2Var2.q, hb2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = ec2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : ec2Var3.getCurrentMessagesGroup().m.n;
                final float f22 = ec2Var3.getCurrentMessagesGroup() == null ? ec2Var3.f2() : ec2Var3.getCurrentMessagesGroup().c;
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
                        iArr[i5] = ec2Var3.getPhotoImage().X0[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: xa2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        hb2 hb2Var3 = hb2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = hb2Var3.o * f3;
                        lc2 lc2Var4 = transitionParams;
                        float f5 = (lc2Var4.n0 * floatValue) + f4;
                        float f6 = (lc2Var4.o0 * floatValue) + (hb2Var3.p * f3);
                        float f7 = (lc2Var4.p0 * floatValue) + (hb2Var3.q * f3);
                        float f8 = (lc2Var4.q0 * floatValue) + (hb2Var3.r * f3);
                        boolean z5 = z4;
                        ec2 ec2Var4 = ec2Var3;
                        if (z5) {
                            float f9 = (f22 * floatValue) + (f2 * f3);
                            lc2Var4.v0 = f9;
                            if (ec2Var4.getCurrentMessagesGroup() != null) {
                                ec2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (lc2Var4.C0) {
                            ImageReceiver photoImage = ec2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = lc2Var4.B0;
                            photoImage.r0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        ec2Var4.x3(f5, f6, f7, f8);
                        na9Var.a.invalidate();
                    }
                };
                lc2Var = transitionParams;
                ec2Var = ec2Var3;
                na9Var2 = na9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                lc2Var = transitionParams;
                i = 2;
                ec2Var = ec2Var3;
                na9Var2 = na9Var;
                z2 = false;
            }
            if (hb2Var2.v == 0 && hb2Var2.t == 0 && hb2Var2.u == 0 && hb2Var2.s == 0) {
                f = 0.0f;
                lc2Var.l0 = 0.0f;
                lc2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                l99 l99Var = this.G;
                l99Var.setClipChildren(z2);
                l99Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = hb2Var2.l;
                int i7 = hb2Var2.s;
                if (z5) {
                    lc2Var.l0 = -i7;
                    lc2Var.m0 = -hb2Var2.t;
                } else {
                    lc2Var.l0 = (-i7) - ec2Var.getAnimationOffsetX();
                    lc2Var.m0 = (-hb2Var2.t) - ec2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new mk(hb2Var2, lc2Var, ec2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            t57 currentMessagesGroup = ec2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                hb2Var2.j = z3;
            }
            if (hb2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                lc2 lc2Var4 = lc2Var;
                final s57 s57Var = currentMessagesGroup.m;
                final l99 l99Var2 = (l99) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                lc2Var2 = lc2Var4;
                final float f4 = f;
                hb2Var = hb2Var2;
                ec2Var2 = ec2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ya2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        hb2 hb2Var3 = hb2Var;
                        s57 s57Var2 = s57.this;
                        s57Var2.f = hb2Var3.f * floatValue;
                        s57Var2.h = hb2Var3.g * floatValue;
                        s57Var2.e = hb2Var3.h * floatValue;
                        s57Var2.g = hb2Var3.i * floatValue;
                        if (z6) {
                            s57Var2.n = me4.A(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        l99 l99Var3 = l99Var2;
                        if (l99Var3 != null) {
                            l99Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new lb1((Object) s57Var, (byte) 21));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                hb2Var = hb2Var2;
                ec2Var2 = ec2Var;
                lc2Var2 = lc2Var;
                b = 0;
            }
            if (hb2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                lc2Var3 = lc2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: za2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        ec2 ec2Var4 = ec2Var2;
                        lc2 lc2Var5 = lc2Var3;
                        switch (b4) {
                            case 0:
                                lc2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                ec2Var4.invalidate();
                                break;
                            default:
                                lc2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                ec2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                lc2Var3 = lc2Var2;
            }
            if (hb2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                lc2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: za2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        ec2 ec2Var4 = ec2Var2;
                        lc2 lc2Var5 = lc2Var3;
                        switch (b4) {
                            case 0:
                                lc2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                ec2Var4.invalidate();
                                break;
                            default:
                                lc2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                ec2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            na9Var2 = na9Var;
            if (view instanceof fl1) {
                fl1 fl1Var = (fl1) view;
                el1 transitionParams2 = fl1Var.getTransitionParams();
                if (hb2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new kk(transitionParams2, fl1Var, (byte) 9));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new gq1(this, na9Var2, i4, view));
        animatorSet.start();
        this.J.put(na9Var2, animatorSet);
    }

    public final void T() {
        xpb xpbVar;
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
        if (this.K.isEmpty() || (xpbVar = (xpb) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = xpbVar.c;
        if (xpbVar.e) {
            return;
        }
        xpbVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            wpb wpbVar = (wpb) obj2;
            Runnable runnable = wpbVar.d;
            if (runnable != null) {
                xpb.b(runnable);
                wpbVar.d = null;
            }
        }
        arrayList2.clear();
        vpb vpbVar = xpbVar.a;
        if (vpbVar != null) {
            vpbVar.g();
        }
        Runnable runnable2 = xpbVar.d;
        if (runnable2 != null) {
            xpbVar.d = null;
            xpb.b(runnable2);
        }
    }

    public final void U(t57 t57Var) {
        if (t57Var == null) {
            return;
        }
        ArrayList arrayList = t57Var.d;
        s57 s57Var = t57Var.m;
        if (arrayList.size() == 0) {
            s57Var.i = true;
            return;
        }
        if (s57Var.b == 0 && s57Var.d == 0 && s57Var.a == 0 && s57Var.c == 0) {
            l99 l99Var = this.G;
            int childCount = l99Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = l99Var.getChildAt(i);
                if (childAt instanceof ec2) {
                    ec2 ec2Var = (ec2) childAt;
                    y57 messageObject = ec2Var.getMessageObject();
                    if (ec2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        s57Var.b = ec2Var.getBackgroundDrawableTop() + ec2Var.getPaddingTop() + ec2Var.getTop();
                        s57Var.d = ec2Var.getBackgroundDrawableBottom() + ec2Var.getPaddingTop() + ec2Var.getTop();
                        s57Var.a = ec2Var.getBackgroundDrawableLeft() + ec2Var.getLeft();
                        s57Var.c = ec2Var.getBackgroundDrawableRight() + ec2Var.getLeft();
                        s57Var.o = ec2Var.f2();
                        s57Var.k = ec2Var.L2();
                        s57Var.l = ec2Var.K2();
                        s57Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(t57Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof eq0;
        l99 l99Var = this.G;
        if (z) {
            int measuredHeight = (l99Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((eq0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof xdc) {
            int measuredHeight2 = (l99Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((xdc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof ec2) {
            ec2 ec2Var = (ec2) view;
            ec2Var.getTransitionParams().e();
            ec2Var.setAnimationOffsetX(0.0f);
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
        na9 U;
        if (this.N || (U = this.G.U(view)) == null) {
            return false;
        }
        return this.q.contains(U) || this.y.contains(U);
    }

    public final boolean Z(View view) {
        na9 U = this.G.U(view);
        if (U != null) {
            return this.p.contains(U) || this.A.contains(U);
        }
        return false;
    }

    @Override // ooa, w99
    public final boolean a(na9 na9Var, u29 u29Var, u29 u29Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(na9Var, u29Var, u29Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((na9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((na9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((na9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override // ic3, w99
    public final void f(na9 na9Var) {
        xpb xpbVar;
        Animator animator = (Animator) this.J.remove(na9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = na9Var.a;
        if (this.K.contains(view) && (xpbVar = (xpb) this.U.run()) != null) {
            xpbVar.a(view);
        }
        super.f(na9Var);
        W(view);
    }

    @Override // ic3, w99
    public void g() {
        if (g11.a) {
            yc4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((t57) obj).m.p = false;
        }
        arrayList.clear();
        T();
        fa2 fa2Var = this.P;
        if (fa2Var != null) {
            fa2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            hc3 hc3Var = (hc3) arrayList2.get(size2);
            W(hc3Var.a.a);
            v(hc3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            na9 na9Var = (na9) arrayList3.get(size3);
            W(na9Var.a);
            d(na9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            na9 na9Var2 = (na9) arrayList4.get(size4);
            W(na9Var2.a);
            u(na9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((gc3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    hc3 hc3Var2 = (hc3) arrayList7.get(size7);
                    W(hc3Var2.a.a);
                    v(hc3Var2.a);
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
                    na9 na9Var3 = (na9) arrayList9.get(size9);
                    W(na9Var3.a);
                    u(na9Var3);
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
                    I((gc3) arrayList11.get(size11));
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

    @Override // w99
    public final long i() {
        return 250L;
    }

    @Override // w99
    public final long j() {
        return 250L;
    }

    @Override // w99
    public final u29 l(ka9 ka9Var, na9 na9Var, int i, List list) {
        u29 l = super.l(ka9Var, na9Var, i, list);
        View view = na9Var.a;
        if (!(view instanceof ec2)) {
            return l;
        }
        gb2 gb2Var = new gb2((byte) 4);
        gb2Var.b = l.b;
        gb2Var.c = l.c;
        lc2 transitionParams = ((ec2) view).getTransitionParams();
        gb2Var.e = transitionParams.b;
        gb2Var.f = transitionParams.c;
        gb2Var.g = transitionParams.d;
        gb2Var.h = transitionParams.e;
        return gb2Var;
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
    @Override // ic3, w99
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
        t57 currentMessagesGroup;
        boolean z8;
        boolean z9;
        ArrayList arrayList5;
        boolean z10;
        y57 messageObject;
        yo1 yo1Var;
        int i6;
        int i7;
        boolean z11;
        cv1 cv1Var;
        Runnable runnable;
        x77 x77Var;
        int i8;
        ib2 ib2Var = this;
        ArrayList arrayList6 = ib2Var.p;
        boolean isEmpty = arrayList6.isEmpty();
        ArrayList arrayList7 = ib2Var.r;
        boolean isEmpty2 = arrayList7.isEmpty();
        ArrayList arrayList8 = ib2Var.s;
        boolean isEmpty3 = arrayList8.isEmpty();
        ArrayList arrayList9 = ib2Var.q;
        boolean isEmpty4 = arrayList9.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z12 = ib2Var.N;
        l99 l99Var = ib2Var.G;
        byte b = 1;
        if (z12) {
            z = false;
            for (0; i8 < arrayList9.size(); i8 + 1) {
                if (ib2Var.Q) {
                    i8 = ((na9) arrayList9.get(i8)).c() != (l99Var.getAdapter() == null ? 0 : l99Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((na9) arrayList9.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        ib2Var.V();
        ArrayList arrayList10 = ib2Var.y;
        float f = 1.0f;
        if (z) {
            boolean isEmpty5 = arrayList6.isEmpty();
            boolean isEmpty6 = arrayList7.isEmpty();
            boolean isEmpty7 = arrayList8.isEmpty();
            boolean isEmpty8 = arrayList9.isEmpty();
            if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                int i9 = 0;
                for (0; i6 < arrayList9.size(); i6 + 1) {
                    View view = ((na9) arrayList9.get(i6)).a;
                    if (view instanceof ec2) {
                        ec2 ec2Var = (ec2) view;
                        i6 = (ec2Var.getCurrentPosition() != null && (ec2Var.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                    }
                    i9 += ((na9) arrayList9.get(i6)).a.getHeight();
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList6.get(i10);
                    i10++;
                    ib2Var.D((na9) obj);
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
                        hc3 hc3Var = (hc3) obj2;
                        ib2Var.S(hc3Var.a, hc3Var, false);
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
                        na9 na9Var = (na9) arrayList12.get(i12);
                        View view2 = na9Var.a;
                        ViewPropertyAnimator animate = view2.animate();
                        arrayList10.add(na9Var);
                        view2.setTranslationY(i9);
                        View view3 = na9Var.a;
                        view3.setScaleX(f);
                        view3.setScaleY(f);
                        ec2 ec2Var2 = view3 instanceof ec2 ? (ec2) view3 : null;
                        if (ec2Var2 == null || !ec2Var2.getTransitionParams().y0) {
                            view3.setAlpha(f);
                        }
                        cv1 cv1Var2 = ib2Var.F;
                        if (cv1Var2 != null) {
                            ArrayList arrayList13 = cv1Var2.K4;
                            if (ec2Var2 != null && arrayList13.contains(ec2Var2.getMessageObject())) {
                                arrayList13.remove(ec2Var2.getMessageObject());
                                pr1 pr1Var = cv1Var2.a0;
                                if (pr1Var.g0 == null || !((x77Var = pr1Var.M0) == null || x77Var.u0)) {
                                    i7 = size4;
                                } else {
                                    i7 = size4;
                                    if (System.currentTimeMillis() - pr1Var.N0 > 300) {
                                        z11 = true;
                                        pr1Var.N0 = -1L;
                                        if (z11) {
                                            if (y57.Q4(ec2Var2.getMessageObject().k)) {
                                                if (Math.abs(view2.getTranslationY()) < view2.getMeasuredHeight() * 3.0f) {
                                                    new sqc(ec2Var2, cv1Var2.a0, ib2Var.G, cv1Var2.ka, ib2Var.R).f.start();
                                                }
                                            } else if (kha.o() != 0 && Math.abs(view2.getTranslationY()) < l99Var.getMeasuredHeight()) {
                                                cv1Var = cv1Var2;
                                                ValueAnimator valueAnimator = new znb(ec2Var2, cv1Var2, ib2Var.G, cv1Var2.ka, ib2Var.R).d;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                                pr1 pr1Var2 = cv1Var.a0;
                                                runnable = pr1Var2.g0;
                                                if (runnable != null) {
                                                    gl.r(runnable);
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
                                        animate.translationY(0.0f).setDuration(250L).setInterpolator(ib2Var.o).setListener(new db2((Object) ib2Var, (Object) na9Var, view2, (Object) animate, (byte) 0)).start();
                                        i9 = i9;
                                        i12 = i13;
                                        f = 1.0f;
                                    }
                                }
                                z11 = false;
                                pr1Var.N0 = -1L;
                                if (z11) {
                                }
                                animate.translationY(0.0f).setDuration(250L).setInterpolator(ib2Var.o).setListener(new db2((Object) ib2Var, (Object) na9Var, view2, (Object) animate, (byte) 0)).start();
                                i9 = i9;
                                i12 = i13;
                                f = 1.0f;
                            }
                        }
                        i7 = size4;
                        animate.translationY(0.0f).setDuration(250L).setInterpolator(ib2Var.o).setListener(new db2((Object) ib2Var, (Object) na9Var, view2, (Object) animate, (byte) 0)).start();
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
                boolean z13 = (ib2Var.U == null || (yo1Var = ib2Var.T) == null || !((Boolean) yo1Var.run()).booleanValue()) ? false : true;
                ArrayList arrayList14 = ib2Var.K;
                ArrayList arrayList15 = ib2Var.A;
                ArrayList arrayList16 = ib2Var.S;
                if (z13) {
                    LongSparseArray longSparseArray = null;
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        na9 na9Var2 = (na9) arrayList6.get(i14);
                        if (arrayList16.contains(na9Var2)) {
                            z8 = isEmpty10;
                            View view4 = na9Var2.a;
                            z9 = isEmpty11;
                            if ((view4 instanceof ec2) && ((ec2) view4).getCurrentMessagesGroup() != null && (messageObject = ((ec2) na9Var2.a).getMessageObject()) != null && messageObject.c1() != 0) {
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
                                arrayList16.remove(na9Var2);
                                arrayList6.remove(i14);
                                i14--;
                                arrayList17.add(na9Var2);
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
                                View view5 = ((na9) arrayList19.get(0)).a;
                                if (!(view5 instanceof ec2) || (currentMessagesGroup = ((ec2) view5).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                    if (g11.a) {
                                        yc4.b("animate remove group impl with thanos");
                                    }
                                    arrayList15.addAll(arrayList19);
                                    xpb xpbVar = (xpb) ib2Var.U.run();
                                    for (int i16 = 0; i16 < arrayList19.size(); i16++) {
                                    }
                                    ArrayList arrayList20 = new ArrayList();
                                    i5 = i15;
                                    for (int i17 = 0; i17 < arrayList19.size(); i17++) {
                                        arrayList20.add(((na9) arrayList19.get(i17)).a);
                                    }
                                    qn1 qn1Var = new qn1(ib2Var, arrayList20, arrayList19, (byte) 20);
                                    vpb vpbVar = xpbVar.a;
                                    if (vpbVar != null) {
                                        vpbVar.d(arrayList20, qn1Var);
                                        Choreographer.getInstance().postFrameCallback(xpbVar.b);
                                    } else {
                                        xpbVar.c.add(new wpb(arrayList20, qn1Var));
                                    }
                                    arrayList14.add((View) arrayList20.get(0));
                                    l99Var.F0();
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
                            hashMap = ib2Var.J;
                            if (i < size) {
                                break;
                            }
                            Object obj3 = arrayList6.get(i);
                            int i18 = i + 1;
                            na9 na9Var3 = (na9) obj3;
                            boolean z15 = arrayList16.remove(na9Var3) && z4;
                            if (g11.a) {
                                arrayList2 = arrayList6;
                                i3 = size;
                                yc4.b("animate remove impl ".concat(z15 ? " with thanos" : ""));
                            } else {
                                arrayList2 = arrayList6;
                                i3 = size;
                            }
                            View view6 = na9Var3.a;
                            arrayList15.add(na9Var3);
                            if (!z15 || (hl1Var = ib2Var.U) == null) {
                                i4 = i18;
                                z7 = z4;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 0.0f);
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                ofFloat.setDuration(ib2Var.d);
                                ofFloat.addListener(new cb2(ib2Var, view6, na9Var3));
                                hashMap.put(na9Var3, ofFloat);
                                ofFloat.start();
                            } else {
                                xpb xpbVar2 = (xpb) hl1Var.run();
                                i4 = i18;
                                qn1 qn1Var2 = new qn1(ib2Var, view6, na9Var3, (byte) 21);
                                vpb vpbVar2 = xpbVar2.a;
                                if (vpbVar2 != null) {
                                    vpbVar2.b(1.0f, view6, qn1Var2);
                                    Choreographer.getInstance().postFrameCallback(xpbVar2.b);
                                } else {
                                    xpbVar2.c.add(new wpb(view6, qn1Var2));
                                }
                                arrayList14.add(view6);
                                z7 = z4;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                            }
                            l99Var.F0();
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
                            ib2Var.u.add(arrayList21);
                            arrayList7.clear();
                            p6 p6Var = new p6(ib2Var, arrayList21, z14, b);
                            if (!ib2Var.C || isEmpty9) {
                                p6Var.run();
                            } else {
                                View view7 = ((hc3) arrayList21.get(0)).a.a;
                                WeakHashMap weakHashMap = zjc.a;
                                view7.postOnAnimationDelayed(p6Var, 0L);
                            }
                        }
                        if (!z3) {
                            ArrayList arrayList22 = new ArrayList();
                            arrayList22.addAll(arrayList8);
                            ib2Var.v.add(arrayList22);
                            arrayList8.clear();
                            ftd ftdVar = new ftd((Object) ib2Var, (Object) arrayList22, false, (byte) 4);
                            if (!ib2Var.C || isEmpty9) {
                                ftdVar.run();
                            } else {
                                View view8 = ((gc3) arrayList22.get(0)).a.a;
                                WeakHashMap weakHashMap2 = zjc.a;
                                view8.postOnAnimationDelayed(ftdVar, 0L);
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
                                na9 na9Var4 = (na9) arrayList23.get(i19);
                                if (g11.a) {
                                    yc4.b("animate add impl");
                                }
                                View view9 = na9Var4.a;
                                ArrayList arrayList24 = arrayList;
                                arrayList24.add(na9Var4);
                                if (na9Var4 == ib2Var.O) {
                                    view9.setAlpha(1.0f);
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                if (view9 instanceof ec2) {
                                    ec2 ec2Var3 = (ec2) view9;
                                    if (ec2Var3.getAnimationOffsetX() != 0.0f) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(ec2Var3, ec2Var3.yd, ec2Var3.getAnimationOffsetX(), 0.0f));
                                    }
                                    ec2Var3.setPivotX(((ec2Var3.getBackgroundDrawableRight() - ec2Var3.getBackgroundDrawableLeft()) / 2.0f) + ec2Var3.getBackgroundDrawableLeft());
                                    view9.animate().translationY(0.0f).setDuration(ib2Var.c).start();
                                } else {
                                    view9.animate().translationX(0.0f).translationY(0.0f).setDuration(ib2Var.c).start();
                                }
                                long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view9.getBottom() / l99Var.getMeasuredHeight()))) * 100.0f);
                                if (!(view9 instanceof ec2)) {
                                    i2 = size5;
                                } else if (na9Var4 == ib2Var.O) {
                                    fa2 fa2Var = ib2Var.P;
                                    if (fa2Var != null) {
                                        fa2Var.h.setAlpha(0.0f);
                                    }
                                    l99Var.setClipChildren(false);
                                    final ec2 ec2Var4 = (ec2) view9;
                                    View view10 = (View) ib2Var.P.getParent();
                                    float x = view10.getX() + ib2Var.P.getX() + ib2Var.P.h.getX();
                                    float y = view10.getY() + ib2Var.P.getY() + ib2Var.P.h.getY();
                                    float x2 = ec2Var4.getX() + l99Var.getX() + ec2Var4.getPhotoImage().L0;
                                    float y2 = ec2Var4.getY() + l99Var.getY() + ec2Var4.getPhotoImage().M0;
                                    final float width = ib2Var.P.h.getWidth();
                                    final float height = ib2Var.P.h.getHeight();
                                    final float f2 = ec2Var4.getPhotoImage().N0;
                                    final float f3 = ec2Var4.getPhotoImage().O0;
                                    final float f4 = x - x2;
                                    final float f5 = y - y2;
                                    final float f6 = ec2Var4.getPhotoImage().L0;
                                    final float f7 = ec2Var4.getPhotoImage().M0;
                                    ec2Var4.getTransitionParams().g0 = true;
                                    ec2Var4.getTransitionParams().K1 = true;
                                    ec2Var4.getPhotoImage().i0(f6 + f4, f6 + f5, width, height);
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ab2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            ec2 ec2Var5 = ec2.this;
                                            ec2Var5.getTransitionParams().L1 = floatValue;
                                            if (ec2Var5.getTransitionParams().L1 > 1.0f) {
                                                ec2Var5.getTransitionParams().L1 = 1.0f;
                                            }
                                            float f8 = 1.0f - floatValue;
                                            ec2Var5.getPhotoImage().i0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                            ec2Var5.invalidate();
                                        }
                                    });
                                    i2 = size5;
                                    ib2Var = this;
                                    ofFloat2.addListener(new bb2(ib2Var, ec2Var4, f6, f7, f2, f3));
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
                                    if (na9Var4 != ib2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new cb2(ib2Var, na9Var4, view9));
                                    hashMap.put(na9Var4, animatorSet);
                                    animatorSet.start();
                                    i19 = i20;
                                    arrayList = arrayList24;
                                } else {
                                    i2 = size5;
                                    t57 currentMessagesGroup2 = ((ec2) view9).getCurrentMessagesGroup();
                                    if (currentMessagesGroup2 != null) {
                                        Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                        HashMap hashMap2 = ib2Var.M;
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
                                if (na9Var4 != ib2Var.O) {
                                }
                                animatorSet.addListener(new cb2(ib2Var, na9Var4, view9));
                                hashMap.put(na9Var4, animatorSet);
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
                    hashMap = ib2Var.J;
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
        ofFloat3.addUpdateListener(new dz1(ib2Var, (byte) 5));
        ofFloat3.setDuration(ib2Var.d + 250);
        ofFloat3.start();
    }

    @Override // ic3, ooa
    public final void p(na9 na9Var) {
        R(na9Var);
        View view = na9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof ec2) {
            ((ec2) view).getTransitionParams().i = true;
        }
        this.q.add(na9Var);
    }

    @Override // ic3, ooa
    public final boolean q(na9 na9Var, na9 na9Var2, u29 u29Var, int i, int i2, int i3, int i4) {
        if (na9Var == na9Var2) {
            return r(na9Var, u29Var, i, i2, i3, i4);
        }
        View view = na9Var.a;
        float animationOffsetX = view instanceof ec2 ? ((ec2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(na9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof ec2) {
            ((ec2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = na9Var2.a;
        R(na9Var2);
        if (view2 instanceof ec2) {
            ((ec2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new gc3(na9Var, na9Var2, i, i2, i3, i4));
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
    @Override // ic3, ooa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(na9 na9Var, u29 u29Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        ec2 ec2Var;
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
        t57 t57Var;
        int i7;
        boolean O3;
        View view2 = na9Var.a;
        if (view2 instanceof ec2) {
            ec2 ec2Var2 = (ec2) view2;
            translationX = i + ((int) ec2Var2.getAnimationOffsetX());
            i5 = ec2Var2.getTransitionParams().t2 != ec2Var2.getTopMediaOffset() ? (ec2Var2.getTransitionParams().t2 - ec2Var2.getTopMediaOffset()) + i2 : i2;
            ec2Var = ec2Var2;
            fl1Var = null;
        } else if (view2 instanceof fl1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            fl1Var = (fl1) view2;
            ec2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            ec2Var = null;
            fl1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (ec2Var != null) {
            float f7 = ec2Var.getPhotoImage().L0;
            float f8 = ec2Var.getPhotoImage().M0;
            float f9 = ec2Var.getPhotoImage().N0;
            float f10 = ec2Var.getPhotoImage().O0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = ec2Var.getPhotoImage().X0[i9];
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
        R(na9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        fl1 fl1Var2 = fl1Var;
        hb2 hb2Var = new hb2(na9Var, i8, translationY, i3, i4);
        if (ec2Var != null) {
            lc2 transitionParams = ec2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            t57 currentMessagesGroup = ec2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                ec2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = u29Var instanceof gb2;
            l99 l99Var = this.G;
            if (z2) {
                ImageReceiver photoImage = ec2Var.getPhotoImage();
                view = view2;
                gb2 gb2Var = (gb2) u29Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || gb2Var.h == f || gb2Var.g == f) ? false : true;
                hb2Var.n = z3;
                if (z3) {
                    l99Var.setClipChildren(false);
                    l99Var.invalidate();
                    transitionParams.g0 = true;
                    if (ec2Var.getMessageObject().g4()) {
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
                    float f13 = gb2Var.e;
                    if (f12 == f13 && transitionParams.o0 == gb2Var.f && transitionParams.q0 == gb2Var.h && transitionParams.p0 == gb2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        hb2Var.n = false;
                    } else {
                        hb2Var.o = f13;
                        hb2Var.p = gb2Var.f;
                        hb2Var.q = gb2Var.g;
                        hb2Var.r = gb2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            s57 s57Var = currentMessagesGroup.m;
                            boolean z5 = s57Var.o;
                            if (z4 != z5) {
                                s57Var.n = z5 ? 1.0f : f;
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
                        ec2Var.x3(hb2Var.o, hb2Var.p, hb2Var.q, hb2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((O3 = ec2Var.getMessageObject().O3())) {
                        hb2Var.v = ec2Var.getBackgroundDrawableBottom() - rect.bottom;
                        hb2Var.u = ec2Var.getBackgroundDrawableTop() - rect.top;
                        if (ec2Var.Y6 == transitionParams.F0) {
                            hb2Var.s = ec2Var.getBackgroundDrawableLeft() - rect.left;
                            hb2Var.t = ec2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (O3) {
                            hb2Var.s = ec2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            hb2Var.t = ec2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        hb2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -hb2Var.s;
                        transitionParams.i0 = -hb2Var.t;
                        transitionParams.k0 = -hb2Var.u;
                        transitionParams.j0 = -hb2Var.v;
                        l99Var.setClipChildren(false);
                        l99Var.invalidate();
                    } else {
                        hb2Var.v = ec2Var.getBackgroundDrawableBottom() - rect.bottom;
                        hb2Var.u = ec2Var.getBackgroundDrawableTop() - rect.top;
                        if (ec2Var.Y6 == transitionParams.F0) {
                        }
                        hb2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -hb2Var.s;
                        transitionParams.i0 = -hb2Var.t;
                        transitionParams.k0 = -hb2Var.u;
                        transitionParams.j0 = -hb2Var.v;
                        l99Var.setClipChildren(false);
                        l99Var.invalidate();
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
                    l99 l99Var2 = (l99) view.getParent();
                    s57 s57Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < l99Var2.getChildCount()) {
                        View childAt = l99Var2.getChildAt(i15);
                        if (childAt instanceof ec2) {
                            ec2 ec2Var3 = (ec2) childAt;
                            if (ec2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !ec2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = ec2Var3.getBackgroundDrawableLeft() + ec2Var3.getLeft();
                                t57Var = currentMessagesGroup;
                                int backgroundDrawableRight = ec2Var3.getBackgroundDrawableRight() + ec2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = ec2Var3.getBackgroundDrawableTop() + ec2Var3.getPaddingTop() + ec2Var3.getTop();
                                int backgroundDrawableBottom = ec2Var3.getBackgroundDrawableBottom() + ec2Var3.getPaddingTop() + ec2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (ec2Var3.getTransitionParams().w0 || s57Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = t57Var;
                            }
                        }
                        t57Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = t57Var;
                    }
                    s57Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        hb2Var.j = false;
                        s57Var2.j = false;
                    } else {
                        int i20 = (-i16) + s57Var2.b;
                        hb2Var.f = i20;
                        int i21 = (-i17) + s57Var2.d;
                        hb2Var.g = i21;
                        int i22 = (-i18) + s57Var2.a;
                        hb2Var.h = i22;
                        int i23 = (-i19) + s57Var2.c;
                        hb2Var.i = i23;
                        hb2Var.j = true;
                        s57Var2.j = true;
                        s57Var2.f = i20;
                        s57Var2.h = i21;
                        s57Var2.e = i22;
                        s57Var2.g = i23;
                        s57Var2.n = s57Var2.o ? 1.0f : f;
                        l99Var2.setClipChildren(false);
                        l99Var2.invalidate();
                    }
                    s57Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(ec2Var.getMessageObject().e1());
            HashMap hashMap = this.H;
            t57 t57Var2 = (t57) hashMap.get(valueOf);
            if (t57Var2 != null) {
                s57 s57Var3 = t57Var2.m;
                hashMap.remove(Integer.valueOf(ec2Var.getMessageObject().e1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = ec2Var.getBackgroundDrawableLeft() + ec2Var.getLeft();
                    int backgroundDrawableRight2 = ec2Var.getBackgroundDrawableRight() + ec2Var.getLeft();
                    int backgroundDrawableTop2 = ec2Var.getBackgroundDrawableTop() + ec2Var.getPaddingTop() + ec2Var.getTop();
                    int backgroundDrawableBottom2 = ec2Var.getBackgroundDrawableBottom() + ec2Var.getPaddingTop() + ec2Var.getTop();
                    hb2Var.w = true;
                    transitionParams.x0 = true;
                    hb2Var.s = backgroundDrawableLeft2 - s57Var3.a;
                    hb2Var.t = backgroundDrawableRight2 - s57Var3.c;
                    hb2Var.u = backgroundDrawableTop2 - s57Var3.b;
                    hb2Var.v = backgroundDrawableBottom2 - s57Var3.d;
                    hb2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - ec2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-hb2Var.t) - ec2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-hb2Var.u) - ec2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-hb2Var.v) - ec2Var.getTranslationY());
                    transitionParams.D0 = true;
                    l99Var.setClipChildren(false);
                    l99Var.invalidate();
                } else {
                    s57Var3.i = true;
                }
            }
            q57 q57Var = ec2Var.M;
            if (transitionParams.z0 != (ec2Var.C6 || ec2Var.K || (q57Var != null && (q57Var.l & 8) == 0 && ec2Var.L.i))) {
                z = true;
                hb2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            hb2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.L1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !hb2Var.n && !hb2Var.w && !hb2Var.j && !hb2Var.k && !hb2Var.l && !a) {
                v(na9Var);
                return false;
            }
        } else if (fl1Var2 != null) {
            el1 transitionParams2 = fl1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean a2 = !transitionParams2.a ? false : transitionParams2.d.F0.a();
            hb2Var.m = a2;
            if (a2) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !a2) {
                v(na9Var);
                return false;
            }
        } else if (view2 instanceof eq0) {
            ((eq0) view2).setAnimating(true);
        } else if (view2 instanceof xdc) {
            ((xdc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(na9Var);
            return false;
        }
        this.r.add(hb2Var);
        F();
        return true;
    }

    @Override // ic3, ooa
    public final void s(na9 na9Var, u29 u29Var) {
        if (g11.a) {
            yc4.b("animate remove");
        }
        super.s(na9Var, u29Var);
        View view = na9Var.a;
        if (u29Var != null) {
            int i = u29Var.c;
            int top = view.getTop();
            int left = view.getLeft() - u29Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof ec2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            ec2 ec2Var = (ec2) view;
            if (left != 0) {
                ec2Var.setAnimationOffsetX(-left);
            }
            if (u29Var instanceof gb2) {
                gb2 gb2Var = (gb2) u29Var;
                ec2Var.x3(gb2Var.e, gb2Var.f, gb2Var.g, gb2Var.h);
            }
        }
    }
}
