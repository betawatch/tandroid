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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class us7 extends gic implements mc4, xb4 {
    public static final /* synthetic */ int G3 = 0;
    public float A3;
    public float B3;
    public VelocityTracker C3;
    public boolean D3;
    public boolean E3;
    public final /* synthetic */ zs7 F3;
    public final int o3;
    public boolean p3;
    public boolean q3;
    public float r3;
    public final nt7 s3;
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
    public us7(zs7 zs7Var, Context context, int i, f fVar, wf wfVar, qh qhVar) {
        super(context, r2, r3, false, fVar, wfVar, qhVar, r8);
        int i2;
        int i3;
        iwb iwbVar;
        iwb iwbVar2;
        this.F3 = zs7Var;
        i2 = ((e) zs7Var).currentAccount;
        i3 = ((e) zs7Var).classGuid;
        iwbVar = ((e) zs7Var).resourceProvider;
        this.r3 = -1.0f;
        iwbVar2 = ((e) zs7Var).resourceProvider;
        this.s3 = new nt7(zs7Var, iwbVar2, new dp6(this, (byte) 19));
        this.o3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        ts7 ts7Var = new ts7(this, i);
        this.g3 = ts7Var;
        setLayoutManager(ts7Var);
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

    @Override // hf9
    public final boolean M0(View view, float f, float f2) {
        if (!(view instanceof qc4)) {
            return true;
        }
        qc4 qc4Var = (qc4) view;
        hc4 hc4Var = qc4Var.K;
        return qc4Var.d0 <= 0.0f || hc4Var.getVisibility() != 0 || f2 < ((float) hc4Var.getTop()) || f2 > ((float) hc4Var.getBottom());
    }

    public final void S1() {
        int childCount;
        float top;
        zs7 zs7Var = this.F3;
        boolean X0 = zs7Var.X0();
        if ((X0 || this.u3) && (childCount = getChildCount()) != 0) {
            if (!X0) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.u3 = false;
                return;
            }
            rs7 rs7Var = zs7Var.Y[this.o3];
            View m = (rs7Var == null || !rs7Var.c) ? null : this.g3.m(rs7Var.e);
            if (m != null) {
                top = (rs7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += zs7.U0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= zs7.U0(childAt2, -1.0f);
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
        zs7 zs7Var = this.F3;
        if (actionMasked != 5 || this.v3 || motionEvent.getPointerCount() != 2 || this.p3 || zs7Var.W0(i)) {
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
                        float f = kwb.f(this.z3, (float) (Math.log(r0 / this.y3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float Y1 = Y1(-1, motionEvent) + this.A3;
                        rs7 rs7Var = zs7Var.Y[i];
                        if (rs7Var != null && rs7Var.h && rs7Var.i != Y1) {
                            z = true;
                        }
                        if (z) {
                            rs7Var.i = Y1;
                        }
                        ws7 ws7Var = zs7Var.V;
                        if (ws7Var.a != f) {
                            ws7Var.c(f);
                            return true;
                        }
                        if (z) {
                            zs7Var.n0(i);
                            return true;
                        }
                    }
                }
                return true;
            }
        } else if (Z1(-1, motionEvent) >= bm.M(16.0f)) {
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
        float f = kh6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.p3 = false;
            getWidth();
            boolean z = kh6.a0;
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
            float M = bm.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = bh4.A(max, M, 0.3f, M);
            }
            boolean z2 = max >= M;
            if (z2 == this.q3) {
                throw null;
            }
            this.q3 = z2;
            if (!z2) {
                throw null;
            }
            this.F3.Q0();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V1(MotionEvent motionEvent, int i, boolean z) {
        vs7[] vs7VarArr;
        rs7 rs7Var;
        VelocityTracker velocityTracker;
        float f;
        float Y1 = Y1(i, motionEvent);
        zs7 zs7Var = this.F3;
        ws7 ws7Var = zs7Var.V;
        rs7[] rs7VarArr = zs7Var.Y;
        int i2 = this.o3;
        if (z) {
            ws7Var.c(ws7Var.a);
            int i3 = 0;
            while (true) {
                vs7VarArr = zs7Var.b;
                if (i3 >= vs7VarArr.length) {
                    break;
                }
                if (i3 != i2) {
                    rs7VarArr[i3] = zs7Var.u0(i3);
                }
                i3++;
            }
            us7 us7Var = vs7VarArr[i2].g;
            if (us7Var != null) {
                float f2 = Float.MAX_VALUE;
                View view = null;
                for (int i4 = 0; i4 < us7Var.getChildCount(); i4++) {
                    View childAt = us7Var.getChildAt(i4);
                    if (RecyclerView.S(childAt) != -1) {
                        float translationY = childAt.getTranslationY() + childAt.getTop();
                        float U0 = zs7.U0(childAt, -1.0f) + translationY;
                        float f3 = Y1 < translationY ? translationY - Y1 : Y1 > U0 ? Y1 - U0 : 0.0f;
                        if (f3 < f2) {
                            f2 = f3;
                            view = childAt;
                        }
                    }
                }
                if (view != null) {
                    float translationY2 = view.getTranslationY() + view.getTop();
                    float U02 = zs7.U0(view, -1.0f);
                    rs7Var = new rs7();
                    rs7Var.h = true;
                    rs7Var.e = RecyclerView.S(view);
                    rs7Var.i = Y1;
                    rs7Var.j = U02 > 0.0f ? lu2.h(Y1, translationY2, U02, 1.0f, 0.0f) : 0.0f;
                    rs7Var.k = ws7Var.a;
                    rs7Var.l = translationY2;
                    rs7Var.m = translationY2 + U02;
                    vs7 vs7Var = vs7VarArr[i2];
                    int[] iArr = new int[2];
                    vs7Var.g.getLocationInWindow(iArr);
                    float f4 = iArr[1];
                    float M0 = zs7Var.M0();
                    View view2 = zs7Var.fragmentView;
                    if (view2 != null) {
                        view2.getLocationInWindow(iArr);
                        f = (iArr[1] - f4) + M0;
                    } else {
                        f = M0 - f4;
                    }
                    xs7 xs7Var = vs7Var.k;
                    LinearLayout linearLayout = vs7Var.l;
                    if (xs7Var != null && linearLayout != null && Boolean.TRUE.equals(vs7Var.o) && linearLayout.isAttachedToWindow()) {
                        xs7Var.getLocationInWindow(iArr);
                        f = Math.max(f, ((((((xs7Var.getScaleY() - 1.0f) * xs7Var.getHeight()) / 2.0f) + (iArr[1] - xs7Var.getTranslationY())) + linearLayout.getTop()) + linearLayout.getHeight()) - f4);
                    }
                    rs7Var.n = f + bm.M(6.0f);
                    rs7Var.o = us7Var.getHeight() - us7Var.getPaddingBottom();
                    if (rs7Var == null) {
                        rs7Var = zs7Var.u0(i2);
                    }
                    rs7VarArr[i2] = rs7Var;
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
            rs7Var = null;
            if (rs7Var == null) {
            }
            rs7VarArr[i2] = rs7Var;
            this.A3 = 0.0f;
            velocityTracker = this.C3;
            if (velocityTracker == null) {
            }
            velocityTracker.clear();
            this.C3.addMovement(motionEvent);
            this.B3 = Z1(i, motionEvent);
        } else {
            rs7 rs7Var2 = rs7VarArr[i2];
            this.A3 = (rs7Var2 == null || !rs7Var2.h) ? 0.0f : rs7Var2.i - Y1;
        }
        this.x3 = true;
        this.y3 = Math.max(bm.M(16.0f), Z1(i, motionEvent));
        this.z3 = ws7Var.a;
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
        zs7 zs7Var = this.F3;
        ws7 ws7Var = zs7Var.V;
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
                f = k10.z(this.C3.getYVelocity(pointerId2) - this.C3.getYVelocity(pointerId), y, (this.C3.getXVelocity(pointerId2) - this.C3.getXVelocity(pointerId)) * x, hypot);
                float max = Math.max(bm.M(16.0f), Z1(-1, motionEvent));
                float f3 = (float) ((f / max) / 0.7884573820386862d);
                float f4 = ws7Var.b;
                float f5 = f4 <= 0.5f ? -1.0f : 1.0f;
                float f6 = (ws7Var.a - f4) * f5;
                f2 = f * f5;
                float f7 = (max - this.B3) * f5;
                if (f2 >= bm.M(300.0f) ? f2 <= (-bm.M(300.0f)) || f6 < 0.35f : f7 < bm.M(12.0f) && f6 < 0.35f) {
                }
                z2 = z == zs7Var.U;
                float f8 = z ? 1.0f : 0.0f;
                if (!z2) {
                    f8 = ws7Var.b;
                }
                if (ws7Var.f) {
                    ws7Var.a(f8);
                } else {
                    ws7Var.f = false;
                    if (ws7Var.a == f8) {
                        ws7Var.b = f8;
                        ws7Var.g.w1();
                    } else {
                        ws7Var.a(f8);
                        fya fyaVar = ws7Var.c;
                        if (fyaVar.f) {
                            fyaVar.a = f3;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                zs7Var.J0();
                zs7Var.O1(z, true);
                return;
            }
        }
        f = 0.0f;
        float max2 = Math.max(bm.M(16.0f), Z1(-1, motionEvent));
        float f32 = (float) ((f / max2) / 0.7884573820386862d);
        float f42 = ws7Var.b;
        if (f42 <= 0.5f) {
        }
        float f62 = (ws7Var.a - f42) * f5;
        f2 = f * f5;
        float f72 = (max2 - this.B3) * f5;
        if (f2 >= bm.M(300.0f)) {
        }
        if (z == zs7Var.U) {
        }
        if (z) {
        }
        if (!z2) {
        }
        if (ws7Var.f) {
        }
        if (z2) {
        }
    }

    public final boolean X1(pa7 pa7Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        zs7 zs7Var = this.F3;
        xd4 xd4Var = zs7Var.b0;
        boolean z = clickableSpan instanceof zgc;
        TLRPC.User X1 = z ? zs7Var.getMessagesController().X1(Utilities.A(((zgc) clickableSpan).getURL())) : null;
        if (z) {
            if (X1 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof xr4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = lue.b(url, url != null && v11.h(url));
        boolean z2 = b != null && xd4Var.b != null && url.equals(zs7Var.c0) && SystemClock.uptimeMillis() - xd4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            zs7Var.r0(zs7Var.F0(this.o3, pa7Var, str, b), false, equals ? v11.C(Uri.parse(url)).toString() : null);
            zs7Var.c0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            zs7Var.getMessagesController().J3(X1, null, zs7Var, 0);
        }
        return true;
    }

    @Override // gic, hf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zs7 zs7Var;
        ts1 ts1Var;
        int i = this.o3;
        if (i != 2 && (ts1Var = (zs7Var = this.F3).x) != null && i == ts1Var.getCurrentPosition()) {
            float M1 = zs7Var.M1(i);
            if (M1 != this.r3) {
                this.r3 = M1;
                zs7Var.e2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // hf9, android.view.ViewGroup, android.view.View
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

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.t3;
        if (!z && (view instanceof qc4) && ((qc4) view).Q0) {
            return false;
        }
        if (!z && (view instanceof zb4) && ((zb4) view).P) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView
    public final void i0(View view) {
        super.i0(view);
        if (!(view instanceof qc4)) {
            if (view instanceof zb4) {
                ((zb4) view).p();
                return;
            }
            return;
        }
        qc4 qc4Var = (qc4) view;
        if (qc4Var.F0 != bna.R0) {
            pa7 pa7Var = qc4Var.Q;
            if (pa7Var != null) {
                qc4Var.x(pa7Var, qc4Var.R);
            } else {
                qc4Var.a();
            }
        }
        qc4Var.B();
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

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (T1(motionEvent)) {
            return true;
        }
        U1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        S1();
        Rect rect = this.F1;
        if (rect.isEmpty() || (view = this.E1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
        pg0 pg0Var = this.C1;
        if (pg0Var != null) {
            pg0Var.setBounds(rect);
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
