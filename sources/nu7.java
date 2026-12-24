// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nu7 extends pmc implements yc4, kc4 {
    public static final /* synthetic */ int D3 = 0;
    public float A3;
    public VelocityTracker B3;
    public final /* synthetic */ su7 C3;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public float q3;
    public final hv7 r3;
    public boolean s3;
    public boolean t3;
    public boolean u3;
    public boolean v3;
    public boolean w3;
    public float x3;
    public float y3;
    public float z3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nu7(su7 su7Var, Context context, int i, f fVar, wf wfVar, qh qhVar) {
        super(context, r2, r3, false, fVar, wfVar, qhVar, r8);
        int i2;
        int i3;
        k0c k0cVar;
        k0c k0cVar2;
        this.C3 = su7Var;
        i2 = ((e) su7Var).currentAccount;
        i3 = ((e) su7Var).classGuid;
        k0cVar = ((e) su7Var).resourceProvider;
        this.q3 = -1.0f;
        k0cVar2 = ((e) su7Var).resourceProvider;
        this.r3 = new hv7(su7Var, k0cVar2, new rq6(this, (byte) 20));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        mu7 mu7Var = new mu7(this, i);
        this.f3 = mu7Var;
        setLayoutManager(mu7Var);
    }

    public static float Z1(int i, MotionEvent motionEvent) {
        float f = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < motionEvent.getPointerCount() && i2 < 2; i3++) {
            if (i3 != i) {
                f += motionEvent.getY(i3);
                i2++;
            }
        }
        if (i2 > 0) {
            return f / i2;
        }
        return 0.0f;
    }

    public static float a2(int i, MotionEvent motionEvent) {
        float f = 0.0f;
        float f2 = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < motionEvent.getPointerCount() && i2 < 2; i3++) {
            if (i3 != i) {
                if (i2 != 0) {
                    return (float) Math.hypot(motionEvent.getX(i3) - f, motionEvent.getY(i3) - f2);
                }
                f = motionEvent.getX(i3);
                f2 = motionEvent.getY(i3);
                i2++;
            }
        }
        return 0.0f;
    }

    @Override // bi9
    public final boolean O0(View view, float f, float f2) {
        if (!(view instanceof cd4)) {
            return true;
        }
        cd4 cd4Var = (cd4) view;
        tc4 tc4Var = cd4Var.L;
        return cd4Var.e0 <= 0.0f || tc4Var.getVisibility() != 0 || f2 < ((float) tc4Var.getTop()) || f2 > ((float) tc4Var.getBottom());
    }

    public final void T1() {
        int childCount;
        float top;
        su7 su7Var = this.C3;
        boolean V0 = su7Var.V0();
        if ((V0 || this.t3) && (childCount = getChildCount()) != 0) {
            if (!V0) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.t3 = false;
                return;
            }
            ku7 ku7Var = su7Var.Y[this.n3];
            View m = (ku7Var == null || !ku7Var.c) ? null : this.f3.m(ku7Var.e);
            if (m != null) {
                top = (ku7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += su7.S0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= su7.S0(childAt2, -1.0f);
                childAt2.setTranslationY(top - childAt2.getTop());
            }
            this.t3 = true;
        }
    }

    public final boolean U1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.w3 = false;
            this.v3 = false;
            this.u3 = false;
            return false;
        }
        int i = this.n3;
        su7 su7Var = this.C3;
        if (actionMasked != 5 || this.u3 || motionEvent.getPointerCount() != 2 || this.o3 || su7Var.U0(i)) {
            if (this.u3) {
                VelocityTracker velocityTracker = this.B3;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (actionMasked == 5) {
                    if (motionEvent.getPointerCount() == 2 && !this.w3) {
                        W1(motionEvent, -1, true);
                        return true;
                    }
                    if (this.w3) {
                        W1(motionEvent, -1, false);
                        return true;
                    }
                } else if (actionMasked != 2 || motionEvent.getPointerCount() < 2) {
                    if (actionMasked == 6) {
                        if (motionEvent.getPointerCount() == 2) {
                            X1(motionEvent);
                            return true;
                        }
                        if (this.w3) {
                            W1(motionEvent, motionEvent.getActionIndex(), false);
                            return true;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        X1(motionEvent);
                        this.u3 = false;
                        VelocityTracker velocityTracker2 = this.B3;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                            this.B3 = null;
                        }
                    }
                } else if (this.w3) {
                    if (a2(-1, motionEvent) > 0.0f) {
                        float f = m0c.f(this.y3, (float) (Math.log(r0 / this.x3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float Z1 = Z1(-1, motionEvent) + this.z3;
                        ku7 ku7Var = su7Var.Y[i];
                        if (ku7Var != null && ku7Var.h && ku7Var.i != Z1) {
                            z = true;
                        }
                        if (z) {
                            ku7Var.i = Z1;
                        }
                        pu7 pu7Var = su7Var.V;
                        if (pu7Var.a != f) {
                            pu7Var.c(f);
                            return true;
                        }
                        if (z) {
                            su7Var.m0(i);
                            return true;
                        }
                    }
                }
                return true;
            }
        } else if (a2(-1, motionEvent) >= bm.M(16.0f)) {
            this.u3 = true;
            I0();
            P0(true);
            getParent().requestDisallowInterceptTouchEvent(true);
            W1(motionEvent, -1, true);
            return true;
        }
        return false;
    }

    public final void V1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = wi6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z = wi6.a0;
            motionEvent.getX();
            if (z) {
                getWidth();
            }
            H(motionEvent.getX(), motionEvent.getY());
            return;
        }
        if (actionMasked != 2) {
            if ((actionMasked == 1 || actionMasked == 3) && this.o3) {
                this.o3 = false;
                throw null;
            }
            return;
        }
        float x = (motionEvent.getX() - 0.0f) * f;
        motionEvent.getY();
        if (this.o3) {
            float M = bm.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = ho4.z(max, M, 0.3f, M);
            }
            boolean z2 = max >= M;
            if (z2 == this.p3) {
                throw null;
            }
            this.p3 = z2;
            if (!z2) {
                throw null;
            }
            this.C3.O0();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W1(MotionEvent motionEvent, int i, boolean z) {
        ou7[] ou7VarArr;
        ku7 ku7Var;
        VelocityTracker velocityTracker;
        float f;
        float Z1 = Z1(i, motionEvent);
        su7 su7Var = this.C3;
        pu7 pu7Var = su7Var.V;
        ku7[] ku7VarArr = su7Var.Y;
        int i2 = this.n3;
        if (z) {
            pu7Var.c(pu7Var.a);
            int i3 = 0;
            while (true) {
                ou7VarArr = su7Var.b;
                if (i3 >= ou7VarArr.length) {
                    break;
                }
                if (i3 != i2) {
                    ku7VarArr[i3] = su7Var.t0(i3);
                }
                i3++;
            }
            nu7 nu7Var = ou7VarArr[i2].h;
            if (nu7Var != null) {
                float f2 = Float.MAX_VALUE;
                View view = null;
                for (int i4 = 0; i4 < nu7Var.getChildCount(); i4++) {
                    View childAt = nu7Var.getChildAt(i4);
                    if (RecyclerView.U(childAt) != -1) {
                        float translationY = childAt.getTranslationY() + childAt.getTop();
                        float S0 = su7.S0(childAt, -1.0f) + translationY;
                        float f3 = Z1 < translationY ? translationY - Z1 : Z1 > S0 ? Z1 - S0 : 0.0f;
                        if (f3 < f2) {
                            f2 = f3;
                            view = childAt;
                        }
                    }
                }
                if (view != null) {
                    float translationY2 = view.getTranslationY() + view.getTop();
                    float S02 = su7.S0(view, -1.0f);
                    ku7Var = new ku7();
                    ku7Var.h = true;
                    ku7Var.e = RecyclerView.U(view);
                    ku7Var.i = Z1;
                    ku7Var.j = S02 > 0.0f ? xu2.g(Z1, translationY2, S02, 1.0f, 0.0f) : 0.0f;
                    ku7Var.k = pu7Var.a;
                    ku7Var.l = translationY2;
                    ku7Var.m = translationY2 + S02;
                    ou7 ou7Var = ou7VarArr[i2];
                    int[] iArr = new int[2];
                    ou7Var.h.getLocationInWindow(iArr);
                    float f4 = iArr[1];
                    float K0 = su7Var.K0();
                    View view2 = su7Var.fragmentView;
                    if (view2 != null) {
                        view2.getLocationInWindow(iArr);
                        f = (iArr[1] - f4) + K0;
                    } else {
                        f = K0 - f4;
                    }
                    qu7 qu7Var = ou7Var.l;
                    LinearLayout linearLayout = ou7Var.m;
                    if (qu7Var != null && linearLayout != null && Boolean.TRUE.equals(ou7Var.p) && linearLayout.isAttachedToWindow()) {
                        qu7Var.getLocationInWindow(iArr);
                        f = Math.max(f, ((((((qu7Var.getScaleY() - 1.0f) * qu7Var.getHeight()) / 2.0f) + (iArr[1] - qu7Var.getTranslationY())) + linearLayout.getTop()) + linearLayout.getHeight()) - f4);
                    }
                    ku7Var.n = f + bm.M(6.0f);
                    ku7Var.o = nu7Var.getHeight() - nu7Var.getPaddingBottom();
                    if (ku7Var == null) {
                        ku7Var = su7Var.t0(i2);
                    }
                    ku7VarArr[i2] = ku7Var;
                    this.z3 = 0.0f;
                    velocityTracker = this.B3;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.B3 = velocityTracker;
                    }
                    velocityTracker.clear();
                    this.B3.addMovement(motionEvent);
                    this.A3 = a2(i, motionEvent);
                }
            }
            ku7Var = null;
            if (ku7Var == null) {
            }
            ku7VarArr[i2] = ku7Var;
            this.z3 = 0.0f;
            velocityTracker = this.B3;
            if (velocityTracker == null) {
            }
            velocityTracker.clear();
            this.B3.addMovement(motionEvent);
            this.A3 = a2(i, motionEvent);
        } else {
            ku7 ku7Var2 = ku7VarArr[i2];
            this.z3 = (ku7Var2 == null || !ku7Var2.h) ? 0.0f : ku7Var2.i - Z1;
        }
        this.w3 = true;
        this.x3 = Math.max(bm.M(16.0f), a2(i, motionEvent));
        this.y3 = pu7Var.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00c7, code lost:
    
        if (r7 > 0.5f) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c9, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cb, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c4, code lost:
    
        if (r7 < 0.5f) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        boolean z2;
        su7 su7Var = this.C3;
        pu7 pu7Var = su7Var.V;
        if (!this.w3) {
            return;
        }
        this.w3 = false;
        if (this.B3 != null && motionEvent.getPointerCount() >= 2) {
            this.B3.computeCurrentVelocity(1000);
            int pointerId = motionEvent.getPointerId(0);
            int pointerId2 = motionEvent.getPointerId(1);
            float x = motionEvent.getX(1) - motionEvent.getX(0);
            float y = motionEvent.getY(1) - motionEvent.getY(0);
            float hypot = (float) Math.hypot(x, y);
            if (hypot > 0.0f) {
                f = o40.A(this.B3.getYVelocity(pointerId2) - this.B3.getYVelocity(pointerId), y, (this.B3.getXVelocity(pointerId2) - this.B3.getXVelocity(pointerId)) * x, hypot);
                float max = Math.max(bm.M(16.0f), a2(-1, motionEvent));
                float f3 = (float) ((f / max) / 0.7884573820386862d);
                float f4 = pu7Var.b;
                float f5 = f4 <= 0.5f ? -1.0f : 1.0f;
                float f6 = (pu7Var.a - f4) * f5;
                f2 = f * f5;
                float f7 = (max - this.A3) * f5;
                if (f2 >= bm.M(300.0f) ? f2 <= (-bm.M(300.0f)) || f6 < 0.35f : f7 < bm.M(12.0f) && f6 < 0.35f) {
                }
                z2 = z == su7Var.U;
                float f8 = z ? 1.0f : 0.0f;
                if (!z2) {
                    f8 = pu7Var.b;
                }
                if (pu7Var.f) {
                    pu7Var.a(f8);
                } else {
                    pu7Var.f = false;
                    if (pu7Var.a == f8) {
                        pu7Var.b = f8;
                        pu7Var.g.v1();
                    } else {
                        pu7Var.a(f8);
                        l1b l1bVar = pu7Var.c;
                        if (l1bVar.f) {
                            l1bVar.a = f3;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                su7Var.H0();
                su7Var.P1(z, true);
                return;
            }
        }
        f = 0.0f;
        float max2 = Math.max(bm.M(16.0f), a2(-1, motionEvent));
        float f32 = (float) ((f / max2) / 0.7884573820386862d);
        float f42 = pu7Var.b;
        if (f42 <= 0.5f) {
        }
        float f62 = (pu7Var.a - f42) * f5;
        f2 = f * f5;
        float f72 = (max2 - this.A3) * f5;
        if (f2 >= bm.M(300.0f)) {
        }
        if (z == su7Var.U) {
        }
        if (z) {
        }
        if (!z2) {
        }
        if (pu7Var.f) {
        }
        if (z2) {
        }
    }

    public final boolean Y1(fc7 fc7Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        su7 su7Var = this.C3;
        ke4 ke4Var = su7Var.b0;
        boolean z = clickableSpan instanceof flc;
        TLRPC.User Z1 = z ? su7Var.getMessagesController().Z1(Utilities.A(((flc) clickableSpan).getURL())) : null;
        if (z) {
            if (Z1 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof ls4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = pze.b(url, url != null && s11.h(url));
        boolean z2 = b != null && ke4Var.b != null && url.equals(su7Var.c0) && SystemClock.uptimeMillis() - ke4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            su7Var.q0(su7Var.F0(this.n3, fc7Var, str, b), false, equals ? s11.C(Uri.parse(url)).toString() : null);
            su7Var.c0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            su7Var.getMessagesController().L3(Z1, null, su7Var, 0);
        }
        return true;
    }

    @Override // pmc, bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        su7 su7Var;
        ks1 ks1Var;
        int i = this.n3;
        if (i != 2 && (ks1Var = (su7Var = this.C3).x) != null && i == ks1Var.getCurrentPosition()) {
            float N1 = su7Var.N1(i);
            if (N1 != this.q3) {
                this.q3 = N1;
                su7Var.f2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.s3;
        if (!z && (view instanceof cd4) && ((cd4) view).R0) {
            return false;
        }
        if (!z && (view instanceof mc4) && ((mc4) view).P) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        if (!(view instanceof cd4)) {
            if (view instanceof mc4) {
                ((mc4) view).p();
                return;
            }
            return;
        }
        cd4 cd4Var = (cd4) view;
        if (cd4Var.G0 != hqa.T0) {
            fc7 fc7Var = cd4Var.R;
            if (fc7Var != null) {
                cd4Var.x(fc7Var, cd4Var.S);
            } else {
                cd4Var.a();
            }
        }
        cd4Var.B();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void l0(View view) {
        if (this.t3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o(Canvas canvas, View view, long j) {
        this.s3 = true;
        drawChild(canvas, view, j);
        this.s3 = false;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (U1(motionEvent)) {
            return true;
        }
        V1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        T1();
        Rect rect = this.F1;
        if (rect.isEmpty() || (view = this.E1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
        tx9 tx9Var = this.C1;
        if (tx9Var != null) {
            tx9Var.setBounds(rect);
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!U1(motionEvent)) {
            if (this.o3) {
                V1(motionEvent);
                return true;
            }
            if (motionEvent.getActionMasked() != 0) {
                V1(motionEvent);
            }
            return super.onTouchEvent(motionEvent);
        }
        if (!this.v3) {
            this.v3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.onTouchEvent(obtain);
            obtain.recycle();
        }
        return true;
    }
}
