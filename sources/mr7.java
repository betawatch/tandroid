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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mr7 extends mhc implements ic4, tb4 {
    public static final /* synthetic */ int G3 = 0;
    public float A3;
    public float B3;
    public VelocityTracker C3;
    public boolean D3;
    public boolean E3;
    public final /* synthetic */ rr7 F3;
    public final int o3;
    public boolean p3;
    public boolean q3;
    public float r3;
    public final hs7 s3;
    public boolean t3;
    public boolean u3;
    public boolean v3;
    public boolean w3;
    public boolean x3;
    public float y3;
    public float z3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mr7(rr7 rr7Var, Context context, int i, f fVar, qf qfVar, kh khVar) {
        super(context, r2, r3, false, fVar, qfVar, khVar, r8);
        int i2;
        int i3;
        nvb nvbVar;
        nvb nvbVar2;
        this.F3 = rr7Var;
        i2 = ((e) rr7Var).currentAccount;
        i3 = ((e) rr7Var).classGuid;
        nvbVar = ((e) rr7Var).resourceProvider;
        this.r3 = -1.0f;
        nvbVar2 = ((e) rr7Var).resourceProvider;
        this.s3 = new hs7(rr7Var, nvbVar2, new sq6(this, (byte) 18));
        this.o3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        lr7 lr7Var = new lr7(this, i);
        this.g3 = lr7Var;
        setLayoutManager(lr7Var);
    }

    public static float Y1(int i, MotionEvent motionEvent) {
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

    public static float Z1(int i, MotionEvent motionEvent) {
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

    @Override // ce9
    public final boolean M0(View view, float f, float f2) {
        if (!(view instanceof mc4)) {
            return true;
        }
        mc4 mc4Var = (mc4) view;
        cc4 cc4Var = mc4Var.K;
        return mc4Var.d0 <= 0.0f || cc4Var.getVisibility() != 0 || f2 < ((float) cc4Var.getTop()) || f2 > ((float) cc4Var.getBottom());
    }

    public final void S1() {
        int childCount;
        float top;
        rr7 rr7Var = this.F3;
        boolean U0 = rr7Var.U0();
        if ((U0 || this.u3) && (childCount = getChildCount()) != 0) {
            if (!U0) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.u3 = false;
                return;
            }
            jr7 jr7Var = rr7Var.Y[this.o3];
            View m = (jr7Var == null || !jr7Var.c) ? null : this.g3.m(jr7Var.e);
            if (m != null) {
                top = (jr7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += rr7.R0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= rr7.R0(childAt2, -1.0f);
                childAt2.setTranslationY(top - childAt2.getTop());
            }
            this.u3 = true;
        }
    }

    public final boolean T1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.x3 = false;
            this.w3 = false;
            this.v3 = false;
            return false;
        }
        int i = this.o3;
        rr7 rr7Var = this.F3;
        if (actionMasked != 5 || this.v3 || motionEvent.getPointerCount() != 2 || this.p3 || rr7Var.T0(i)) {
            if (this.v3) {
                VelocityTracker velocityTracker = this.C3;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (actionMasked == 5) {
                    if (motionEvent.getPointerCount() == 2 && !this.x3) {
                        V1(motionEvent, -1, true);
                        return true;
                    }
                    if (this.x3) {
                        V1(motionEvent, -1, false);
                        return true;
                    }
                } else if (actionMasked != 2 || motionEvent.getPointerCount() < 2) {
                    if (actionMasked == 6) {
                        if (motionEvent.getPointerCount() == 2) {
                            W1(motionEvent);
                            return true;
                        }
                        if (this.x3) {
                            V1(motionEvent, motionEvent.getActionIndex(), false);
                            return true;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        W1(motionEvent);
                        this.v3 = false;
                        VelocityTracker velocityTracker2 = this.C3;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                            this.C3 = null;
                        }
                    }
                } else if (this.x3) {
                    if (Z1(-1, motionEvent) > 0.0f) {
                        float f = pvb.f(this.z3, (float) (Math.log(r0 / this.y3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float Y1 = Y1(-1, motionEvent) + this.A3;
                        jr7 jr7Var = rr7Var.Y[i];
                        if (jr7Var != null && jr7Var.h && jr7Var.i != Y1) {
                            z = true;
                        }
                        if (z) {
                            jr7Var.i = Y1;
                        }
                        or7 or7Var = rr7Var.V;
                        if (or7Var.a != f) {
                            or7Var.c(f);
                            return true;
                        }
                        if (z) {
                            rr7Var.m0(i);
                            return true;
                        }
                    }
                }
                return true;
            }
        } else if (Z1(-1, motionEvent) >= ul.M(16.0f)) {
            this.v3 = true;
            G0();
            N0(true);
            getParent().requestDisallowInterceptTouchEvent(true);
            V1(motionEvent, -1, true);
            return true;
        }
        return false;
    }

    public final void U1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = fg6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.p3 = false;
            getWidth();
            boolean z = fg6.a0;
            motionEvent.getX();
            if (z) {
                getWidth();
            }
            F(motionEvent.getX(), motionEvent.getY());
            return;
        }
        if (actionMasked != 2) {
            if ((actionMasked == 1 || actionMasked == 3) && this.p3) {
                this.p3 = false;
                throw null;
            }
            return;
        }
        float x = (motionEvent.getX() - 0.0f) * f;
        motionEvent.getY();
        if (this.p3) {
            float M = ul.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = xg4.A(max, M, 0.3f, M);
            }
            boolean z2 = max >= M;
            if (z2 == this.q3) {
                throw null;
            }
            this.q3 = z2;
            if (!z2) {
                throw null;
            }
            this.F3.N0();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V1(MotionEvent motionEvent, int i, boolean z) {
        nr7[] nr7VarArr;
        jr7 jr7Var;
        VelocityTracker velocityTracker;
        float f;
        float Y1 = Y1(i, motionEvent);
        rr7 rr7Var = this.F3;
        or7 or7Var = rr7Var.V;
        jr7[] jr7VarArr = rr7Var.Y;
        int i2 = this.o3;
        if (z) {
            or7Var.c(or7Var.a);
            int i3 = 0;
            while (true) {
                nr7VarArr = rr7Var.b;
                if (i3 >= nr7VarArr.length) {
                    break;
                }
                if (i3 != i2) {
                    jr7VarArr[i3] = rr7Var.s0(i3);
                }
                i3++;
            }
            mr7 mr7Var = nr7VarArr[i2].g;
            if (mr7Var != null) {
                float f2 = Float.MAX_VALUE;
                View view = null;
                for (int i4 = 0; i4 < mr7Var.getChildCount(); i4++) {
                    View childAt = mr7Var.getChildAt(i4);
                    if (RecyclerView.S(childAt) != -1) {
                        float translationY = childAt.getTranslationY() + childAt.getTop();
                        float R0 = rr7.R0(childAt, -1.0f) + translationY;
                        float f3 = Y1 < translationY ? translationY - Y1 : Y1 > R0 ? Y1 - R0 : 0.0f;
                        if (f3 < f2) {
                            f2 = f3;
                            view = childAt;
                        }
                    }
                }
                if (view != null) {
                    float translationY2 = view.getTranslationY() + view.getTop();
                    float R02 = rr7.R0(view, -1.0f);
                    jr7Var = new jr7();
                    jr7Var.h = true;
                    jr7Var.e = RecyclerView.S(view);
                    jr7Var.i = Y1;
                    jr7Var.j = R02 > 0.0f ? gu2.h(Y1, translationY2, R02, 1.0f, 0.0f) : 0.0f;
                    jr7Var.k = or7Var.a;
                    jr7Var.l = translationY2;
                    jr7Var.m = translationY2 + R02;
                    nr7 nr7Var = nr7VarArr[i2];
                    int[] iArr = new int[2];
                    nr7Var.g.getLocationInWindow(iArr);
                    float f4 = iArr[1];
                    float J0 = rr7Var.J0();
                    View view2 = rr7Var.fragmentView;
                    if (view2 != null) {
                        view2.getLocationInWindow(iArr);
                        f = (iArr[1] - f4) + J0;
                    } else {
                        f = J0 - f4;
                    }
                    pr7 pr7Var = nr7Var.k;
                    LinearLayout linearLayout = nr7Var.l;
                    if (pr7Var != null && linearLayout != null && Boolean.TRUE.equals(nr7Var.o) && linearLayout.isAttachedToWindow()) {
                        pr7Var.getLocationInWindow(iArr);
                        f = Math.max(f, ((((((pr7Var.getScaleY() - 1.0f) * pr7Var.getHeight()) / 2.0f) + (iArr[1] - pr7Var.getTranslationY())) + linearLayout.getTop()) + linearLayout.getHeight()) - f4);
                    }
                    jr7Var.n = f + ul.M(6.0f);
                    jr7Var.o = mr7Var.getHeight() - mr7Var.getPaddingBottom();
                    if (jr7Var == null) {
                        jr7Var = rr7Var.s0(i2);
                    }
                    jr7VarArr[i2] = jr7Var;
                    this.A3 = 0.0f;
                    velocityTracker = this.C3;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.C3 = velocityTracker;
                    }
                    velocityTracker.clear();
                    this.C3.addMovement(motionEvent);
                    this.B3 = Z1(i, motionEvent);
                }
            }
            jr7Var = null;
            if (jr7Var == null) {
            }
            jr7VarArr[i2] = jr7Var;
            this.A3 = 0.0f;
            velocityTracker = this.C3;
            if (velocityTracker == null) {
            }
            velocityTracker.clear();
            this.C3.addMovement(motionEvent);
            this.B3 = Z1(i, motionEvent);
        } else {
            jr7 jr7Var2 = jr7VarArr[i2];
            this.A3 = (jr7Var2 == null || !jr7Var2.h) ? 0.0f : jr7Var2.i - Y1;
        }
        this.x3 = true;
        this.y3 = Math.max(ul.M(16.0f), Z1(i, motionEvent));
        this.z3 = or7Var.a;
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
    public final void W1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        boolean z2;
        rr7 rr7Var = this.F3;
        or7 or7Var = rr7Var.V;
        if (!this.x3) {
            return;
        }
        this.x3 = false;
        if (this.C3 != null && motionEvent.getPointerCount() >= 2) {
            this.C3.computeCurrentVelocity(1000);
            int pointerId = motionEvent.getPointerId(0);
            int pointerId2 = motionEvent.getPointerId(1);
            float x = motionEvent.getX(1) - motionEvent.getX(0);
            float y = motionEvent.getY(1) - motionEvent.getY(0);
            float hypot = (float) Math.hypot(x, y);
            if (hypot > 0.0f) {
                f = f10.z(this.C3.getYVelocity(pointerId2) - this.C3.getYVelocity(pointerId), y, (this.C3.getXVelocity(pointerId2) - this.C3.getXVelocity(pointerId)) * x, hypot);
                float max = Math.max(ul.M(16.0f), Z1(-1, motionEvent));
                float f3 = (float) ((f / max) / 0.7884573820386862d);
                float f4 = or7Var.b;
                float f5 = f4 <= 0.5f ? -1.0f : 1.0f;
                float f6 = (or7Var.a - f4) * f5;
                f2 = f * f5;
                float f7 = (max - this.B3) * f5;
                if (f2 >= ul.M(300.0f) ? f2 <= (-ul.M(300.0f)) || f6 < 0.35f : f7 < ul.M(12.0f) && f6 < 0.35f) {
                }
                z2 = z == rr7Var.U;
                float f8 = z ? 1.0f : 0.0f;
                if (!z2) {
                    f8 = or7Var.b;
                }
                if (or7Var.f) {
                    or7Var.a(f8);
                } else {
                    or7Var.f = false;
                    if (or7Var.a == f8) {
                        or7Var.b = f8;
                        or7Var.g.t1();
                    } else {
                        or7Var.a(f8);
                        jxa jxaVar = or7Var.c;
                        if (jxaVar.f) {
                            jxaVar.a = f3;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                rr7Var.G0();
                rr7Var.L1(z, true);
                return;
            }
        }
        f = 0.0f;
        float max2 = Math.max(ul.M(16.0f), Z1(-1, motionEvent));
        float f32 = (float) ((f / max2) / 0.7884573820386862d);
        float f42 = or7Var.b;
        if (f42 <= 0.5f) {
        }
        float f62 = (or7Var.a - f42) * f5;
        f2 = f * f5;
        float f72 = (max2 - this.B3) * f5;
        if (f2 >= ul.M(300.0f)) {
        }
        if (z == rr7Var.U) {
        }
        if (z) {
        }
        if (!z2) {
        }
        if (or7Var.f) {
        }
        if (z2) {
        }
    }

    public final boolean X1(k97 k97Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        rr7 rr7Var = this.F3;
        td4 td4Var = rr7Var.b0;
        boolean z = clickableSpan instanceof fgc;
        TLRPC.User X1 = z ? rr7Var.getMessagesController().X1(Utilities.A(((fgc) clickableSpan).getURL())) : null;
        if (z) {
            if (X1 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof rr4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = ste.b(url, url != null && q11.h(url));
        boolean z2 = b != null && td4Var.b != null && url.equals(rr7Var.c0) && SystemClock.uptimeMillis() - td4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            rr7Var.p0(rr7Var.D0(this.o3, k97Var, str, b), false, equals ? q11.C(Uri.parse(url)).toString() : null);
            rr7Var.c0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            rr7Var.getMessagesController().J3(X1, null, rr7Var, 0);
        }
        return true;
    }

    @Override // mhc, ce9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rr7 rr7Var;
        os1 os1Var;
        int i = this.o3;
        if (i != 2 && (os1Var = (rr7Var = this.F3).x) != null && i == os1Var.getCurrentPosition()) {
            float J1 = rr7Var.J1(i);
            if (J1 != this.r3) {
                this.r3 = J1;
                rr7Var.b2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.D3 = false;
        }
        if (!this.D3) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.E3) {
            this.E3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.D3 = false;
        return true;
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.t3;
        if (!z && (view instanceof mc4) && ((mc4) view).Q0) {
            return false;
        }
        if (!z && (view instanceof vb4) && ((vb4) view).P) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView
    public final void i0(View view) {
        super.i0(view);
        if (!(view instanceof mc4)) {
            if (view instanceof vb4) {
                ((vb4) view).p();
                return;
            }
            return;
        }
        mc4 mc4Var = (mc4) view;
        if (mc4Var.F0 != fma.R0) {
            k97 k97Var = mc4Var.Q;
            if (k97Var != null) {
                mc4Var.x(k97Var, mc4Var.R);
            } else {
                mc4Var.a();
            }
        }
        mc4Var.B();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void j0(View view) {
        if (this.u3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void m(Canvas canvas, View view, long j) {
        this.t3 = true;
        drawChild(canvas, view, j);
        this.t3 = false;
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (T1(motionEvent)) {
            return true;
        }
        U1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        S1();
        Rect rect = this.F1;
        if (rect.isEmpty() || (view = this.E1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
        kg0 kg0Var = this.C1;
        if (kg0Var != null) {
            kg0Var.setBounds(rect);
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!T1(motionEvent)) {
            if (this.p3) {
                U1(motionEvent);
                return true;
            }
            if (motionEvent.getActionMasked() != 0) {
                U1(motionEvent);
            }
            return super.onTouchEvent(motionEvent);
        }
        if (!this.w3) {
            this.w3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.onTouchEvent(obtain);
            obtain.recycle();
        }
        return true;
    }
}
