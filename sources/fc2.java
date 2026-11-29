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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class fc2 extends hd3 {
    public static final r53 V = new r53(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final zv1 F;
    public final u99 G;
    public boolean N;
    public xa9 O;
    public cb2 P;
    public boolean Q;
    public final wqb R;
    public wp1 T;
    public fm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public fc2(zv1 zv1Var, u99 u99Var, wqb wqbVar) {
        this.R = wqbVar;
        this.F = zv1Var;
        this.G = u99Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override // hd3
    public final void B(fd3 fd3Var) {
        fc2 fc2Var;
        fd3 fd3Var2;
        xa9 xa9Var = fd3Var.a;
        View view = xa9Var == null ? null : xa9Var.a;
        xa9 xa9Var2 = fd3Var.b;
        View view2 = xa9Var2 != null ? xa9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(fd3Var.a);
            duration.translationX(fd3Var.e - fd3Var.c);
            duration.translationY(fd3Var.f - fd3Var.d);
            fc2Var = this;
            fd3Var2 = fd3Var;
            duration.alpha(0.0f).setListener(new cc2(fc2Var, fd3Var2, duration, view, (byte) 0)).start();
        } else {
            fc2Var = this;
            fd3Var2 = fd3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(fd3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new cc2(fc2Var, fd3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // hd3
    public final void C(xa9 xa9Var, gd3 gd3Var) {
        S(xa9Var, gd3Var, false);
    }

    @Override // hd3
    public final boolean J(fd3 fd3Var, xa9 xa9Var) {
        iqb iqbVar;
        if (f21.a) {
            fd4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(xa9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = xa9Var.a;
        if (this.K.contains(view) && (iqbVar = (iqb) this.U.run()) != null) {
            iqbVar.a(view);
        }
        if (fd3Var.b == xa9Var) {
            fd3Var.b = null;
        } else {
            if (fd3Var.a != xa9Var) {
                return false;
            }
            fd3Var.a = null;
        }
        W(view);
        d(xa9Var);
        return true;
    }

    @Override // hd3
    public final long L() {
        return 0L;
    }

    @Override // hd3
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
    public final void S(final xa9 xa9Var, gd3 gd3Var, boolean z) {
        xa9 xa9Var2;
        id2 id2Var;
        int i;
        bd2 bd2Var;
        boolean z2;
        float f;
        boolean z3;
        final ec2 ec2Var;
        final bd2 bd2Var2;
        id2 id2Var2;
        final byte b;
        final id2 id2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = gd3Var.c;
        int i3 = gd3Var.e;
        View view = xa9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(xa9Var);
        final ec2 ec2Var2 = (ec2) gd3Var;
        if (this.F != null) {
            if (view instanceof er0) {
                er0 er0Var = (er0) view;
                float translationY = er0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new bc2(this, er0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof iec) {
                iec iecVar = (iec) view;
                float translationY2 = iecVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new bc2(this, iecVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            xa9Var2 = xa9Var;
            if (z) {
                r53 r53Var = this.o;
                if (r53Var != null) {
                    animatorSet.setInterpolator(r53Var);
                }
            } else {
                animatorSet.setInterpolator(r53.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new er1(this, xa9Var2, i4, view));
            animatorSet.start();
            this.J.put(xa9Var2, animatorSet);
        }
        if (view instanceof bd2) {
            final bd2 bd2Var3 = (bd2) view;
            final id2 transitionParams = bd2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(bd2Var3, bd2Var3.yd, 0.0f));
            if (ec2Var2.n) {
                bd2Var3.x3(ec2Var2.o, ec2Var2.p, ec2Var2.q, ec2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = bd2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : bd2Var3.getCurrentMessagesGroup().m.n;
                final float f22 = bd2Var3.getCurrentMessagesGroup() == null ? bd2Var3.f2() : bd2Var3.getCurrentMessagesGroup().c;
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
                        iArr[i5] = bd2Var3.getPhotoImage().X0[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: ub2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ec2 ec2Var3 = ec2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = ec2Var3.o * f3;
                        id2 id2Var4 = transitionParams;
                        float f5 = (id2Var4.n0 * floatValue) + f4;
                        float f6 = (id2Var4.o0 * floatValue) + (ec2Var3.p * f3);
                        float f7 = (id2Var4.p0 * floatValue) + (ec2Var3.q * f3);
                        float f8 = (id2Var4.q0 * floatValue) + (ec2Var3.r * f3);
                        boolean z5 = z4;
                        bd2 bd2Var4 = bd2Var3;
                        if (z5) {
                            float f9 = (f22 * floatValue) + (f2 * f3);
                            id2Var4.v0 = f9;
                            if (bd2Var4.getCurrentMessagesGroup() != null) {
                                bd2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (id2Var4.C0) {
                            ImageReceiver photoImage = bd2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = id2Var4.B0;
                            photoImage.r0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        bd2Var4.x3(f5, f6, f7, f8);
                        xa9Var.a.invalidate();
                    }
                };
                id2Var = transitionParams;
                bd2Var = bd2Var3;
                xa9Var2 = xa9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                id2Var = transitionParams;
                i = 2;
                bd2Var = bd2Var3;
                xa9Var2 = xa9Var;
                z2 = false;
            }
            if (ec2Var2.v == 0 && ec2Var2.t == 0 && ec2Var2.u == 0 && ec2Var2.s == 0) {
                f = 0.0f;
                id2Var.l0 = 0.0f;
                id2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                u99 u99Var = this.G;
                u99Var.setClipChildren(z2);
                u99Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = ec2Var2.l;
                int i7 = ec2Var2.s;
                if (z5) {
                    id2Var.l0 = -i7;
                    id2Var.m0 = -ec2Var2.t;
                } else {
                    id2Var.l0 = (-i7) - bd2Var.getAnimationOffsetX();
                    id2Var.m0 = (-ec2Var2.t) - bd2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new nl(ec2Var2, id2Var, bd2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                ec2Var2.j = z3;
            }
            if (ec2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                id2 id2Var4 = id2Var;
                final m67 m67Var = currentMessagesGroup.m;
                final u99 u99Var2 = (u99) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                id2Var2 = id2Var4;
                final float f4 = f;
                ec2Var = ec2Var2;
                bd2Var2 = bd2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vb2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ec2 ec2Var3 = ec2Var;
                        m67 m67Var2 = m67.this;
                        m67Var2.f = ec2Var3.f * floatValue;
                        m67Var2.h = ec2Var3.g * floatValue;
                        m67Var2.e = ec2Var3.h * floatValue;
                        m67Var2.g = ec2Var3.i * floatValue;
                        if (z6) {
                            m67Var2.n = te4.A(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        u99 u99Var3 = u99Var2;
                        if (u99Var3 != null) {
                            u99Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new c91((Object) m67Var, (byte) 23));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                ec2Var = ec2Var2;
                bd2Var2 = bd2Var;
                id2Var2 = id2Var;
                b = 0;
            }
            if (ec2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                id2Var3 = id2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wb2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        bd2 bd2Var4 = bd2Var2;
                        id2 id2Var5 = id2Var3;
                        switch (b4) {
                            case 0:
                                id2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                bd2Var4.invalidate();
                                break;
                            default:
                                id2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                bd2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                id2Var3 = id2Var2;
            }
            if (ec2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                id2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wb2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        bd2 bd2Var4 = bd2Var2;
                        id2 id2Var5 = id2Var3;
                        switch (b4) {
                            case 0:
                                id2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                bd2Var4.invalidate();
                                break;
                            default:
                                id2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                bd2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            xa9Var2 = xa9Var;
            if (view instanceof dm1) {
                dm1 dm1Var = (dm1) view;
                cm1 transitionParams2 = dm1Var.getTransitionParams();
                if (ec2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new ll(transitionParams2, dm1Var, (byte) 9));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new er1(this, xa9Var2, i4, view));
        animatorSet.start();
        this.J.put(xa9Var2, animatorSet);
    }

    public final void T() {
        iqb iqbVar;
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
        if (this.K.isEmpty() || (iqbVar = (iqb) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = iqbVar.c;
        if (iqbVar.e) {
            return;
        }
        iqbVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            hqb hqbVar = (hqb) obj2;
            Runnable runnable = hqbVar.d;
            if (runnable != null) {
                iqb.b(runnable);
                hqbVar.d = null;
            }
        }
        arrayList2.clear();
        gqb gqbVar = iqbVar.a;
        if (gqbVar != null) {
            gqbVar.g();
        }
        Runnable runnable2 = iqbVar.d;
        if (runnable2 != null) {
            iqbVar.d = null;
            iqb.b(runnable2);
        }
    }

    public final void U(n67 n67Var) {
        if (n67Var == null) {
            return;
        }
        ArrayList arrayList = n67Var.d;
        m67 m67Var = n67Var.m;
        if (arrayList.size() == 0) {
            m67Var.i = true;
            return;
        }
        if (m67Var.b == 0 && m67Var.d == 0 && m67Var.a == 0 && m67Var.c == 0) {
            u99 u99Var = this.G;
            int childCount = u99Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = u99Var.getChildAt(i);
                if (childAt instanceof bd2) {
                    bd2 bd2Var = (bd2) childAt;
                    s67 messageObject = bd2Var.getMessageObject();
                    if (bd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        m67Var.b = bd2Var.getBackgroundDrawableTop() + bd2Var.getPaddingTop() + bd2Var.getTop();
                        m67Var.d = bd2Var.getBackgroundDrawableBottom() + bd2Var.getPaddingTop() + bd2Var.getTop();
                        m67Var.a = bd2Var.getBackgroundDrawableLeft() + bd2Var.getLeft();
                        m67Var.c = bd2Var.getBackgroundDrawableRight() + bd2Var.getLeft();
                        m67Var.o = bd2Var.f2();
                        m67Var.k = bd2Var.L2();
                        m67Var.l = bd2Var.K2();
                        m67Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(n67Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof er0;
        u99 u99Var = this.G;
        if (z) {
            int measuredHeight = (u99Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((er0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof iec) {
            int measuredHeight2 = (u99Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((iec) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof bd2) {
            bd2 bd2Var = (bd2) view;
            bd2Var.getTransitionParams().e();
            bd2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof dm1)) {
                view.setTranslationX(0.0f);
                return;
            }
            cm1 transitionParams = ((dm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void X(wp1 wp1Var, fm1 fm1Var) {
        this.T = wp1Var;
        this.U = fm1Var;
    }

    public final boolean Y(View view) {
        xa9 U;
        if (this.N || (U = this.G.U(view)) == null) {
            return false;
        }
        return this.q.contains(U) || this.y.contains(U);
    }

    public final boolean Z(View view) {
        xa9 U = this.G.U(view);
        if (U != null) {
            return this.p.contains(U) || this.A.contains(U);
        }
        return false;
    }

    @Override // woa, fa9
    public final boolean a(xa9 xa9Var, b39 b39Var, b39 b39Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(xa9Var, b39Var, b39Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((xa9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((xa9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((xa9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override // hd3, fa9
    public final void f(xa9 xa9Var) {
        iqb iqbVar;
        Animator animator = (Animator) this.J.remove(xa9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = xa9Var.a;
        if (this.K.contains(view) && (iqbVar = (iqb) this.U.run()) != null) {
            iqbVar.a(view);
        }
        super.f(xa9Var);
        W(view);
    }

    @Override // hd3, fa9
    public void g() {
        if (f21.a) {
            fd4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((n67) obj).m.p = false;
        }
        arrayList.clear();
        T();
        cb2 cb2Var = this.P;
        if (cb2Var != null) {
            cb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            gd3 gd3Var = (gd3) arrayList2.get(size2);
            W(gd3Var.a.a);
            v(gd3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            xa9 xa9Var = (xa9) arrayList3.get(size3);
            W(xa9Var.a);
            d(xa9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            xa9 xa9Var2 = (xa9) arrayList4.get(size4);
            W(xa9Var2.a);
            u(xa9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((fd3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    gd3 gd3Var2 = (gd3) arrayList7.get(size7);
                    W(gd3Var2.a.a);
                    v(gd3Var2.a);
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
                    xa9 xa9Var3 = (xa9) arrayList9.get(size9);
                    W(xa9Var3.a);
                    u(xa9Var3);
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
                    I((fd3) arrayList11.get(size11));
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

    @Override // fa9
    public final long i() {
        return 250L;
    }

    @Override // fa9
    public final long j() {
        return 250L;
    }

    @Override // fa9
    public final b39 l(ua9 ua9Var, xa9 xa9Var, int i, List list) {
        b39 l = super.l(ua9Var, xa9Var, i, list);
        View view = xa9Var.a;
        if (!(view instanceof bd2)) {
            return l;
        }
        dc2 dc2Var = new dc2((byte) 4);
        dc2Var.b = l.b;
        dc2Var.c = l.c;
        id2 transitionParams = ((bd2) view).getTransitionParams();
        dc2Var.e = transitionParams.b;
        dc2Var.f = transitionParams.c;
        dc2Var.g = transitionParams.d;
        dc2Var.h = transitionParams.e;
        return dc2Var;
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
    @Override // hd3, fa9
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
        fm1 fm1Var;
        int i5;
        n67 currentMessagesGroup;
        boolean z8;
        boolean z9;
        ArrayList arrayList5;
        boolean z10;
        s67 messageObject;
        wp1 wp1Var;
        int i6;
        int i7;
        boolean z11;
        zv1 zv1Var;
        Runnable runnable;
        r87 r87Var;
        int i8;
        fc2 fc2Var = this;
        ArrayList arrayList6 = fc2Var.p;
        boolean isEmpty = arrayList6.isEmpty();
        ArrayList arrayList7 = fc2Var.r;
        boolean isEmpty2 = arrayList7.isEmpty();
        ArrayList arrayList8 = fc2Var.s;
        boolean isEmpty3 = arrayList8.isEmpty();
        ArrayList arrayList9 = fc2Var.q;
        boolean isEmpty4 = arrayList9.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z12 = fc2Var.N;
        u99 u99Var = fc2Var.G;
        byte b = 1;
        if (z12) {
            z = false;
            for (0; i8 < arrayList9.size(); i8 + 1) {
                if (fc2Var.Q) {
                    i8 = ((xa9) arrayList9.get(i8)).c() != (u99Var.getAdapter() == null ? 0 : u99Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((xa9) arrayList9.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        fc2Var.V();
        ArrayList arrayList10 = fc2Var.y;
        float f = 1.0f;
        if (z) {
            boolean isEmpty5 = arrayList6.isEmpty();
            boolean isEmpty6 = arrayList7.isEmpty();
            boolean isEmpty7 = arrayList8.isEmpty();
            boolean isEmpty8 = arrayList9.isEmpty();
            if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                int i9 = 0;
                for (0; i6 < arrayList9.size(); i6 + 1) {
                    View view = ((xa9) arrayList9.get(i6)).a;
                    if (view instanceof bd2) {
                        bd2 bd2Var = (bd2) view;
                        i6 = (bd2Var.getCurrentPosition() != null && (bd2Var.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                    }
                    i9 += ((xa9) arrayList9.get(i6)).a.getHeight();
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList6.get(i10);
                    i10++;
                    fc2Var.D((xa9) obj);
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
                        gd3 gd3Var = (gd3) obj2;
                        fc2Var.S(gd3Var.a, gd3Var, false);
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
                        xa9 xa9Var = (xa9) arrayList12.get(i12);
                        View view2 = xa9Var.a;
                        ViewPropertyAnimator animate = view2.animate();
                        arrayList10.add(xa9Var);
                        view2.setTranslationY(i9);
                        View view3 = xa9Var.a;
                        view3.setScaleX(f);
                        view3.setScaleY(f);
                        bd2 bd2Var2 = view3 instanceof bd2 ? (bd2) view3 : null;
                        if (bd2Var2 == null || !bd2Var2.getTransitionParams().y0) {
                            view3.setAlpha(f);
                        }
                        zv1 zv1Var2 = fc2Var.F;
                        if (zv1Var2 != null) {
                            ArrayList arrayList13 = zv1Var2.K4;
                            if (bd2Var2 != null && arrayList13.contains(bd2Var2.getMessageObject())) {
                                arrayList13.remove(bd2Var2.getMessageObject());
                                ns1 ns1Var = zv1Var2.a0;
                                if (ns1Var.g0 == null || !((r87Var = ns1Var.M0) == null || r87Var.u0)) {
                                    i7 = size4;
                                } else {
                                    i7 = size4;
                                    if (System.currentTimeMillis() - ns1Var.N0 > 300) {
                                        z11 = true;
                                        ns1Var.N0 = -1L;
                                        if (z11) {
                                            if (s67.Q4(bd2Var2.getMessageObject().k)) {
                                                if (Math.abs(view2.getTranslationY()) < view2.getMeasuredHeight() * 3.0f) {
                                                    new crc(bd2Var2, zv1Var2.a0, fc2Var.G, zv1Var2.ka, fc2Var.R).f.start();
                                                }
                                            } else if (rha.o() != 0 && Math.abs(view2.getTranslationY()) < u99Var.getMeasuredHeight()) {
                                                zv1Var = zv1Var2;
                                                ValueAnimator valueAnimator = new lob(bd2Var2, zv1Var2, fc2Var.G, zv1Var2.ka, fc2Var.R).d;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                                ns1 ns1Var2 = zv1Var.a0;
                                                runnable = ns1Var2.g0;
                                                if (runnable != null) {
                                                    hm.r(runnable);
                                                    ns1Var2.h0 = true;
                                                    ns1Var2.g0.run();
                                                    ns1Var2.g0 = null;
                                                }
                                            }
                                            zv1Var = zv1Var2;
                                            ns1 ns1Var22 = zv1Var.a0;
                                            runnable = ns1Var22.g0;
                                            if (runnable != null) {
                                            }
                                        }
                                        animate.translationY(0.0f).setDuration(250L).setInterpolator(fc2Var.o).setListener(new ac2((Object) fc2Var, (Object) xa9Var, view2, (Object) animate, (byte) 0)).start();
                                        i9 = i9;
                                        i12 = i13;
                                        f = 1.0f;
                                    }
                                }
                                z11 = false;
                                ns1Var.N0 = -1L;
                                if (z11) {
                                }
                                animate.translationY(0.0f).setDuration(250L).setInterpolator(fc2Var.o).setListener(new ac2((Object) fc2Var, (Object) xa9Var, view2, (Object) animate, (byte) 0)).start();
                                i9 = i9;
                                i12 = i13;
                                f = 1.0f;
                            }
                        }
                        i7 = size4;
                        animate.translationY(0.0f).setDuration(250L).setInterpolator(fc2Var.o).setListener(new ac2((Object) fc2Var, (Object) xa9Var, view2, (Object) animate, (byte) 0)).start();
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
                boolean z13 = (fc2Var.U == null || (wp1Var = fc2Var.T) == null || !((Boolean) wp1Var.run()).booleanValue()) ? false : true;
                ArrayList arrayList14 = fc2Var.K;
                ArrayList arrayList15 = fc2Var.A;
                ArrayList arrayList16 = fc2Var.S;
                if (z13) {
                    LongSparseArray longSparseArray = null;
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        xa9 xa9Var2 = (xa9) arrayList6.get(i14);
                        if (arrayList16.contains(xa9Var2)) {
                            z8 = isEmpty10;
                            View view4 = xa9Var2.a;
                            z9 = isEmpty11;
                            if ((view4 instanceof bd2) && ((bd2) view4).getCurrentMessagesGroup() != null && (messageObject = ((bd2) xa9Var2.a).getMessageObject()) != null && messageObject.c1() != 0) {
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
                                arrayList16.remove(xa9Var2);
                                arrayList6.remove(i14);
                                i14--;
                                arrayList17.add(xa9Var2);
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
                                View view5 = ((xa9) arrayList19.get(0)).a;
                                if (!(view5 instanceof bd2) || (currentMessagesGroup = ((bd2) view5).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                    if (f21.a) {
                                        fd4.b("animate remove group impl with thanos");
                                    }
                                    arrayList15.addAll(arrayList19);
                                    iqb iqbVar = (iqb) fc2Var.U.run();
                                    for (int i16 = 0; i16 < arrayList19.size(); i16++) {
                                    }
                                    ArrayList arrayList20 = new ArrayList();
                                    i5 = i15;
                                    for (int i17 = 0; i17 < arrayList19.size(); i17++) {
                                        arrayList20.add(((xa9) arrayList19.get(i17)).a);
                                    }
                                    oo1 oo1Var = new oo1(fc2Var, arrayList20, arrayList19, (byte) 20);
                                    gqb gqbVar = iqbVar.a;
                                    if (gqbVar != null) {
                                        gqbVar.d(arrayList20, oo1Var);
                                        Choreographer.getInstance().postFrameCallback(iqbVar.b);
                                    } else {
                                        iqbVar.c.add(new hqb(arrayList20, oo1Var));
                                    }
                                    arrayList14.add((View) arrayList20.get(0));
                                    u99Var.E0();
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
                            hashMap = fc2Var.J;
                            if (i < size) {
                                break;
                            }
                            Object obj3 = arrayList6.get(i);
                            int i18 = i + 1;
                            xa9 xa9Var3 = (xa9) obj3;
                            boolean z15 = arrayList16.remove(xa9Var3) && z4;
                            if (f21.a) {
                                arrayList2 = arrayList6;
                                i3 = size;
                                fd4.b("animate remove impl ".concat(z15 ? " with thanos" : ""));
                            } else {
                                arrayList2 = arrayList6;
                                i3 = size;
                            }
                            View view6 = xa9Var3.a;
                            arrayList15.add(xa9Var3);
                            if (!z15 || (fm1Var = fc2Var.U) == null) {
                                i4 = i18;
                                z7 = z4;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 0.0f);
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                ofFloat.setDuration(fc2Var.d);
                                ofFloat.addListener(new zb2(fc2Var, view6, xa9Var3));
                                hashMap.put(xa9Var3, ofFloat);
                                ofFloat.start();
                            } else {
                                iqb iqbVar2 = (iqb) fm1Var.run();
                                i4 = i18;
                                oo1 oo1Var2 = new oo1(fc2Var, view6, xa9Var3, (byte) 21);
                                gqb gqbVar2 = iqbVar2.a;
                                if (gqbVar2 != null) {
                                    gqbVar2.b(1.0f, view6, oo1Var2);
                                    Choreographer.getInstance().postFrameCallback(iqbVar2.b);
                                } else {
                                    iqbVar2.c.add(new hqb(view6, oo1Var2));
                                }
                                arrayList14.add(view6);
                                z7 = z4;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                            }
                            u99Var.E0();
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
                            fc2Var.u.add(arrayList21);
                            arrayList7.clear();
                            p6 p6Var = new p6(fc2Var, arrayList21, z14, b);
                            if (!fc2Var.C || isEmpty9) {
                                p6Var.run();
                            } else {
                                View view7 = ((gd3) arrayList21.get(0)).a.a;
                                WeakHashMap weakHashMap = lkc.a;
                                view7.postOnAnimationDelayed(p6Var, 0L);
                            }
                        }
                        if (!z3) {
                            ArrayList arrayList22 = new ArrayList();
                            arrayList22.addAll(arrayList8);
                            fc2Var.v.add(arrayList22);
                            arrayList8.clear();
                            ttd ttdVar = new ttd((Object) fc2Var, (Object) arrayList22, false, (byte) 4);
                            if (!fc2Var.C || isEmpty9) {
                                ttdVar.run();
                            } else {
                                View view8 = ((fd3) arrayList22.get(0)).a.a;
                                WeakHashMap weakHashMap2 = lkc.a;
                                view8.postOnAnimationDelayed(ttdVar, 0L);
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
                                xa9 xa9Var4 = (xa9) arrayList23.get(i19);
                                if (f21.a) {
                                    fd4.b("animate add impl");
                                }
                                View view9 = xa9Var4.a;
                                ArrayList arrayList24 = arrayList;
                                arrayList24.add(xa9Var4);
                                if (xa9Var4 == fc2Var.O) {
                                    view9.setAlpha(1.0f);
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                if (view9 instanceof bd2) {
                                    bd2 bd2Var3 = (bd2) view9;
                                    if (bd2Var3.getAnimationOffsetX() != 0.0f) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(bd2Var3, bd2Var3.yd, bd2Var3.getAnimationOffsetX(), 0.0f));
                                    }
                                    bd2Var3.setPivotX(((bd2Var3.getBackgroundDrawableRight() - bd2Var3.getBackgroundDrawableLeft()) / 2.0f) + bd2Var3.getBackgroundDrawableLeft());
                                    view9.animate().translationY(0.0f).setDuration(fc2Var.c).start();
                                } else {
                                    view9.animate().translationX(0.0f).translationY(0.0f).setDuration(fc2Var.c).start();
                                }
                                long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view9.getBottom() / u99Var.getMeasuredHeight()))) * 100.0f);
                                if (!(view9 instanceof bd2)) {
                                    i2 = size5;
                                } else if (xa9Var4 == fc2Var.O) {
                                    cb2 cb2Var = fc2Var.P;
                                    if (cb2Var != null) {
                                        cb2Var.h.setAlpha(0.0f);
                                    }
                                    u99Var.setClipChildren(false);
                                    final bd2 bd2Var4 = (bd2) view9;
                                    View view10 = (View) fc2Var.P.getParent();
                                    float x = view10.getX() + fc2Var.P.getX() + fc2Var.P.h.getX();
                                    float y = view10.getY() + fc2Var.P.getY() + fc2Var.P.h.getY();
                                    float x2 = bd2Var4.getX() + u99Var.getX() + bd2Var4.getPhotoImage().L0;
                                    float y2 = bd2Var4.getY() + u99Var.getY() + bd2Var4.getPhotoImage().M0;
                                    final float width = fc2Var.P.h.getWidth();
                                    final float height = fc2Var.P.h.getHeight();
                                    final float f2 = bd2Var4.getPhotoImage().N0;
                                    final float f3 = bd2Var4.getPhotoImage().O0;
                                    final float f4 = x - x2;
                                    final float f5 = y - y2;
                                    final float f6 = bd2Var4.getPhotoImage().L0;
                                    final float f7 = bd2Var4.getPhotoImage().M0;
                                    bd2Var4.getTransitionParams().g0 = true;
                                    bd2Var4.getTransitionParams().K1 = true;
                                    bd2Var4.getPhotoImage().i0(f6 + f4, f6 + f5, width, height);
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xb2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            bd2 bd2Var5 = bd2.this;
                                            bd2Var5.getTransitionParams().L1 = floatValue;
                                            if (bd2Var5.getTransitionParams().L1 > 1.0f) {
                                                bd2Var5.getTransitionParams().L1 = 1.0f;
                                            }
                                            float f8 = 1.0f - floatValue;
                                            bd2Var5.getPhotoImage().i0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                            bd2Var5.invalidate();
                                        }
                                    });
                                    i2 = size5;
                                    fc2Var = this;
                                    ofFloat2.addListener(new yb2(fc2Var, bd2Var4, f6, f7, f2, f3));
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
                                    if (xa9Var4 != fc2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new zb2(fc2Var, xa9Var4, view9));
                                    hashMap.put(xa9Var4, animatorSet);
                                    animatorSet.start();
                                    i19 = i20;
                                    arrayList = arrayList24;
                                } else {
                                    i2 = size5;
                                    n67 currentMessagesGroup2 = ((bd2) view9).getCurrentMessagesGroup();
                                    if (currentMessagesGroup2 != null) {
                                        Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                        HashMap hashMap2 = fc2Var.M;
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
                                if (xa9Var4 != fc2Var.O) {
                                }
                                animatorSet.addListener(new zb2(fc2Var, xa9Var4, view9));
                                hashMap.put(xa9Var4, animatorSet);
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
                    hashMap = fc2Var.J;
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
        ofFloat3.addUpdateListener(new ft1(fc2Var, (byte) 6));
        ofFloat3.setDuration(fc2Var.d + 250);
        ofFloat3.start();
    }

    @Override // hd3, woa
    public final void p(xa9 xa9Var) {
        R(xa9Var);
        View view = xa9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof bd2) {
            ((bd2) view).getTransitionParams().i = true;
        }
        this.q.add(xa9Var);
    }

    @Override // hd3, woa
    public final boolean q(xa9 xa9Var, xa9 xa9Var2, b39 b39Var, int i, int i2, int i3, int i4) {
        if (xa9Var == xa9Var2) {
            return r(xa9Var, b39Var, i, i2, i3, i4);
        }
        View view = xa9Var.a;
        float animationOffsetX = view instanceof bd2 ? ((bd2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(xa9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof bd2) {
            ((bd2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = xa9Var2.a;
        R(xa9Var2);
        if (view2 instanceof bd2) {
            ((bd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new fd3(xa9Var, xa9Var2, i, i2, i3, i4));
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
    @Override // hd3, woa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(xa9 xa9Var, b39 b39Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        bd2 bd2Var;
        dm1 dm1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        n67 n67Var;
        int i7;
        boolean O3;
        View view2 = xa9Var.a;
        if (view2 instanceof bd2) {
            bd2 bd2Var2 = (bd2) view2;
            translationX = i + ((int) bd2Var2.getAnimationOffsetX());
            i5 = bd2Var2.getTransitionParams().t2 != bd2Var2.getTopMediaOffset() ? (bd2Var2.getTransitionParams().t2 - bd2Var2.getTopMediaOffset()) + i2 : i2;
            bd2Var = bd2Var2;
            dm1Var = null;
        } else if (view2 instanceof dm1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            dm1Var = (dm1) view2;
            bd2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            bd2Var = null;
            dm1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (bd2Var != null) {
            float f7 = bd2Var.getPhotoImage().L0;
            float f8 = bd2Var.getPhotoImage().M0;
            float f9 = bd2Var.getPhotoImage().N0;
            float f10 = bd2Var.getPhotoImage().O0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = bd2Var.getPhotoImage().X0[i9];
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
        R(xa9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        dm1 dm1Var2 = dm1Var;
        ec2 ec2Var = new ec2(xa9Var, i8, translationY, i3, i4);
        if (bd2Var != null) {
            id2 transitionParams = bd2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                bd2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = b39Var instanceof dc2;
            u99 u99Var = this.G;
            if (z2) {
                ImageReceiver photoImage = bd2Var.getPhotoImage();
                view = view2;
                dc2 dc2Var = (dc2) b39Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || dc2Var.h == f || dc2Var.g == f) ? false : true;
                ec2Var.n = z3;
                if (z3) {
                    u99Var.setClipChildren(false);
                    u99Var.invalidate();
                    transitionParams.g0 = true;
                    if (bd2Var.getMessageObject().g4()) {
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
                    float f13 = dc2Var.e;
                    if (f12 == f13 && transitionParams.o0 == dc2Var.f && transitionParams.q0 == dc2Var.h && transitionParams.p0 == dc2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        ec2Var.n = false;
                    } else {
                        ec2Var.o = f13;
                        ec2Var.p = dc2Var.f;
                        ec2Var.q = dc2Var.g;
                        ec2Var.r = dc2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            m67 m67Var = currentMessagesGroup.m;
                            boolean z5 = m67Var.o;
                            if (z4 != z5) {
                                m67Var.n = z5 ? 1.0f : f;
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
                        bd2Var.x3(ec2Var.o, ec2Var.p, ec2Var.q, ec2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((O3 = bd2Var.getMessageObject().O3())) {
                        ec2Var.v = bd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ec2Var.u = bd2Var.getBackgroundDrawableTop() - rect.top;
                        if (bd2Var.Y6 == transitionParams.F0) {
                            ec2Var.s = bd2Var.getBackgroundDrawableLeft() - rect.left;
                            ec2Var.t = bd2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (O3) {
                            ec2Var.s = bd2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            ec2Var.t = bd2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        ec2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ec2Var.s;
                        transitionParams.i0 = -ec2Var.t;
                        transitionParams.k0 = -ec2Var.u;
                        transitionParams.j0 = -ec2Var.v;
                        u99Var.setClipChildren(false);
                        u99Var.invalidate();
                    } else {
                        ec2Var.v = bd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        ec2Var.u = bd2Var.getBackgroundDrawableTop() - rect.top;
                        if (bd2Var.Y6 == transitionParams.F0) {
                        }
                        ec2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -ec2Var.s;
                        transitionParams.i0 = -ec2Var.t;
                        transitionParams.k0 = -ec2Var.u;
                        transitionParams.j0 = -ec2Var.v;
                        u99Var.setClipChildren(false);
                        u99Var.invalidate();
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
                    u99 u99Var2 = (u99) view.getParent();
                    m67 m67Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < u99Var2.getChildCount()) {
                        View childAt = u99Var2.getChildAt(i15);
                        if (childAt instanceof bd2) {
                            bd2 bd2Var3 = (bd2) childAt;
                            if (bd2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !bd2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = bd2Var3.getBackgroundDrawableLeft() + bd2Var3.getLeft();
                                n67Var = currentMessagesGroup;
                                int backgroundDrawableRight = bd2Var3.getBackgroundDrawableRight() + bd2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = bd2Var3.getBackgroundDrawableTop() + bd2Var3.getPaddingTop() + bd2Var3.getTop();
                                int backgroundDrawableBottom = bd2Var3.getBackgroundDrawableBottom() + bd2Var3.getPaddingTop() + bd2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (bd2Var3.getTransitionParams().w0 || m67Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = n67Var;
                            }
                        }
                        n67Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = n67Var;
                    }
                    m67Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        ec2Var.j = false;
                        m67Var2.j = false;
                    } else {
                        int i20 = (-i16) + m67Var2.b;
                        ec2Var.f = i20;
                        int i21 = (-i17) + m67Var2.d;
                        ec2Var.g = i21;
                        int i22 = (-i18) + m67Var2.a;
                        ec2Var.h = i22;
                        int i23 = (-i19) + m67Var2.c;
                        ec2Var.i = i23;
                        ec2Var.j = true;
                        m67Var2.j = true;
                        m67Var2.f = i20;
                        m67Var2.h = i21;
                        m67Var2.e = i22;
                        m67Var2.g = i23;
                        m67Var2.n = m67Var2.o ? 1.0f : f;
                        u99Var2.setClipChildren(false);
                        u99Var2.invalidate();
                    }
                    m67Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(bd2Var.getMessageObject().e1());
            HashMap hashMap = this.H;
            n67 n67Var2 = (n67) hashMap.get(valueOf);
            if (n67Var2 != null) {
                m67 m67Var3 = n67Var2.m;
                hashMap.remove(Integer.valueOf(bd2Var.getMessageObject().e1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = bd2Var.getBackgroundDrawableLeft() + bd2Var.getLeft();
                    int backgroundDrawableRight2 = bd2Var.getBackgroundDrawableRight() + bd2Var.getLeft();
                    int backgroundDrawableTop2 = bd2Var.getBackgroundDrawableTop() + bd2Var.getPaddingTop() + bd2Var.getTop();
                    int backgroundDrawableBottom2 = bd2Var.getBackgroundDrawableBottom() + bd2Var.getPaddingTop() + bd2Var.getTop();
                    ec2Var.w = true;
                    transitionParams.x0 = true;
                    ec2Var.s = backgroundDrawableLeft2 - m67Var3.a;
                    ec2Var.t = backgroundDrawableRight2 - m67Var3.c;
                    ec2Var.u = backgroundDrawableTop2 - m67Var3.b;
                    ec2Var.v = backgroundDrawableBottom2 - m67Var3.d;
                    ec2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - bd2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-ec2Var.t) - bd2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-ec2Var.u) - bd2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-ec2Var.v) - bd2Var.getTranslationY());
                    transitionParams.D0 = true;
                    u99Var.setClipChildren(false);
                    u99Var.invalidate();
                } else {
                    m67Var3.i = true;
                }
            }
            k67 k67Var = bd2Var.M;
            if (transitionParams.z0 != (bd2Var.C6 || bd2Var.K || (k67Var != null && (k67Var.l & 8) == 0 && bd2Var.L.i))) {
                z = true;
                ec2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            ec2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.L1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !ec2Var.n && !ec2Var.w && !ec2Var.j && !ec2Var.k && !ec2Var.l && !a) {
                v(xa9Var);
                return false;
            }
        } else if (dm1Var2 != null) {
            cm1 transitionParams2 = dm1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean a2 = !transitionParams2.a ? false : transitionParams2.d.F0.a();
            ec2Var.m = a2;
            if (a2) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !a2) {
                v(xa9Var);
                return false;
            }
        } else if (view2 instanceof er0) {
            ((er0) view2).setAnimating(true);
        } else if (view2 instanceof iec) {
            ((iec) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(xa9Var);
            return false;
        }
        this.r.add(ec2Var);
        F();
        return true;
    }

    @Override // hd3, woa
    public final void s(xa9 xa9Var, b39 b39Var) {
        if (f21.a) {
            fd4.b("animate remove");
        }
        super.s(xa9Var, b39Var);
        View view = xa9Var.a;
        if (b39Var != null) {
            int i = b39Var.c;
            int top = view.getTop();
            int left = view.getLeft() - b39Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof bd2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            bd2 bd2Var = (bd2) view;
            if (left != 0) {
                bd2Var.setAnimationOffsetX(-left);
            }
            if (b39Var instanceof dc2) {
                dc2 dc2Var = (dc2) b39Var;
                bd2Var.x3(dc2Var.e, dc2Var.f, dc2Var.g, dc2Var.h);
            }
        }
    }
}
