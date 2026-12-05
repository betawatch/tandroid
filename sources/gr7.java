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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gr7 extends fhc implements ec4, pb4 {
    public static final /* synthetic */ int F3 = 0;
    public float A3;
    public VelocityTracker B3;
    public boolean C3;
    public boolean D3;
    public final /* synthetic */ lr7 E3;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public float q3;
    public final bs7 r3;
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
    public gr7(lr7 lr7Var, Context context, int i, f fVar, kf kfVar, eh ehVar) {
        super(context, r2, r3, false, fVar, kfVar, ehVar, r8);
        int i2;
        int i3;
        hvb hvbVar;
        hvb hvbVar2;
        this.E3 = lr7Var;
        i2 = ((e) lr7Var).currentAccount;
        i3 = ((e) lr7Var).classGuid;
        hvbVar = ((e) lr7Var).resourceProvider;
        this.q3 = -1.0f;
        hvbVar2 = ((e) lr7Var).resourceProvider;
        this.r3 = new bs7(lr7Var, hvbVar2, new mq6(this, (byte) 18));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        fr7 fr7Var = new fr7(this, i);
        this.f3 = fr7Var;
        setLayoutManager(fr7Var);
    }

    public static float X1(int i, MotionEvent motionEvent) {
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

    public static float Y1(int i, MotionEvent motionEvent) {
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

    @Override // td9
    public final boolean L0(View view, float f, float f2) {
        if (!(view instanceof ic4)) {
            return true;
        }
        ic4 ic4Var = (ic4) view;
        yb4 yb4Var = ic4Var.K;
        return ic4Var.d0 <= 0.0f || yb4Var.getVisibility() != 0 || f2 < ((float) yb4Var.getTop()) || f2 > ((float) yb4Var.getBottom());
    }

    public final void R1() {
        int childCount;
        float top;
        lr7 lr7Var = this.E3;
        boolean U0 = lr7Var.U0();
        if ((U0 || this.t3) && (childCount = getChildCount()) != 0) {
            if (!U0) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.t3 = false;
                return;
            }
            dr7 dr7Var = lr7Var.Y[this.n3];
            View m = (dr7Var == null || !dr7Var.c) ? null : this.f3.m(dr7Var.e);
            if (m != null) {
                top = (dr7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += lr7.R0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= lr7.R0(childAt2, -1.0f);
                childAt2.setTranslationY(top - childAt2.getTop());
            }
            this.t3 = true;
        }
    }

    public final boolean S1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.w3 = false;
            this.v3 = false;
            this.u3 = false;
            return false;
        }
        int i = this.n3;
        lr7 lr7Var = this.E3;
        if (actionMasked != 5 || this.u3 || motionEvent.getPointerCount() != 2 || this.o3 || lr7Var.T0(i)) {
            if (this.u3) {
                VelocityTracker velocityTracker = this.B3;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (actionMasked == 5) {
                    if (motionEvent.getPointerCount() == 2 && !this.w3) {
                        U1(motionEvent, -1, true);
                        return true;
                    }
                    if (this.w3) {
                        U1(motionEvent, -1, false);
                        return true;
                    }
                } else if (actionMasked != 2 || motionEvent.getPointerCount() < 2) {
                    if (actionMasked == 6) {
                        if (motionEvent.getPointerCount() == 2) {
                            V1(motionEvent);
                            return true;
                        }
                        if (this.w3) {
                            U1(motionEvent, motionEvent.getActionIndex(), false);
                            return true;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        V1(motionEvent);
                        this.u3 = false;
                        VelocityTracker velocityTracker2 = this.B3;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                            this.B3 = null;
                        }
                    }
                } else if (this.w3) {
                    if (Y1(-1, motionEvent) > 0.0f) {
                        float f = wub.f(this.y3, (float) (Math.log(r0 / this.x3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float X1 = X1(-1, motionEvent) + this.z3;
                        dr7 dr7Var = lr7Var.Y[i];
                        if (dr7Var != null && dr7Var.h && dr7Var.i != X1) {
                            z = true;
                        }
                        if (z) {
                            dr7Var.i = X1;
                        }
                        ir7 ir7Var = lr7Var.V;
                        if (ir7Var.a != f) {
                            ir7Var.c(f);
                            return true;
                        }
                        if (z) {
                            lr7Var.m0(i);
                            return true;
                        }
                    }
                }
                return true;
            }
        } else if (Y1(-1, motionEvent) >= pl.M(16.0f)) {
            this.u3 = true;
            G0();
            M0(true);
            getParent().requestDisallowInterceptTouchEvent(true);
            U1(motionEvent, -1, true);
            return true;
        }
        return false;
    }

    public final void T1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = ag6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z = ag6.a0;
            motionEvent.getX();
            if (z) {
                getWidth();
            }
            F(motionEvent.getX(), motionEvent.getY());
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
            float M = pl.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = tg4.A(max, M, 0.3f, M);
            }
            boolean z2 = max >= M;
            if (z2 == this.p3) {
                throw null;
            }
            this.p3 = z2;
            if (!z2) {
                throw null;
            }
            this.E3.N0();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U1(MotionEvent motionEvent, int i, boolean z) {
        hr7[] hr7VarArr;
        dr7 dr7Var;
        VelocityTracker velocityTracker;
        float f;
        float X1 = X1(i, motionEvent);
        lr7 lr7Var = this.E3;
        ir7 ir7Var = lr7Var.V;
        dr7[] dr7VarArr = lr7Var.Y;
        int i2 = this.n3;
        if (z) {
            ir7Var.c(ir7Var.a);
            int i3 = 0;
            while (true) {
                hr7VarArr = lr7Var.b;
                if (i3 >= hr7VarArr.length) {
                    break;
                }
                if (i3 != i2) {
                    dr7VarArr[i3] = lr7Var.s0(i3);
                }
                i3++;
            }
            gr7 gr7Var = hr7VarArr[i2].g;
            if (gr7Var != null) {
                float f2 = Float.MAX_VALUE;
                View view = null;
                for (int i4 = 0; i4 < gr7Var.getChildCount(); i4++) {
                    View childAt = gr7Var.getChildAt(i4);
                    if (RecyclerView.S(childAt) != -1) {
                        float translationY = childAt.getTranslationY() + childAt.getTop();
                        float R0 = lr7.R0(childAt, -1.0f) + translationY;
                        float f3 = X1 < translationY ? translationY - X1 : X1 > R0 ? X1 - R0 : 0.0f;
                        if (f3 < f2) {
                            f2 = f3;
                            view = childAt;
                        }
                    }
                }
                if (view != null) {
                    float translationY2 = view.getTranslationY() + view.getTop();
                    float R02 = lr7.R0(view, -1.0f);
                    dr7Var = new dr7();
                    dr7Var.h = true;
                    dr7Var.e = RecyclerView.S(view);
                    dr7Var.i = X1;
                    dr7Var.j = R02 > 0.0f ? zt2.i(X1, translationY2, R02, 1.0f, 0.0f) : 0.0f;
                    dr7Var.k = ir7Var.a;
                    dr7Var.l = translationY2;
                    dr7Var.m = translationY2 + R02;
                    hr7 hr7Var = hr7VarArr[i2];
                    int[] iArr = new int[2];
                    hr7Var.g.getLocationInWindow(iArr);
                    float f4 = iArr[1];
                    float J0 = lr7Var.J0();
                    View view2 = lr7Var.fragmentView;
                    if (view2 != null) {
                        view2.getLocationInWindow(iArr);
                        f = (iArr[1] - f4) + J0;
                    } else {
                        f = J0 - f4;
                    }
                    jr7 jr7Var = hr7Var.k;
                    LinearLayout linearLayout = hr7Var.l;
                    if (jr7Var != null && linearLayout != null && Boolean.TRUE.equals(hr7Var.o) && linearLayout.isAttachedToWindow()) {
                        jr7Var.getLocationInWindow(iArr);
                        f = Math.max(f, ((((((jr7Var.getScaleY() - 1.0f) * jr7Var.getHeight()) / 2.0f) + (iArr[1] - jr7Var.getTranslationY())) + linearLayout.getTop()) + linearLayout.getHeight()) - f4);
                    }
                    dr7Var.n = f + pl.M(6.0f);
                    dr7Var.o = gr7Var.getHeight() - gr7Var.getPaddingBottom();
                    if (dr7Var == null) {
                        dr7Var = lr7Var.s0(i2);
                    }
                    dr7VarArr[i2] = dr7Var;
                    this.z3 = 0.0f;
                    velocityTracker = this.B3;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.B3 = velocityTracker;
                    }
                    velocityTracker.clear();
                    this.B3.addMovement(motionEvent);
                    this.A3 = Y1(i, motionEvent);
                }
            }
            dr7Var = null;
            if (dr7Var == null) {
            }
            dr7VarArr[i2] = dr7Var;
            this.z3 = 0.0f;
            velocityTracker = this.B3;
            if (velocityTracker == null) {
            }
            velocityTracker.clear();
            this.B3.addMovement(motionEvent);
            this.A3 = Y1(i, motionEvent);
        } else {
            dr7 dr7Var2 = dr7VarArr[i2];
            this.z3 = (dr7Var2 == null || !dr7Var2.h) ? 0.0f : dr7Var2.i - X1;
        }
        this.w3 = true;
        this.x3 = Math.max(pl.M(16.0f), Y1(i, motionEvent));
        this.y3 = ir7Var.a;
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
    public final void V1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        boolean z2;
        lr7 lr7Var = this.E3;
        ir7 ir7Var = lr7Var.V;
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
                f = a10.z(this.B3.getYVelocity(pointerId2) - this.B3.getYVelocity(pointerId), y, (this.B3.getXVelocity(pointerId2) - this.B3.getXVelocity(pointerId)) * x, hypot);
                float max = Math.max(pl.M(16.0f), Y1(-1, motionEvent));
                float f3 = (float) ((f / max) / 0.7884573820386862d);
                float f4 = ir7Var.b;
                float f5 = f4 <= 0.5f ? -1.0f : 1.0f;
                float f6 = (ir7Var.a - f4) * f5;
                f2 = f * f5;
                float f7 = (max - this.A3) * f5;
                if (f2 >= pl.M(300.0f) ? f2 <= (-pl.M(300.0f)) || f6 < 0.35f : f7 < pl.M(12.0f) && f6 < 0.35f) {
                }
                z2 = z == lr7Var.U;
                float f8 = z ? 1.0f : 0.0f;
                if (!z2) {
                    f8 = ir7Var.b;
                }
                if (ir7Var.f) {
                    ir7Var.a(f8);
                } else {
                    ir7Var.f = false;
                    if (ir7Var.a == f8) {
                        ir7Var.b = f8;
                        ir7Var.g.q1();
                    } else {
                        ir7Var.a(f8);
                        axa axaVar = ir7Var.c;
                        if (axaVar.f) {
                            axaVar.a = f3;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                lr7Var.G0();
                lr7Var.I1(z, true);
                return;
            }
        }
        f = 0.0f;
        float max2 = Math.max(pl.M(16.0f), Y1(-1, motionEvent));
        float f32 = (float) ((f / max2) / 0.7884573820386862d);
        float f42 = ir7Var.b;
        if (f42 <= 0.5f) {
        }
        float f62 = (ir7Var.a - f42) * f5;
        f2 = f * f5;
        float f72 = (max2 - this.A3) * f5;
        if (f2 >= pl.M(300.0f)) {
        }
        if (z == lr7Var.U) {
        }
        if (z) {
        }
        if (!z2) {
        }
        if (ir7Var.f) {
        }
        if (z2) {
        }
    }

    public final boolean W1(e97 e97Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        lr7 lr7Var = this.E3;
        pd4 pd4Var = lr7Var.b0;
        boolean z = clickableSpan instanceof yfc;
        TLRPC.User X1 = z ? lr7Var.getMessagesController().X1(Utilities.A(((yfc) clickableSpan).getURL())) : null;
        if (z) {
            if (X1 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof pr4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = nte.b(url, url != null && l11.h(url));
        boolean z2 = b != null && pd4Var.b != null && url.equals(lr7Var.c0) && SystemClock.uptimeMillis() - pd4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            lr7Var.p0(lr7Var.D0(this.n3, e97Var, str, b), false, equals ? l11.C(Uri.parse(url)).toString() : null);
            lr7Var.c0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            lr7Var.getMessagesController().J3(X1, null, lr7Var, 0);
        }
        return true;
    }

    @Override // fhc, td9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lr7 lr7Var;
        is1 is1Var;
        int i = this.n3;
        if (i != 2 && (is1Var = (lr7Var = this.E3).x) != null && i == is1Var.getCurrentPosition()) {
            float G1 = lr7Var.G1(i);
            if (G1 != this.q3) {
                this.q3 = G1;
                lr7Var.Z1();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // td9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C3 = false;
        }
        if (!this.C3) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.D3) {
            this.D3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.C3 = false;
        return true;
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.s3;
        if (!z && (view instanceof ic4) && ((ic4) view).Q0) {
            return false;
        }
        if (!z && (view instanceof rb4) && ((rb4) view).P) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView
    public final void i0(View view) {
        super.i0(view);
        if (!(view instanceof ic4)) {
            if (view instanceof rb4) {
                ((rb4) view).p();
                return;
            }
            return;
        }
        ic4 ic4Var = (ic4) view;
        if (ic4Var.F0 != tla.R0) {
            e97 e97Var = ic4Var.Q;
            if (e97Var != null) {
                ic4Var.x(e97Var, ic4Var.R);
            } else {
                ic4Var.a();
            }
        }
        ic4Var.B();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void j0(View view) {
        if (this.t3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void m(Canvas canvas, View view, long j) {
        this.s3 = true;
        drawChild(canvas, view, j);
        this.s3 = false;
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (S1(motionEvent)) {
            return true;
        }
        T1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        R1();
        Rect rect = this.F1;
        if (rect.isEmpty() || (view = this.E1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
        fg0 fg0Var = this.C1;
        if (fg0Var != null) {
            fg0Var.setBounds(rect);
        }
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!S1(motionEvent)) {
            if (this.o3) {
                T1(motionEvent);
                return true;
            }
            if (motionEvent.getActionMasked() != 0) {
                T1(motionEvent);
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
