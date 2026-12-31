// default package

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class urf extends FrameLayout {
    public static final rh3 b0 = new rh3((byte) 4);
    public boolean H;
    public float I;
    public boolean J;
    public final int K;
    public boolean L;
    public boolean M;
    public final ep N;
    public final float O;
    public mrf P;
    public krf Q;
    public final vf0 R;
    public final Rect S;
    public boolean T;
    public final ArrayList U;
    public final ArrayList V;
    public ValueAnimator W;
    public final wue a;
    public float a0;
    public int b;
    public float c;
    public int d;
    public final View[] e;
    public final int[] f;
    public final SparseArray h;
    public int n;
    public int r;
    public int s;
    public VelocityTracker w;
    public AnimatorSet x;
    public boolean y;

    public urf(Context context, wue wueVar) {
        super(context);
        this.c = 1.0f;
        this.h = new SparseArray();
        this.N = new ep((int[]) null);
        this.R = new vf0(this, (byte) 15);
        this.S = new Rect();
        this.T = true;
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.a = wueVar;
        this.O = pm.d1(true, 0.3f);
        this.K = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.f = new int[2];
        this.e = new View[2];
        setClipChildren(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0013, code lost:
    
        if (r0 != (r4.P.e() - 1)) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(MotionEvent motionEvent, boolean z) {
        int i = this.b;
        if (!z) {
            if (i == 0) {
                this.a0 = 0.0f;
                return false;
            }
        }
        if (this.W == null && c(motionEvent) && (!z ? d(motionEvent) : f(motionEvent))) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.M = false;
            this.L = true;
            t();
            this.r = (int) (motionEvent.getX() + this.I);
            krf krfVar = this.Q;
            if (krfVar != null) {
                krfVar.setEnabled(false);
            }
            this.N.d();
            this.H = z;
            this.d = this.b + (z ? 1 : -1);
            J(1);
            View view = this.e[1];
            if (view != null) {
                if (z) {
                    D(view, r5[0].getMeasuredWidth());
                } else {
                    D(view, -r5[0].getMeasuredWidth());
                }
            }
            v(false);
            return true;
        }
        return false;
    }

    public final void B(boolean z) {
        onTouchEvent(null);
        mrf mrfVar = this.P;
        mrfVar.getClass();
        if (!(mrfVar instanceof p81)) {
            z = false;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        View[] viewArr = this.e;
        View view = viewArr[1];
        if (view != null) {
            removeView(view);
            viewArr[1] = null;
        }
        View view2 = viewArr[0];
        viewArr[1] = view2;
        int intValue = (view2 == null || view2.getTag() == null) ? 0 : ((Integer) viewArr[1].getTag()).intValue();
        if (this.P.e() == 0) {
            View view3 = viewArr[1];
            if (view3 != null) {
                removeView(view3);
                viewArr[1] = null;
            }
            View view4 = viewArr[0];
            if (view4 != null) {
                removeView(view4);
                viewArr[0] = null;
                return;
            }
            return;
        }
        if (this.b > this.P.e() - 1) {
            this.b = this.P.e() - 1;
        }
        int i = this.b;
        if (i < 0) {
            this.b = 0;
            i = 0;
        }
        int h = this.P.h(i);
        int[] iArr = this.f;
        iArr[0] = h;
        View d = this.P.d(h);
        viewArr[0] = d;
        this.P.b(d, this.b, iArr[0]);
        addView(viewArr[0]);
        viewArr[0].setVisibility(0);
        if ((viewArr[0].getTag() == null ? 0 : ((Integer) viewArr[0].getTag()).intValue()) == intValue) {
            z = false;
        }
        if (z) {
            this.Q.getClass();
        }
        l(z);
        if (!z) {
            View view5 = viewArr[1];
            if (view5 != null) {
                removeView(view5);
                viewArr[1] = null;
                return;
            }
            return;
        }
        this.x = new AnimatorSet();
        View view6 = viewArr[1];
        if (view6 != null) {
            D(view6, 0.0f);
        }
        View view7 = viewArr[0];
        if (view7 != null) {
            D(view7, -getMeasuredWidth());
        }
        View view8 = viewArr[1];
        if (view8 != null) {
            this.x.playTogether(G(view8, getMeasuredWidth()));
        }
        View view9 = viewArr[0];
        if (view9 != null) {
            this.x.playTogether(G(view9, 0.0f));
        }
        v(true);
        krf krfVar = this.Q;
        krfVar.a = 0.0f;
        krfVar.w.n1();
        this.Q.invalidate();
        byte b = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new irf(this, b));
        this.x.playTogether(ofFloat);
        this.x.setInterpolator(b0);
        this.x.setDuration(220L);
        this.x.addListener(new jrf(this, b));
        this.Q.setEnabled(false);
        this.y = true;
        this.x.start();
    }

    public final boolean C(int i) {
        byte b = 0;
        if (i != this.b) {
            ValueAnimator valueAnimator = this.W;
            if (valueAnimator != null) {
                if (this.d != i) {
                    valueAnimator.cancel();
                    this.W = null;
                }
            }
            boolean z = this.b < i;
            this.H = z;
            this.d = i;
            J(1);
            x(i, z);
            View[] viewArr = this.e;
            View view = viewArr[0];
            int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
            if (z) {
                D(viewArr[1], measuredWidth);
            } else {
                D(viewArr[1], -measuredWidth);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.W = ofFloat;
            ofFloat.addUpdateListener(new irf(this, b));
            this.W.addListener(new jrf(this, b));
            this.W.setDuration(getManualScrollDuration());
            this.W.setInterpolator(t43.h);
            this.W.start();
            return true;
        }
        return false;
    }

    public void D(View view, float f) {
        int i;
        int round = Math.round(f);
        int round2 = Math.round(view.getTranslationX());
        view.setTranslationX(round);
        if (view != this.e[0] || (i = round2 - round) == 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((a35) arrayList.get(i2)).a.h(i, 0);
            i2++;
        }
    }

    public void E() {
        View[] viewArr = this.e;
        View view = viewArr[0];
        View view2 = viewArr[1];
        viewArr[0] = view2;
        viewArr[1] = view;
        int i = this.b;
        int i2 = this.d;
        this.b = i2;
        this.d = i;
        this.c = 1.0f - this.c;
        int[] iArr = this.f;
        int i3 = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i3;
        r(view2, view, i2, i);
    }

    public int F() {
        return 16;
    }

    public final ValueAnimator G(View view, float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(view.getTranslationX(), f);
        ofFloat.addUpdateListener(new ji2(this, view, (byte) 2));
        ofFloat.addListener(new lrf(this, view, f));
        return ofFloat;
    }

    public final void I() {
        int[] iArr = this.f;
        if (iArr[0] != this.P.h(this.b)) {
            J(0);
            View[] viewArr = this.e;
            View view = viewArr[1];
            if (view != null) {
                this.h.put(iArr[1], view);
                removeView(viewArr[1]);
                viewArr[1] = null;
            }
            D(viewArr[0], 0.0f);
            v(true);
        }
    }

    public final void J(int i) {
        int i2 = i == 0 ? this.b : this.d;
        if (i2 < 0 || i2 >= this.P.e()) {
            return;
        }
        View[] viewArr = this.e;
        View view = viewArr[i];
        SparseArray sparseArray = this.h;
        int[] iArr = this.f;
        if (view == null) {
            int h = this.P.h(i2);
            iArr[i] = h;
            View view2 = (View) sparseArray.get(h);
            if (view2 == null) {
                view2 = this.P.d(iArr[i]);
            } else {
                sparseArray.remove(iArr[i]);
            }
            if (view2.getParent() != null) {
                ((ViewGroup) view2.getParent()).removeView(view2);
            }
            addView(view2);
            view2.setTranslationX(i != 0 ? getMeasuredWidth() : 0.0f);
            viewArr[i] = view2;
            this.P.b(view2, i2, iArr[i]);
            viewArr[i].setVisibility(0);
            return;
        }
        if (iArr[i] == this.P.h(i2)) {
            this.P.b(viewArr[i], i2, iArr[i]);
            viewArr[i].setVisibility(0);
            return;
        }
        sparseArray.put(iArr[i], viewArr[i]);
        viewArr[i].setVisibility(8);
        removeView(viewArr[i]);
        int h2 = this.P.h(i2);
        iArr[i] = h2;
        View view3 = (View) sparseArray.get(h2);
        if (view3 == null) {
            view3 = this.P.d(iArr[i]);
        } else {
            sparseArray.remove(iArr[i]);
        }
        view3.setTranslationX(i != 0 ? getMeasuredWidth() : 0.0f);
        addView(view3);
        viewArr[i] = view3;
        view3.setVisibility(0);
        mrf mrfVar = this.P;
        mrfVar.b(viewArr[i], i2, mrfVar.h(i2));
    }

    public boolean c(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (i != 0) {
            if (!this.y && !this.L) {
                boolean z = i > 0;
                int i2 = this.b;
                if (z ? i2 != this.P.e() - 1 : i2 != 0) {
                }
            }
            return true;
        }
        return false;
    }

    public boolean d(MotionEvent motionEvent) {
        return true;
    }

    public boolean f(MotionEvent motionEvent) {
        return c(motionEvent);
    }

    public float getAvailableTranslationX() {
        return pm.q.x;
    }

    public int getCurrentPosition() {
        return this.b;
    }

    public float getCurrentPositionAlpha() {
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view == null || view.getVisibility() != 0) {
            return 0.0f;
        }
        return Utilities.i(1.0f - Math.abs(viewArr[0].getTranslationX() / getAvailableTranslationX()), 1.0f, 0.0f);
    }

    public View getCurrentView() {
        return this.e[0];
    }

    public long getManualScrollDuration() {
        return 540L;
    }

    public int getNextPosition() {
        return this.d;
    }

    public float getNextPositionAlpha() {
        View[] viewArr = this.e;
        View view = viewArr[1];
        if (view == null || view.getVisibility() != 0) {
            return 0.0f;
        }
        return Utilities.i(1.0f - Math.abs(viewArr[1].getTranslationX() / getAvailableTranslationX()), 1.0f, 0.0f);
    }

    public float getPositionAnimated() {
        float f;
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view == null || view.getVisibility() != 0) {
            f = 0.0f;
        } else {
            f = (this.b * Utilities.i(1.0f - Math.abs(viewArr[0].getTranslationX() / getAvailableTranslationX()), 1.0f, 0.0f)) + 0.0f;
        }
        View view2 = viewArr[1];
        if (view2 == null || view2.getVisibility() != 0) {
            return f;
        }
        return (this.d * Utilities.i(1.0f - Math.abs(viewArr[1].getTranslationX() / getAvailableTranslationX()), 1.0f, 0.0f)) + f;
    }

    public View[] getViewPages() {
        return this.e;
    }

    public final void h() {
        boolean z;
        float f;
        VelocityTracker velocityTracker = this.w;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.K);
        }
        if (this.L) {
            View[] viewArr = this.e;
            float x = viewArr[0].getX();
            this.x = new AnimatorSet();
            if (this.I == 0.0f) {
                z = Math.abs(x) < ((float) viewArr[0].getMeasuredWidth()) / 3.0f;
                this.J = z;
            } else if (this.H) {
                View view = viewArr[1];
                if (view != null) {
                    z = view.getX() > ((float) (viewArr[0].getMeasuredWidth() >> 1));
                    this.J = z;
                } else {
                    this.J = false;
                    z = false;
                }
            } else {
                z = viewArr[0].getX() < ((float) (viewArr[0].getMeasuredWidth() >> 1));
                this.J = z;
            }
            if (z) {
                f = Math.abs(x);
                boolean z2 = this.H;
                AnimatorSet animatorSet = this.x;
                if (z2) {
                    animatorSet.playTogether(G(viewArr[0], 0.0f));
                    View view2 = viewArr[1];
                    if (view2 != null) {
                        this.x.playTogether(G(view2, view2.getMeasuredWidth()));
                    }
                } else {
                    animatorSet.playTogether(G(viewArr[0], 0.0f));
                    View view3 = viewArr[1];
                    if (view3 != null) {
                        this.x.playTogether(G(view3, -view3.getMeasuredWidth()));
                    }
                }
            } else if (this.d >= 0) {
                f = viewArr[0].getMeasuredWidth() - Math.abs(x);
                boolean z3 = this.H;
                AnimatorSet animatorSet2 = this.x;
                if (z3) {
                    animatorSet2.playTogether(G(viewArr[0], -r4.getMeasuredWidth()));
                    View view4 = viewArr[1];
                    if (view4 != null) {
                        this.x.playTogether(G(view4, 0.0f));
                    }
                } else {
                    animatorSet2.playTogether(G(viewArr[0], r4.getMeasuredWidth()));
                    View view5 = viewArr[1];
                    if (view5 != null) {
                        this.x.playTogether(G(view5, 0.0f));
                    }
                }
            } else {
                f = 0.0f;
            }
            byte b = 3;
            if (this.d < 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, this.J ? 0.0f : 1.0f);
                ofFloat.addUpdateListener(new irf(this, b));
                this.x.playTogether(ofFloat);
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(this.R);
            this.x.playTogether(ofFloat2);
            this.x.setInterpolator(b0);
            getMeasuredWidth();
            this.x.setDuration(Math.max(ws7.f2, Math.min((int) (((f / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
            this.x.addListener(new jrf(this, b));
            this.x.start();
            this.y = true;
            this.L = false;
            v(false);
        } else {
            this.M = false;
            krf krfVar = this.Q;
            if (krfVar != null) {
                krfVar.setEnabled(true);
            }
        }
        VelocityTracker velocityTracker2 = this.w;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.w = null;
        }
    }

    public final boolean i() {
        boolean z;
        if (!this.y) {
            return false;
        }
        boolean z2 = this.J;
        View[] viewArr = this.e;
        if (z2) {
            if (Math.abs(viewArr[0].getTranslationX()) < 1.0f) {
                D(viewArr[0], 0.0f);
                View view = viewArr[1];
                if (view != null) {
                    D(view, viewArr[0].getMeasuredWidth() * (this.H ? 1 : -1));
                }
                z = true;
            }
            z = false;
        } else {
            if (Math.abs(viewArr[1].getTranslationX()) < 1.0f) {
                D(viewArr[0], r0.getMeasuredWidth() * (this.H ? -1 : 1));
                View view2 = viewArr[1];
                if (view2 != null) {
                    D(view2, 0.0f);
                }
                z = true;
            }
            z = false;
        }
        v(true);
        if (z) {
            AnimatorSet animatorSet = this.x;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.x = null;
            }
            this.y = false;
        }
        return this.y;
    }

    public final trf k(int i, boolean z) {
        krf krfVar = new krf(this, getContext(), z, i, this.a);
        this.Q = krfVar;
        krfVar.r = F();
        this.Q.setDelegate(new ina((Object) this, (byte) 10));
        l(false);
        return this.Q;
    }

    public final void l(boolean z) {
        krf krfVar;
        if (this.P == null || (krfVar = this.Q) == null) {
            return;
        }
        krfVar.d();
        for (int i = 0; i < this.P.e(); i++) {
            this.P.getClass();
            this.Q.a(this.P.f(i), this.P.g(i));
        }
        b();
        if (z) {
            u98 u98Var = this.Q.w;
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) t43.f);
            TransitionManager.beginDelayedTransition(u98Var, transitionSet);
        }
        this.Q.b();
    }

    public final View n(ViewGroup viewGroup, float f, float f2) {
        View n;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                Rect rect = this.S;
                childAt.getHitRect(rect);
                if (!rect.contains((int) f, (int) f2)) {
                    continue;
                } else {
                    if (childAt.canScrollHorizontally(-1)) {
                        return childAt;
                    }
                    if ((childAt instanceof ViewGroup) && (n = n((ViewGroup) childAt, f - rect.left, f2 - rect.top)) != null) {
                        return n;
                    }
                }
            }
        }
        return null;
    }

    public final float o(int i) {
        return getMeasuredWidth() == 0 ? o3i.b(1 - Math.abs(getCurrentPosition() - i), 0, 1) : o3i.a(1.0f - Math.abs(getPositionAnimated() - i), 0.0f, 1.0f);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        krf krfVar = this.Q;
        if (krfVar != null && krfVar.N) {
            return false;
        }
        if (i()) {
            return true;
        }
        onTouchEvent(motionEvent);
        return this.L;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return z(motionEvent);
    }

    public final boolean q() {
        ValueAnimator valueAnimator = this.W;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.T && this.M && !this.L) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setAdapter(mrf mrfVar) {
        this.P = mrfVar;
        int h = mrfVar.h(this.b);
        int[] iArr = this.f;
        iArr[0] = h;
        View d = mrfVar.d(h);
        View[] viewArr = this.e;
        viewArr[0] = d;
        if (d == null && this.b != 0) {
            this.b = 0;
            int h2 = mrfVar.h(0);
            iArr[0] = h2;
            viewArr[0] = mrfVar.d(h2);
        }
        mrfVar.b(viewArr[0], this.b, iArr[0]);
        addView(viewArr[0]);
        viewArr[0].setVisibility(0);
        l(false);
    }

    public void setAllowDisallowInterceptTouch(boolean z) {
        this.T = z;
    }

    public void setPosition(int i) {
        if (this.P == null) {
            this.b = i;
            v(false);
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        View[] viewArr = this.e;
        View view = viewArr[1];
        if (view != null) {
            this.h.put(this.f[1], view);
            removeView(viewArr[1]);
            viewArr[1] = null;
        }
        int i2 = this.b;
        if (i2 != i) {
            this.b = i;
            this.d = 0;
            this.c = 1.0f;
            View view2 = viewArr[0];
            J(0);
            r(viewArr[0], view2, this.b, i2);
            D(viewArr[0], 0.0f);
            krf krfVar = this.Q;
            if (krfVar != null) {
                krfVar.g(this.c, this.d, this.b);
            }
            v(true);
        }
    }

    public final void v(boolean z) {
        Iterator it = this.U.iterator();
        if (it.hasNext()) {
            throw zo6.l(it);
        }
        u(z);
    }

    public void x(int i, boolean z) {
        w(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x027d, code lost:
    
        r7 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean z(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float f3;
        View n;
        krf krfVar = this.Q;
        if (krfVar == null || !krfVar.N) {
            if (motionEvent != null) {
                VelocityTracker velocityTracker = this.w;
                if (velocityTracker == null) {
                    velocityTracker = VelocityTracker.obtain();
                    this.w = velocityTracker;
                }
                velocityTracker.addMovement(motionEvent);
            }
            View[] viewArr = this.e;
            byte b = 1;
            if (motionEvent != null && motionEvent.getAction() == 0 && i()) {
                this.L = true;
                t();
                this.n = motionEvent.getPointerId(0);
                int x = (int) motionEvent.getX();
                this.r = x;
                if (!this.H) {
                    if (viewArr[1] != null) {
                        if (x < viewArr[1].getTranslationX() + r5.getMeasuredWidth()) {
                            E();
                            this.H = true;
                            this.I = viewArr[0].getTranslationX();
                        } else {
                            this.I = viewArr[0].getTranslationX();
                        }
                    }
                } else if (x < viewArr[0].getTranslationX() + viewArr[0].getMeasuredWidth()) {
                    this.I = viewArr[0].getTranslationX();
                } else {
                    E();
                    this.H = false;
                    this.I = viewArr[0].getTranslationX();
                }
                this.x.removeAllListeners();
                this.x.cancel();
                this.y = false;
            } else if (motionEvent != null && motionEvent.getAction() == 0) {
                this.I = 0.0f;
            }
            if (this.L || motionEvent == null || (n = n(this, motionEvent.getX(), motionEvent.getY())) == null || (!n.canScrollHorizontally(1) && !n.canScrollHorizontally(-1))) {
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.L && !this.M) {
                    this.n = motionEvent.getPointerId(0);
                    this.M = true;
                    this.r = (int) motionEvent.getX();
                    this.s = (int) motionEvent.getY();
                } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.n) {
                    int x2 = (int) ((motionEvent.getX() - this.r) + this.I);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.s);
                    if (this.L && (!this.H ? x2 < 0 : x2 > 0)) {
                        if (!A(motionEvent, x2 < 0)) {
                            this.M = true;
                            this.L = false;
                            D(viewArr[0], 0.0f);
                            View view = viewArr[1];
                            if (view != null) {
                                D(view, this.H ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            this.d = 0;
                            this.c = 1.0f;
                            krf krfVar2 = this.Q;
                            if (krfVar2 != null) {
                                krfVar2.g(1.0f, 0, this.b);
                            }
                            v(false);
                        }
                    }
                    if (this.M && !this.L) {
                        int x3 = (int) (motionEvent.getX() - this.r);
                        if (Math.abs(x3) >= this.O && Math.abs(x3) > abs) {
                            A(motionEvent, x2 < 0);
                        }
                    } else if (this.L) {
                        float abs2 = Math.abs(x2) / viewArr[0].getMeasuredWidth();
                        if (this.d == -1) {
                            this.a0 = abs2;
                        } else {
                            D(viewArr[0], x2);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                if (this.H) {
                                    D(view2, viewArr[0].getMeasuredWidth() + x2);
                                } else {
                                    D(view2, x2 - viewArr[0].getMeasuredWidth());
                                }
                            }
                        }
                        float f4 = 1.0f - abs2;
                        this.c = f4;
                        krf krfVar3 = this.Q;
                        if (krfVar3 != null) {
                            krfVar3.g(f4, this.d, this.b);
                        }
                        v(false);
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.n && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker2 = this.w;
                    if (velocityTracker2 != null) {
                        velocityTracker2.computeCurrentVelocity(1000, this.K);
                    }
                    if (motionEvent == null || motionEvent.getAction() == 3) {
                        f = 0.0f;
                        f2 = 0.0f;
                    } else {
                        f = this.w.getXVelocity();
                        f2 = this.w.getYVelocity();
                        if (!this.L && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                            A(motionEvent, f < 0.0f);
                        }
                    }
                    if (this.L) {
                        float x4 = viewArr[0].getX();
                        this.x = new AnimatorSet();
                        if (this.I != 0.0f) {
                            float abs3 = Math.abs(f);
                            boolean z2 = this.H;
                            if (abs3 > 1500.0f) {
                                z = z2 ? false : false;
                                this.J = z;
                            } else if (z2) {
                                View view3 = viewArr[1];
                                if (view3 != null) {
                                    z = view3.getX() > ((float) (viewArr[0].getMeasuredWidth() >> 1));
                                    this.J = z;
                                } else {
                                    this.J = false;
                                    z = false;
                                }
                            } else {
                                z = viewArr[0].getX() < ((float) (viewArr[0].getMeasuredWidth() >> 1));
                                this.J = z;
                            }
                        } else {
                            z = Math.abs(x4) < ((float) viewArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                            this.J = z;
                        }
                        if (z) {
                            f3 = Math.abs(x4);
                            boolean z3 = this.H;
                            AnimatorSet animatorSet = this.x;
                            if (z3) {
                                animatorSet.playTogether(G(viewArr[0], 0.0f));
                                View view4 = viewArr[1];
                                if (view4 != null) {
                                    this.x.playTogether(G(view4, view4.getMeasuredWidth()));
                                }
                            } else {
                                animatorSet.playTogether(G(viewArr[0], 0.0f));
                                View view5 = viewArr[1];
                                if (view5 != null) {
                                    this.x.playTogether(G(view5, -view5.getMeasuredWidth()));
                                }
                            }
                        } else if (this.d >= 0) {
                            f3 = viewArr[0].getMeasuredWidth() - Math.abs(x4);
                            boolean z4 = this.H;
                            AnimatorSet animatorSet2 = this.x;
                            if (z4) {
                                animatorSet2.playTogether(G(viewArr[0], -r7.getMeasuredWidth()));
                                View view6 = viewArr[1];
                                if (view6 != null) {
                                    this.x.playTogether(G(view6, 0.0f));
                                }
                            } else {
                                animatorSet2.playTogether(G(viewArr[0], r7.getMeasuredWidth()));
                                View view7 = viewArr[1];
                                if (view7 != null) {
                                    this.x.playTogether(G(view7, 0.0f));
                                }
                            }
                        } else {
                            f3 = 0.0f;
                        }
                        if (this.d < 0) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, this.J ? 0.0f : 1.0f);
                            ofFloat.addUpdateListener(new irf(this, b));
                            this.x.playTogether(ofFloat);
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat2.addUpdateListener(this.R);
                        this.x.playTogether(ofFloat2);
                        this.x.setInterpolator(b0);
                        float measuredWidth = getMeasuredWidth() / 2;
                        float sin = (((float) Math.sin((Math.min(1.0f, (f3 * 1.0f) / r2) - 0.5f) * 0.47123894f)) * measuredWidth) + measuredWidth;
                        this.x.setDuration(Math.max(ws7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(sin / r5) * 1000.0f) << 2 : (int) (((f3 / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                        this.x.addListener(new jrf(this, b));
                        this.x.start();
                        this.y = true;
                        this.L = false;
                        v(false);
                    } else {
                        this.M = false;
                        krf krfVar4 = this.Q;
                        if (krfVar4 != null) {
                            krfVar4.setEnabled(true);
                        }
                    }
                    VelocityTracker velocityTracker3 = this.w;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.w = null;
                    }
                }
                if (this.L || this.M) {
                    return true;
                }
            }
        }
        return false;
    }

    public void b() {
    }

    public void p() {
    }

    public void s() {
    }

    public void t() {
    }

    public void u(boolean z) {
    }

    public void w(int i) {
    }

    public void y(int i) {
    }

    public void r(View view, View view2, int i, int i2) {
    }
}
