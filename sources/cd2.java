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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class cd2 extends ve3 {
    public static final f73 V = new f73(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final gw1 F;
    public final ag9 G;
    public boolean N;
    public bh9 O;
    public zb2 P;
    public boolean Q;
    public final rxb R;
    public io1 T;
    public tm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public cd2(gw1 gw1Var, ag9 ag9Var, rxb rxbVar) {
        this.R = rxbVar;
        this.F = gw1Var;
        this.G = ag9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override // ve3
    public final void B(te3 te3Var) {
        cd2 cd2Var;
        te3 te3Var2;
        bh9 bh9Var = te3Var.a;
        View view = bh9Var == null ? null : bh9Var.a;
        bh9 bh9Var2 = te3Var.b;
        View view2 = bh9Var2 != null ? bh9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(te3Var.a);
            duration.translationX(te3Var.e - te3Var.c);
            duration.translationY(te3Var.f - te3Var.d);
            cd2Var = this;
            te3Var2 = te3Var;
            duration.alpha(0.0f).setListener(new zc2(cd2Var, te3Var2, duration, view, (byte) 0)).start();
        } else {
            cd2Var = this;
            te3Var2 = te3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(te3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new zc2(cd2Var, te3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // ve3
    public final void C(bh9 bh9Var, ue3 ue3Var) {
        S(bh9Var, ue3Var, false);
    }

    @Override // ve3
    public final boolean J(te3 te3Var, bh9 bh9Var) {
        exb exbVar;
        if (o21.a) {
            zf4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(bh9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = bh9Var.a;
        if (this.K.contains(view) && (exbVar = (exb) this.U.run()) != null) {
            exbVar.a(view);
        }
        if (te3Var.b == bh9Var) {
            te3Var.b = null;
        } else {
            if (te3Var.a != bh9Var) {
                return false;
            }
            te3Var.a = null;
        }
        W(view);
        d(bh9Var);
        return true;
    }

    @Override // ve3
    public final long L() {
        return 0L;
    }

    @Override // ve3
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
    public final void S(final bh9 bh9Var, ue3 ue3Var, boolean z) {
        bh9 bh9Var2;
        fe2 fe2Var;
        int i;
        yd2 yd2Var;
        boolean z2;
        float f;
        boolean z3;
        final bd2 bd2Var;
        final yd2 yd2Var2;
        fe2 fe2Var2;
        final byte b;
        final fe2 fe2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = ue3Var.c;
        int i3 = ue3Var.e;
        View view = bh9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(bh9Var);
        final bd2 bd2Var2 = (bd2) ue3Var;
        if (this.F != null) {
            if (view instanceof nr0) {
                nr0 nr0Var = (nr0) view;
                float translationY = nr0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new yc2(this, nr0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof flc) {
                flc flcVar = (flc) view;
                float translationY2 = flcVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new yc2(this, flcVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            bh9Var2 = bh9Var;
            if (z) {
                f73 f73Var = this.o;
                if (f73Var != null) {
                    animatorSet.setInterpolator(f73Var);
                }
            } else {
                animatorSet.setInterpolator(f73.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new mr1(this, bh9Var2, i4, view));
            animatorSet.start();
            this.J.put(bh9Var2, animatorSet);
        }
        if (view instanceof yd2) {
            final yd2 yd2Var3 = (yd2) view;
            final fe2 transitionParams = yd2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(yd2Var3, yd2Var3.Vd, 0.0f));
            if (bd2Var2.n) {
                yd2Var3.y3(bd2Var2.o, bd2Var2.p, bd2Var2.q, bd2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = yd2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : yd2Var3.getCurrentMessagesGroup().m.n;
                final float f22 = yd2Var3.getCurrentMessagesGroup() == null ? yd2Var3.f2() : yd2Var3.getCurrentMessagesGroup().c;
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
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: sc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        bd2 bd2Var3 = bd2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = bd2Var3.o * f3;
                        fe2 fe2Var4 = transitionParams;
                        float f5 = (fe2Var4.n0 * floatValue) + f4;
                        float f6 = (fe2Var4.o0 * floatValue) + (bd2Var3.p * f3);
                        float f7 = (fe2Var4.p0 * floatValue) + (bd2Var3.q * f3);
                        float f8 = (fe2Var4.q0 * floatValue) + (bd2Var3.r * f3);
                        boolean z5 = z4;
                        yd2 yd2Var4 = yd2Var3;
                        if (z5) {
                            float f9 = (f22 * floatValue) + (f2 * f3);
                            fe2Var4.v0 = f9;
                            if (yd2Var4.getCurrentMessagesGroup() != null) {
                                yd2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (fe2Var4.C0) {
                            ImageReceiver photoImage = yd2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = fe2Var4.B0;
                            photoImage.r0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        yd2Var4.y3(f5, f6, f7, f8);
                        bh9Var.a.invalidate();
                    }
                };
                fe2Var = transitionParams;
                yd2Var = yd2Var3;
                bh9Var2 = bh9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                fe2Var = transitionParams;
                i = 2;
                yd2Var = yd2Var3;
                bh9Var2 = bh9Var;
                z2 = false;
            }
            if (bd2Var2.v == 0 && bd2Var2.t == 0 && bd2Var2.u == 0 && bd2Var2.s == 0) {
                f = 0.0f;
                fe2Var.l0 = 0.0f;
                fe2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                ag9 ag9Var = this.G;
                ag9Var.setClipChildren(z2);
                ag9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = bd2Var2.l;
                int i7 = bd2Var2.s;
                if (z5) {
                    fe2Var.l0 = -i7;
                    fe2Var.m0 = -bd2Var2.t;
                } else {
                    fe2Var.l0 = (-i7) - yd2Var.getAnimationOffsetX();
                    fe2Var.m0 = (-bd2Var2.t) - yd2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new hl(bd2Var2, fe2Var, yd2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            sa7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                bd2Var2.j = z3;
            }
            if (bd2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                fe2 fe2Var4 = fe2Var;
                final ra7 ra7Var = currentMessagesGroup.m;
                final ag9 ag9Var2 = (ag9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                fe2Var2 = fe2Var4;
                final float f4 = f;
                bd2Var = bd2Var2;
                yd2Var2 = yd2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        bd2 bd2Var3 = bd2Var;
                        ra7 ra7Var2 = ra7.this;
                        ra7Var2.f = bd2Var3.f * floatValue;
                        ra7Var2.h = bd2Var3.g * floatValue;
                        ra7Var2.e = bd2Var3.h * floatValue;
                        ra7Var2.g = bd2Var3.i * floatValue;
                        if (z6) {
                            ra7Var2.n = go4.z(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        ag9 ag9Var3 = ag9Var2;
                        if (ag9Var3 != null) {
                            ag9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new o91((Object) ra7Var, (byte) 23));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                bd2Var = bd2Var2;
                yd2Var2 = yd2Var;
                fe2Var2 = fe2Var;
                b = 0;
            }
            if (bd2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                fe2Var3 = fe2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uc2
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
            if (bd2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                fe2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uc2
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
            bh9Var2 = bh9Var;
            if (view instanceof lm1) {
                lm1 lm1Var = (lm1) view;
                km1 transitionParams2 = lm1Var.getTransitionParams();
                if (bd2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new fl(transitionParams2, lm1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new mr1(this, bh9Var2, i4, view));
        animatorSet.start();
        this.J.put(bh9Var2, animatorSet);
    }

    public final void T() {
        exb exbVar;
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
        if (this.K.isEmpty() || (exbVar = (exb) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = exbVar.c;
        if (exbVar.e) {
            return;
        }
        exbVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            dxb dxbVar = (dxb) obj2;
            Runnable runnable = dxbVar.d;
            if (runnable != null) {
                exb.b(runnable);
                dxbVar.d = null;
            }
        }
        arrayList2.clear();
        cxb cxbVar = exbVar.a;
        if (cxbVar != null) {
            cxbVar.g();
        }
        Runnable runnable2 = exbVar.d;
        if (runnable2 != null) {
            exbVar.d = null;
            exb.b(runnable2);
        }
    }

    public final void U(sa7 sa7Var) {
        if (sa7Var == null) {
            return;
        }
        ArrayList arrayList = sa7Var.d;
        ra7 ra7Var = sa7Var.m;
        if (arrayList.size() == 0) {
            ra7Var.i = true;
            return;
        }
        if (ra7Var.b == 0 && ra7Var.d == 0 && ra7Var.a == 0 && ra7Var.c == 0) {
            ag9 ag9Var = this.G;
            int childCount = ag9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = ag9Var.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    xa7 messageObject = yd2Var.getMessageObject();
                    if (yd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        ra7Var.b = yd2Var.getBackgroundDrawableTop() + yd2Var.getPaddingTop() + yd2Var.getTop();
                        ra7Var.d = yd2Var.getBackgroundDrawableBottom() + yd2Var.getPaddingTop() + yd2Var.getTop();
                        ra7Var.a = yd2Var.getBackgroundDrawableLeft() + yd2Var.getLeft();
                        ra7Var.c = yd2Var.getBackgroundDrawableRight() + yd2Var.getLeft();
                        ra7Var.o = yd2Var.f2();
                        ra7Var.k = yd2Var.L2();
                        ra7Var.l = yd2Var.K2();
                        ra7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(sa7Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof nr0;
        ag9 ag9Var = this.G;
        if (z) {
            int measuredHeight = (ag9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((nr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof flc) {
            int measuredHeight2 = (ag9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((flc) view).setAnimating(false);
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
            if (!(view instanceof lm1)) {
                view.setTranslationX(0.0f);
                return;
            }
            km1 transitionParams = ((lm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void X(io1 io1Var, tm1 tm1Var) {
        this.T = io1Var;
        this.U = tm1Var;
    }

    public final boolean Y(View view) {
        bh9 V2;
        if (this.N || (V2 = this.G.V(view)) == null) {
            return false;
        }
        return this.q.contains(V2) || this.y.contains(V2);
    }

    public final boolean Z(View view) {
        bh9 V2 = this.G.V(view);
        if (V2 != null) {
            return this.p.contains(V2) || this.A.contains(V2);
        }
        return false;
    }

    @Override // qva, kg9
    public final boolean a(bh9 bh9Var, l99 l99Var, l99 l99Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(bh9Var, l99Var, l99Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((bh9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((bh9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((bh9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override // ve3, kg9
    public final void f(bh9 bh9Var) {
        exb exbVar;
        Animator animator = (Animator) this.J.remove(bh9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = bh9Var.a;
        if (this.K.contains(view) && (exbVar = (exb) this.U.run()) != null) {
            exbVar.a(view);
        }
        if (this.A.remove(bh9Var)) {
            view.setVisibility(0);
            d(bh9Var);
        }
        super.f(bh9Var);
        W(view);
    }

    @Override // ve3, kg9
    public void g() {
        if (o21.a) {
            zf4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sa7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        zb2 zb2Var = this.P;
        if (zb2Var != null) {
            zb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ue3 ue3Var = (ue3) arrayList2.get(size2);
            W(ue3Var.a.a);
            v(ue3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            bh9 bh9Var = (bh9) arrayList3.get(size3);
            W(bh9Var.a);
            d(bh9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            bh9 bh9Var2 = (bh9) arrayList4.get(size4);
            W(bh9Var2.a);
            u(bh9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((te3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    ue3 ue3Var2 = (ue3) arrayList7.get(size7);
                    W(ue3Var2.a.a);
                    v(ue3Var2.a);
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
                    bh9 bh9Var3 = (bh9) arrayList9.get(size9);
                    W(bh9Var3.a);
                    u(bh9Var3);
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
                    I((te3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                bh9 bh9Var4 = (bh9) arrayList12.remove(size12);
                bh9Var4.a.setVisibility(0);
                W(bh9Var4.a);
                d(bh9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // kg9
    public final long i() {
        return 250L;
    }

    @Override // kg9
    public final long j() {
        return 250L;
    }

    @Override // kg9
    public final l99 l(yg9 yg9Var, bh9 bh9Var, int i, List list) {
        l99 l = super.l(yg9Var, bh9Var, i, list);
        View view = bh9Var.a;
        if (!(view instanceof yd2)) {
            return l;
        }
        ad2 ad2Var = new ad2((byte) 4);
        ad2Var.b = l.b;
        ad2Var.c = l.c;
        fe2 transitionParams = ((yd2) view).getTransitionParams();
        ad2Var.e = transitionParams.b;
        ad2Var.f = transitionParams.c;
        ad2Var.g = transitionParams.d;
        ad2Var.h = transitionParams.e;
        return ad2Var;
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
    @Override // ve3, kg9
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
        tm1 tm1Var;
        int i5;
        sa7 currentMessagesGroup;
        boolean z8;
        boolean z9;
        ArrayList arrayList5;
        boolean z10;
        xa7 messageObject;
        io1 io1Var;
        int i6;
        int i7;
        boolean z11;
        gw1 gw1Var;
        Runnable runnable;
        yc7 yc7Var;
        int i8;
        cd2 cd2Var = this;
        ArrayList arrayList6 = cd2Var.p;
        boolean isEmpty = arrayList6.isEmpty();
        ArrayList arrayList7 = cd2Var.r;
        boolean isEmpty2 = arrayList7.isEmpty();
        ArrayList arrayList8 = cd2Var.s;
        boolean isEmpty3 = arrayList8.isEmpty();
        ArrayList arrayList9 = cd2Var.q;
        boolean isEmpty4 = arrayList9.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z12 = cd2Var.N;
        ag9 ag9Var = cd2Var.G;
        byte b = 1;
        if (z12) {
            z = false;
            for (0; i8 < arrayList9.size(); i8 + 1) {
                if (cd2Var.Q) {
                    i8 = ((bh9) arrayList9.get(i8)).c() != (ag9Var.getAdapter() == null ? 0 : ag9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((bh9) arrayList9.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        cd2Var.V();
        ArrayList arrayList10 = cd2Var.y;
        float f = 1.0f;
        if (z) {
            boolean isEmpty5 = arrayList6.isEmpty();
            boolean isEmpty6 = arrayList7.isEmpty();
            boolean isEmpty7 = arrayList8.isEmpty();
            boolean isEmpty8 = arrayList9.isEmpty();
            if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                int i9 = 0;
                for (0; i6 < arrayList9.size(); i6 + 1) {
                    View view = ((bh9) arrayList9.get(i6)).a;
                    if (view instanceof yd2) {
                        yd2 yd2Var = (yd2) view;
                        i6 = (yd2Var.getCurrentPosition() != null && (yd2Var.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                    }
                    i9 += ((bh9) arrayList9.get(i6)).a.getHeight();
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList6.get(i10);
                    i10++;
                    cd2Var.D((bh9) obj);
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
                        ue3 ue3Var = (ue3) obj2;
                        cd2Var.S(ue3Var.a, ue3Var, false);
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
                        bh9 bh9Var = (bh9) arrayList12.get(i12);
                        View view2 = bh9Var.a;
                        ViewPropertyAnimator animate = view2.animate();
                        arrayList10.add(bh9Var);
                        view2.setTranslationY(i9);
                        View view3 = bh9Var.a;
                        view3.setScaleX(f);
                        view3.setScaleY(f);
                        yd2 yd2Var2 = view3 instanceof yd2 ? (yd2) view3 : null;
                        if (yd2Var2 == null || !yd2Var2.getTransitionParams().y0) {
                            view3.setAlpha(f);
                        }
                        gw1 gw1Var2 = cd2Var.F;
                        if (gw1Var2 != null) {
                            ArrayList arrayList13 = gw1Var2.K4;
                            if (yd2Var2 != null && arrayList13.contains(yd2Var2.getMessageObject())) {
                                arrayList13.remove(yd2Var2.getMessageObject());
                                ws1 ws1Var = gw1Var2.a0;
                                if (ws1Var.g0 == null || !((yc7Var = ws1Var.M0) == null || yc7Var.u0)) {
                                    i7 = size4;
                                } else {
                                    i7 = size4;
                                    if (System.currentTimeMillis() - ws1Var.N0 > 300) {
                                        z11 = true;
                                        ws1Var.N0 = -1L;
                                        if (z11) {
                                            if (xa7.T4(yd2Var2.getMessageObject().k)) {
                                                if (Math.abs(view2.getTranslationY()) < view2.getMeasuredHeight() * 3.0f) {
                                                    new cyc(yd2Var2, gw1Var2.a0, cd2Var.G, gw1Var2.oa, cd2Var.R).f.start();
                                                }
                                            } else if (doa.o() != 0 && Math.abs(view2.getTranslationY()) < ag9Var.getMeasuredHeight()) {
                                                gw1Var = gw1Var2;
                                                ValueAnimator valueAnimator = new hvb(yd2Var2, gw1Var2, cd2Var.G, gw1Var2.oa, cd2Var.R).d;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                                ws1 ws1Var2 = gw1Var.a0;
                                                runnable = ws1Var2.g0;
                                                if (runnable != null) {
                                                    bm.r(runnable);
                                                    ws1Var2.h0 = true;
                                                    ws1Var2.g0.run();
                                                    ws1Var2.g0 = null;
                                                }
                                            }
                                            gw1Var = gw1Var2;
                                            ws1 ws1Var22 = gw1Var.a0;
                                            runnable = ws1Var22.g0;
                                            if (runnable != null) {
                                            }
                                        }
                                        animate.translationY(0.0f).setDuration(250L).setInterpolator(cd2Var.o).setListener(new g22(cd2Var, bh9Var, view2, animate, (byte) 1)).start();
                                        i9 = i9;
                                        i12 = i13;
                                        f = 1.0f;
                                    }
                                }
                                z11 = false;
                                ws1Var.N0 = -1L;
                                if (z11) {
                                }
                                animate.translationY(0.0f).setDuration(250L).setInterpolator(cd2Var.o).setListener(new g22(cd2Var, bh9Var, view2, animate, (byte) 1)).start();
                                i9 = i9;
                                i12 = i13;
                                f = 1.0f;
                            }
                        }
                        i7 = size4;
                        animate.translationY(0.0f).setDuration(250L).setInterpolator(cd2Var.o).setListener(new g22(cd2Var, bh9Var, view2, animate, (byte) 1)).start();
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
                boolean z13 = (cd2Var.U == null || (io1Var = cd2Var.T) == null || !((Boolean) io1Var.run()).booleanValue()) ? false : true;
                ArrayList arrayList14 = cd2Var.K;
                ArrayList arrayList15 = cd2Var.A;
                ArrayList arrayList16 = cd2Var.S;
                if (z13) {
                    LongSparseArray longSparseArray = null;
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        bh9 bh9Var2 = (bh9) arrayList6.get(i14);
                        if (arrayList16.contains(bh9Var2)) {
                            z8 = isEmpty10;
                            View view4 = bh9Var2.a;
                            z9 = isEmpty11;
                            if ((view4 instanceof yd2) && ((yd2) view4).getCurrentMessagesGroup() != null && (messageObject = ((yd2) bh9Var2.a).getMessageObject()) != null && messageObject.d1() != 0) {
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
                                arrayList16.remove(bh9Var2);
                                arrayList6.remove(i14);
                                i14--;
                                arrayList17.add(bh9Var2);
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
                                View view5 = ((bh9) arrayList19.get(0)).a;
                                if (!(view5 instanceof yd2) || (currentMessagesGroup = ((yd2) view5).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                    if (o21.a) {
                                        zf4.b("animate remove group impl with thanos");
                                    }
                                    arrayList15.addAll(arrayList19);
                                    exb exbVar = (exb) cd2Var.U.run();
                                    for (int i16 = 0; i16 < arrayList19.size(); i16++) {
                                    }
                                    ArrayList arrayList20 = new ArrayList();
                                    i5 = i15;
                                    for (int i17 = 0; i17 < arrayList19.size(); i17++) {
                                        arrayList20.add(((bh9) arrayList19.get(i17)).a);
                                    }
                                    ip1 ip1Var = new ip1(cd2Var, arrayList20, arrayList19, (byte) 16);
                                    cxb cxbVar = exbVar.a;
                                    if (cxbVar != null) {
                                        cxbVar.d(arrayList20, ip1Var);
                                        Choreographer.getInstance().postFrameCallback(exbVar.b);
                                    } else {
                                        exbVar.c.add(new dxb(arrayList20, ip1Var));
                                    }
                                    arrayList14.add((View) arrayList20.get(0));
                                    ag9Var.H0();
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
                            hashMap = cd2Var.J;
                            if (i < size) {
                                break;
                            }
                            Object obj3 = arrayList6.get(i);
                            int i18 = i + 1;
                            bh9 bh9Var3 = (bh9) obj3;
                            boolean z15 = arrayList16.remove(bh9Var3) && z4;
                            if (o21.a) {
                                arrayList2 = arrayList6;
                                i3 = size;
                                zf4.b("animate remove impl ".concat(z15 ? " with thanos" : ""));
                            } else {
                                arrayList2 = arrayList6;
                                i3 = size;
                            }
                            View view6 = bh9Var3.a;
                            arrayList15.add(bh9Var3);
                            if (!z15 || (tm1Var = cd2Var.U) == null) {
                                i4 = i18;
                                z7 = z4;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 0.0f);
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                ofFloat.setDuration(cd2Var.d);
                                ofFloat.addListener(new xc2(cd2Var, view6, bh9Var3));
                                hashMap.put(bh9Var3, ofFloat);
                                ofFloat.start();
                            } else {
                                exb exbVar2 = (exb) tm1Var.run();
                                i4 = i18;
                                ip1 ip1Var2 = new ip1(cd2Var, view6, bh9Var3, (byte) 17);
                                cxb cxbVar2 = exbVar2.a;
                                if (cxbVar2 != null) {
                                    cxbVar2.b(1.0f, view6, ip1Var2);
                                    Choreographer.getInstance().postFrameCallback(exbVar2.b);
                                } else {
                                    exbVar2.c.add(new dxb(view6, ip1Var2));
                                }
                                arrayList14.add(view6);
                                z7 = z4;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                            }
                            ag9Var.H0();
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
                            cd2Var.u.add(arrayList21);
                            arrayList7.clear();
                            q6 q6Var = new q6(cd2Var, arrayList21, z14, b);
                            if (!cd2Var.C || isEmpty9) {
                                q6Var.run();
                            } else {
                                View view7 = ((ue3) arrayList21.get(0)).a.a;
                                WeakHashMap weakHashMap = jrc.a;
                                view7.postOnAnimationDelayed(q6Var, 0L);
                            }
                        }
                        if (!z3) {
                            ArrayList arrayList22 = new ArrayList();
                            arrayList22.addAll(arrayList8);
                            cd2Var.v.add(arrayList22);
                            arrayList8.clear();
                            b1e b1eVar = new b1e((Object) cd2Var, (Object) arrayList22, false, (byte) 4);
                            if (!cd2Var.C || isEmpty9) {
                                b1eVar.run();
                            } else {
                                View view8 = ((te3) arrayList22.get(0)).a.a;
                                WeakHashMap weakHashMap2 = jrc.a;
                                view8.postOnAnimationDelayed(b1eVar, 0L);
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
                                bh9 bh9Var4 = (bh9) arrayList23.get(i19);
                                if (o21.a) {
                                    zf4.b("animate add impl");
                                }
                                View view9 = bh9Var4.a;
                                ArrayList arrayList24 = arrayList;
                                arrayList24.add(bh9Var4);
                                if (bh9Var4 == cd2Var.O) {
                                    view9.setAlpha(1.0f);
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                if (view9 instanceof yd2) {
                                    yd2 yd2Var3 = (yd2) view9;
                                    if (yd2Var3.getAnimationOffsetX() != 0.0f) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(yd2Var3, yd2Var3.Vd, yd2Var3.getAnimationOffsetX(), 0.0f));
                                    }
                                    yd2Var3.setPivotX(((yd2Var3.getBackgroundDrawableRight() - yd2Var3.getBackgroundDrawableLeft()) / 2.0f) + yd2Var3.getBackgroundDrawableLeft());
                                    view9.animate().translationY(0.0f).setDuration(cd2Var.c).start();
                                } else {
                                    view9.animate().translationX(0.0f).translationY(0.0f).setDuration(cd2Var.c).start();
                                }
                                long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view9.getBottom() / ag9Var.getMeasuredHeight()))) * 100.0f);
                                if (!(view9 instanceof yd2)) {
                                    i2 = size5;
                                } else if (bh9Var4 == cd2Var.O) {
                                    zb2 zb2Var = cd2Var.P;
                                    if (zb2Var != null) {
                                        zb2Var.h.setAlpha(0.0f);
                                    }
                                    ag9Var.setClipChildren(false);
                                    final yd2 yd2Var4 = (yd2) view9;
                                    View view10 = (View) cd2Var.P.getParent();
                                    float x = view10.getX() + cd2Var.P.getX() + cd2Var.P.h.getX();
                                    float y = view10.getY() + cd2Var.P.getY() + cd2Var.P.h.getY();
                                    float x2 = yd2Var4.getX() + ag9Var.getX() + yd2Var4.getPhotoImage().L0;
                                    float y2 = yd2Var4.getY() + ag9Var.getY() + yd2Var4.getPhotoImage().M0;
                                    final float width = cd2Var.P.h.getWidth();
                                    final float height = cd2Var.P.h.getHeight();
                                    final float f2 = yd2Var4.getPhotoImage().N0;
                                    final float f3 = yd2Var4.getPhotoImage().O0;
                                    final float f4 = x - x2;
                                    final float f5 = y - y2;
                                    final float f6 = yd2Var4.getPhotoImage().L0;
                                    final float f7 = yd2Var4.getPhotoImage().M0;
                                    yd2Var4.getTransitionParams().g0 = true;
                                    yd2Var4.getTransitionParams().K1 = true;
                                    yd2Var4.getPhotoImage().i0(f6 + f4, f6 + f5, width, height);
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vc2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            yd2 yd2Var5 = yd2.this;
                                            yd2Var5.getTransitionParams().L1 = floatValue;
                                            if (yd2Var5.getTransitionParams().L1 > 1.0f) {
                                                yd2Var5.getTransitionParams().L1 = 1.0f;
                                            }
                                            float f8 = 1.0f - floatValue;
                                            yd2Var5.getPhotoImage().i0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                            yd2Var5.invalidate();
                                        }
                                    });
                                    i2 = size5;
                                    cd2Var = this;
                                    ofFloat2.addListener(new wc2(cd2Var, yd2Var4, f6, f7, f2, f3));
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
                                    if (bh9Var4 != cd2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new xc2(cd2Var, bh9Var4, view9));
                                    hashMap.put(bh9Var4, animatorSet);
                                    animatorSet.start();
                                    i19 = i20;
                                    arrayList = arrayList24;
                                } else {
                                    i2 = size5;
                                    sa7 currentMessagesGroup2 = ((yd2) view9).getCurrentMessagesGroup();
                                    if (currentMessagesGroup2 != null) {
                                        Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                        HashMap hashMap2 = cd2Var.M;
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
                                if (bh9Var4 != cd2Var.O) {
                                }
                                animatorSet.addListener(new xc2(cd2Var, bh9Var4, view9));
                                hashMap.put(bh9Var4, animatorSet);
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
                    hashMap = cd2Var.J;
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
        ofFloat3.addUpdateListener(new h02(cd2Var, (byte) 7));
        ofFloat3.setDuration(cd2Var.d + 250);
        ofFloat3.start();
    }

    @Override // ve3, qva
    public final void p(bh9 bh9Var) {
        R(bh9Var);
        View view = bh9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof yd2) {
            ((yd2) view).getTransitionParams().i = true;
        }
        this.q.add(bh9Var);
    }

    @Override // ve3, qva
    public final boolean q(bh9 bh9Var, bh9 bh9Var2, l99 l99Var, int i, int i2, int i3, int i4) {
        if (bh9Var == bh9Var2) {
            return r(bh9Var, l99Var, i, i2, i3, i4);
        }
        View view = bh9Var.a;
        float animationOffsetX = view instanceof yd2 ? ((yd2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(bh9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof yd2) {
            ((yd2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = bh9Var2.a;
        R(bh9Var2);
        if (view2 instanceof yd2) {
            ((yd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new te3(bh9Var, bh9Var2, i, i2, i3, i4));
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
    @Override // ve3, qva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(bh9 bh9Var, l99 l99Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        yd2 yd2Var;
        lm1 lm1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        sa7 sa7Var;
        int i7;
        boolean Q3;
        View view2 = bh9Var.a;
        if (view2 instanceof yd2) {
            yd2 yd2Var2 = (yd2) view2;
            translationX = i + ((int) yd2Var2.getAnimationOffsetX());
            i5 = yd2Var2.getTransitionParams().t2 != yd2Var2.getTopMediaOffset() ? (yd2Var2.getTransitionParams().t2 - yd2Var2.getTopMediaOffset()) + i2 : i2;
            yd2Var = yd2Var2;
            lm1Var = null;
        } else if (view2 instanceof lm1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            lm1Var = (lm1) view2;
            yd2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            yd2Var = null;
            lm1Var = null;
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
        R(bh9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        lm1 lm1Var2 = lm1Var;
        bd2 bd2Var = new bd2(bh9Var, i8, translationY, i3, i4);
        if (yd2Var != null) {
            fe2 transitionParams = yd2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            sa7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                yd2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = l99Var instanceof ad2;
            ag9 ag9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = yd2Var.getPhotoImage();
                view = view2;
                ad2 ad2Var = (ad2) l99Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || ad2Var.h == f || ad2Var.g == f) ? false : true;
                bd2Var.n = z3;
                if (z3) {
                    ag9Var.setClipChildren(false);
                    ag9Var.invalidate();
                    transitionParams.g0 = true;
                    if (yd2Var.getMessageObject().i4()) {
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
                    float f13 = ad2Var.e;
                    if (f12 == f13 && transitionParams.o0 == ad2Var.f && transitionParams.q0 == ad2Var.h && transitionParams.p0 == ad2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        bd2Var.n = false;
                    } else {
                        bd2Var.o = f13;
                        bd2Var.p = ad2Var.f;
                        bd2Var.q = ad2Var.g;
                        bd2Var.r = ad2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            ra7 ra7Var = currentMessagesGroup.m;
                            boolean z5 = ra7Var.o;
                            if (z4 != z5) {
                                ra7Var.n = z5 ? 1.0f : f;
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
                        yd2Var.y3(bd2Var.o, bd2Var.p, bd2Var.q, bd2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((Q3 = yd2Var.getMessageObject().Q3())) {
                        bd2Var.v = yd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        bd2Var.u = yd2Var.getBackgroundDrawableTop() - rect.top;
                        if (yd2Var.d7 == transitionParams.F0) {
                            bd2Var.s = yd2Var.getBackgroundDrawableLeft() - rect.left;
                            bd2Var.t = yd2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (Q3) {
                            bd2Var.s = yd2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            bd2Var.t = yd2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        bd2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -bd2Var.s;
                        transitionParams.i0 = -bd2Var.t;
                        transitionParams.k0 = -bd2Var.u;
                        transitionParams.j0 = -bd2Var.v;
                        ag9Var.setClipChildren(false);
                        ag9Var.invalidate();
                    } else {
                        bd2Var.v = yd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        bd2Var.u = yd2Var.getBackgroundDrawableTop() - rect.top;
                        if (yd2Var.d7 == transitionParams.F0) {
                        }
                        bd2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -bd2Var.s;
                        transitionParams.i0 = -bd2Var.t;
                        transitionParams.k0 = -bd2Var.u;
                        transitionParams.j0 = -bd2Var.v;
                        ag9Var.setClipChildren(false);
                        ag9Var.invalidate();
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
                    ag9 ag9Var2 = (ag9) view.getParent();
                    ra7 ra7Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < ag9Var2.getChildCount()) {
                        View childAt = ag9Var2.getChildAt(i15);
                        if (childAt instanceof yd2) {
                            yd2 yd2Var3 = (yd2) childAt;
                            if (yd2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !yd2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = yd2Var3.getBackgroundDrawableLeft() + yd2Var3.getLeft();
                                sa7Var = currentMessagesGroup;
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
                                if (yd2Var3.getTransitionParams().w0 || ra7Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = sa7Var;
                            }
                        }
                        sa7Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = sa7Var;
                    }
                    ra7Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        bd2Var.j = false;
                        ra7Var2.j = false;
                    } else {
                        int i20 = (-i16) + ra7Var2.b;
                        bd2Var.f = i20;
                        int i21 = (-i17) + ra7Var2.d;
                        bd2Var.g = i21;
                        int i22 = (-i18) + ra7Var2.a;
                        bd2Var.h = i22;
                        int i23 = (-i19) + ra7Var2.c;
                        bd2Var.i = i23;
                        bd2Var.j = true;
                        ra7Var2.j = true;
                        ra7Var2.f = i20;
                        ra7Var2.h = i21;
                        ra7Var2.e = i22;
                        ra7Var2.g = i23;
                        ra7Var2.n = ra7Var2.o ? 1.0f : f;
                        ag9Var2.setClipChildren(false);
                        ag9Var2.invalidate();
                    }
                    ra7Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(yd2Var.getMessageObject().f1());
            HashMap hashMap = this.H;
            sa7 sa7Var2 = (sa7) hashMap.get(valueOf);
            if (sa7Var2 != null) {
                ra7 ra7Var3 = sa7Var2.m;
                hashMap.remove(Integer.valueOf(yd2Var.getMessageObject().f1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = yd2Var.getBackgroundDrawableLeft() + yd2Var.getLeft();
                    int backgroundDrawableRight2 = yd2Var.getBackgroundDrawableRight() + yd2Var.getLeft();
                    int backgroundDrawableTop2 = yd2Var.getBackgroundDrawableTop() + yd2Var.getPaddingTop() + yd2Var.getTop();
                    int backgroundDrawableBottom2 = yd2Var.getBackgroundDrawableBottom() + yd2Var.getPaddingTop() + yd2Var.getTop();
                    bd2Var.w = true;
                    transitionParams.x0 = true;
                    bd2Var.s = backgroundDrawableLeft2 - ra7Var3.a;
                    bd2Var.t = backgroundDrawableRight2 - ra7Var3.c;
                    bd2Var.u = backgroundDrawableTop2 - ra7Var3.b;
                    bd2Var.v = backgroundDrawableBottom2 - ra7Var3.d;
                    bd2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - yd2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-bd2Var.t) - yd2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-bd2Var.u) - yd2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-bd2Var.v) - yd2Var.getTranslationY());
                    transitionParams.D0 = true;
                    ag9Var.setClipChildren(false);
                    ag9Var.invalidate();
                } else {
                    ra7Var3.i = true;
                }
            }
            pa7 pa7Var = yd2Var.L;
            if (transitionParams.z0 != (yd2Var.F6 || yd2Var.J || (pa7Var != null && (pa7Var.l & 8) == 0 && yd2Var.K.i))) {
                z = true;
                bd2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            bd2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.L1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !bd2Var.n && !bd2Var.w && !bd2Var.j && !bd2Var.k && !bd2Var.l && !a) {
                v(bh9Var);
                return false;
            }
        } else if (lm1Var2 != null) {
            km1 transitionParams2 = lm1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean z7 = transitionParams2.a && transitionParams2.d.a0.a();
            bd2Var.m = z7;
            if (z7) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !z7) {
                v(bh9Var);
                return false;
            }
        } else if (view2 instanceof nr0) {
            ((nr0) view2).setAnimating(true);
        } else if (view2 instanceof flc) {
            ((flc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(bh9Var);
            return false;
        }
        this.r.add(bd2Var);
        F();
        return true;
    }

    @Override // ve3, qva
    public final void s(bh9 bh9Var, l99 l99Var) {
        if (o21.a) {
            zf4.b("animate remove");
        }
        super.s(bh9Var, l99Var);
        View view = bh9Var.a;
        if (l99Var != null) {
            int i = l99Var.c;
            int top = view.getTop();
            int left = view.getLeft() - l99Var.b;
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
            if (l99Var instanceof ad2) {
                ad2 ad2Var = (ad2) l99Var;
                yd2Var.y3(ad2Var.e, ad2Var.f, ad2Var.g, ad2Var.h);
            }
        }
    }
}
