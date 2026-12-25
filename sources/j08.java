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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j08 extends ptc implements rh4, ch4 {
    public static final /* synthetic */ int G3 = 0;
    public float A3;
    public float B3;
    public float C3;
    public float D3;
    public VelocityTracker E3;
    public final /* synthetic */ o08 F3;
    public final int q3;
    public boolean r3;
    public boolean s3;
    public float t3;
    public final d18 u3;
    public boolean v3;
    public boolean w3;
    public boolean x3;
    public boolean y3;
    public boolean z3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j08(o08 o08Var, Context context, int i, e eVar, xg xgVar, ri riVar) {
        super(context, r2, r3, false, eVar, xgVar, riVar, r8);
        int i2;
        int i3;
        z6c z6cVar;
        z6c z6cVar2;
        this.F3 = o08Var;
        i2 = ((e) o08Var).currentAccount;
        i3 = ((e) o08Var).classGuid;
        z6cVar = ((e) o08Var).resourceProvider;
        this.t3 = -1.0f;
        z6cVar2 = ((e) o08Var).resourceProvider;
        this.u3 = new d18(o08Var, z6cVar2, new gs6(this, (byte) 22));
        this.q3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        i08 i08Var = new i08(this, i);
        this.i3 = i08Var;
        setLayoutManager(i08Var);
    }

    public static float a2(int i, MotionEvent motionEvent) {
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

    public static float b2(int i, MotionEvent motionEvent) {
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

    @Override // un9
    public final boolean O0(View view, float f, float f2) {
        if (!(view instanceof vh4)) {
            return true;
        }
        vh4 vh4Var = (vh4) view;
        mh4 mh4Var = vh4Var.O;
        return vh4Var.h0 <= 0.0f || mh4Var.getVisibility() != 0 || f2 < ((float) mh4Var.getTop()) || f2 > ((float) mh4Var.getBottom());
    }

    public final void U1() {
        int childCount;
        float top;
        o08 o08Var = this.F3;
        boolean c1 = o08Var.c1();
        if ((c1 || this.w3) && (childCount = getChildCount()) != 0) {
            if (!c1) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.w3 = false;
                return;
            }
            g08 g08Var = o08Var.b0[this.q3];
            View m = (g08Var == null || !g08Var.c) ? null : this.i3.m(g08Var.e);
            if (m != null) {
                top = (g08Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += o08.Z0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= o08.Z0(childAt2, -1.0f);
                childAt2.setTranslationY(top - childAt2.getTop());
            }
            this.w3 = true;
        }
    }

    public final boolean V1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.z3 = false;
            this.y3 = false;
            this.x3 = false;
            return false;
        }
        int i = this.q3;
        o08 o08Var = this.F3;
        if (actionMasked != 5 || this.x3 || motionEvent.getPointerCount() != 2 || this.r3 || o08Var.b1(i)) {
            if (this.x3) {
                VelocityTracker velocityTracker = this.E3;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (actionMasked == 5) {
                    if (motionEvent.getPointerCount() == 2 && !this.z3) {
                        X1(motionEvent, -1, true);
                        return true;
                    }
                    if (this.z3) {
                        X1(motionEvent, -1, false);
                        return true;
                    }
                } else if (actionMasked != 2 || motionEvent.getPointerCount() < 2) {
                    if (actionMasked == 6) {
                        if (motionEvent.getPointerCount() == 2) {
                            Y1(motionEvent);
                            return true;
                        }
                        if (this.z3) {
                            X1(motionEvent, motionEvent.getActionIndex(), false);
                            return true;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        Y1(motionEvent);
                        this.x3 = false;
                        VelocityTracker velocityTracker2 = this.E3;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                            this.E3 = null;
                        }
                    }
                } else if (this.z3) {
                    if (b2(-1, motionEvent) > 0.0f) {
                        float y = bxb.y(this.B3, (float) (Math.log(r0 / this.A3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float a2 = a2(-1, motionEvent) + this.C3;
                        g08 g08Var = o08Var.b0[i];
                        if (g08Var != null && g08Var.h && g08Var.i != a2) {
                            z = true;
                        }
                        if (z) {
                            g08Var.i = a2;
                        }
                        l08 l08Var = o08Var.Y;
                        if (l08Var.a != y) {
                            l08Var.c(y);
                            return true;
                        }
                        if (z) {
                            o08Var.t0(i);
                            return true;
                        }
                    }
                }
                return true;
            }
        } else if (b2(-1, motionEvent) >= cn.M(16.0f)) {
            this.x3 = true;
            I0();
            P0(true);
            getParent().requestDisallowInterceptTouchEvent(true);
            X1(motionEvent, -1, true);
            return true;
        }
        return false;
    }

    public final void W1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = uo6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.r3 = false;
            getWidth();
            boolean z = uo6.a0;
            motionEvent.getX();
            if (z) {
                getWidth();
            }
            H(motionEvent.getX(), motionEvent.getY());
            return;
        }
        if (actionMasked != 2) {
            if ((actionMasked == 1 || actionMasked == 3) && this.r3) {
                this.r3 = false;
                throw null;
            }
            return;
        }
        float x = (motionEvent.getX() - 0.0f) * f;
        motionEvent.getY();
        if (this.r3) {
            float M = cn.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = pl4.z(max, M, 0.3f, M);
            }
            boolean z2 = max >= M;
            if (z2 == this.s3) {
                throw null;
            }
            this.s3 = z2;
            if (!z2) {
                throw null;
            }
            this.F3.V0();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X1(MotionEvent motionEvent, int i, boolean z) {
        k08[] k08VarArr;
        g08 g08Var;
        VelocityTracker velocityTracker;
        float f;
        float a2 = a2(i, motionEvent);
        o08 o08Var = this.F3;
        l08 l08Var = o08Var.Y;
        g08[] g08VarArr = o08Var.b0;
        int i2 = this.q3;
        if (z) {
            l08Var.c(l08Var.a);
            int i3 = 0;
            while (true) {
                k08VarArr = o08Var.b;
                if (i3 >= k08VarArr.length) {
                    break;
                }
                if (i3 != i2) {
                    g08VarArr[i3] = o08Var.A0(i3);
                }
                i3++;
            }
            j08 j08Var = k08VarArr[i2].h;
            if (j08Var != null) {
                float f2 = Float.MAX_VALUE;
                View view = null;
                for (int i4 = 0; i4 < j08Var.getChildCount(); i4++) {
                    View childAt = j08Var.getChildAt(i4);
                    if (RecyclerView.U(childAt) != -1) {
                        float translationY = childAt.getTranslationY() + childAt.getTop();
                        float Z0 = o08.Z0(childAt, -1.0f) + translationY;
                        float f3 = a2 < translationY ? translationY - a2 : a2 > Z0 ? a2 - Z0 : 0.0f;
                        if (f3 < f2) {
                            f2 = f3;
                            view = childAt;
                        }
                    }
                }
                if (view != null) {
                    float translationY2 = view.getTranslationY() + view.getTop();
                    float Z02 = o08.Z0(view, -1.0f);
                    g08Var = new g08();
                    g08Var.h = true;
                    g08Var.e = RecyclerView.U(view);
                    g08Var.i = a2;
                    g08Var.j = Z02 > 0.0f ? yw2.j(a2, translationY2, Z02, 1.0f, 0.0f) : 0.0f;
                    g08Var.k = l08Var.a;
                    g08Var.l = translationY2;
                    g08Var.m = translationY2 + Z02;
                    k08 k08Var = k08VarArr[i2];
                    int[] iArr = new int[2];
                    k08Var.h.getLocationInWindow(iArr);
                    float f4 = iArr[1];
                    float R0 = o08Var.R0();
                    View view2 = o08Var.fragmentView;
                    if (view2 != null) {
                        view2.getLocationInWindow(iArr);
                        f = (iArr[1] - f4) + R0;
                    } else {
                        f = R0 - f4;
                    }
                    m08 m08Var = k08Var.l;
                    LinearLayout linearLayout = k08Var.m;
                    if (m08Var != null && linearLayout != null && Boolean.TRUE.equals(k08Var.p) && linearLayout.isAttachedToWindow()) {
                        m08Var.getLocationInWindow(iArr);
                        f = Math.max(f, ((((((m08Var.getScaleY() - 1.0f) * m08Var.getHeight()) / 2.0f) + (iArr[1] - m08Var.getTranslationY())) + linearLayout.getTop()) + linearLayout.getHeight()) - f4);
                    }
                    g08Var.n = f + cn.M(6.0f);
                    g08Var.o = j08Var.getHeight() - j08Var.getPaddingBottom();
                    if (g08Var == null) {
                        g08Var = o08Var.A0(i2);
                    }
                    g08VarArr[i2] = g08Var;
                    this.C3 = 0.0f;
                    velocityTracker = this.E3;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.E3 = velocityTracker;
                    }
                    velocityTracker.clear();
                    this.E3.addMovement(motionEvent);
                    this.D3 = b2(i, motionEvent);
                }
            }
            g08Var = null;
            if (g08Var == null) {
            }
            g08VarArr[i2] = g08Var;
            this.C3 = 0.0f;
            velocityTracker = this.E3;
            if (velocityTracker == null) {
            }
            velocityTracker.clear();
            this.E3.addMovement(motionEvent);
            this.D3 = b2(i, motionEvent);
        } else {
            g08 g08Var2 = g08VarArr[i2];
            this.C3 = (g08Var2 == null || !g08Var2.h) ? 0.0f : g08Var2.i - a2;
        }
        this.z3 = true;
        this.A3 = Math.max(cn.M(16.0f), b2(i, motionEvent));
        this.B3 = l08Var.a;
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
    public final void Y1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        boolean z2;
        o08 o08Var = this.F3;
        l08 l08Var = o08Var.Y;
        if (!this.z3) {
            return;
        }
        this.z3 = false;
        if (this.E3 != null && motionEvent.getPointerCount() >= 2) {
            this.E3.computeCurrentVelocity(1000);
            int pointerId = motionEvent.getPointerId(0);
            int pointerId2 = motionEvent.getPointerId(1);
            float x = motionEvent.getX(1) - motionEvent.getX(0);
            float y = motionEvent.getY(1) - motionEvent.getY(0);
            float hypot = (float) Math.hypot(x, y);
            if (hypot > 0.0f) {
                f = y50.A(this.E3.getYVelocity(pointerId2) - this.E3.getYVelocity(pointerId), y, (this.E3.getXVelocity(pointerId2) - this.E3.getXVelocity(pointerId)) * x, hypot);
                float max = Math.max(cn.M(16.0f), b2(-1, motionEvent));
                float f3 = (float) ((f / max) / 0.7884573820386862d);
                float f4 = l08Var.b;
                float f5 = f4 <= 0.5f ? -1.0f : 1.0f;
                float f6 = (l08Var.a - f4) * f5;
                f2 = f * f5;
                float f7 = (max - this.D3) * f5;
                if (f2 >= cn.M(300.0f) ? f2 <= (-cn.M(300.0f)) || f6 < 0.35f : f7 < cn.M(12.0f) && f6 < 0.35f) {
                }
                z2 = z == o08Var.X;
                float f8 = z ? 1.0f : 0.0f;
                if (!z2) {
                    f8 = l08Var.b;
                }
                if (l08Var.f) {
                    l08Var.a(f8);
                } else {
                    l08Var.f = false;
                    if (l08Var.a == f8) {
                        l08Var.b = f8;
                        l08Var.g.C1();
                    } else {
                        l08Var.a(f8);
                        h8b h8bVar = l08Var.c;
                        if (h8bVar.f) {
                            h8bVar.a = f3;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                o08Var.O0();
                o08Var.W1(z, true);
                return;
            }
        }
        f = 0.0f;
        float max2 = Math.max(cn.M(16.0f), b2(-1, motionEvent));
        float f32 = (float) ((f / max2) / 0.7884573820386862d);
        float f42 = l08Var.b;
        if (f42 <= 0.5f) {
        }
        float f62 = (l08Var.a - f42) * f5;
        f2 = f * f5;
        float f72 = (max2 - this.D3) * f5;
        if (f2 >= cn.M(300.0f)) {
        }
        if (z == o08Var.X) {
        }
        if (z) {
        }
        if (!z2) {
        }
        if (l08Var.f) {
        }
        if (z2) {
        }
    }

    public final boolean Z1(qh7 qh7Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        o08 o08Var = this.F3;
        cj4 cj4Var = o08Var.e0;
        boolean z = clickableSpan instanceof fsc;
        TLRPC.User b2 = z ? o08Var.getMessagesController().b2(Utilities.A(((fsc) clickableSpan).getURL())) : null;
        if (z) {
            if (b2 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof jx4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = h9f.b(url, url != null && k31.h(url));
        boolean z2 = b != null && cj4Var.b != null && url.equals(o08Var.f0) && SystemClock.uptimeMillis() - cj4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            o08Var.x0(o08Var.M0(this.q3, qh7Var, str, b), false, equals ? k31.C(Uri.parse(url)).toString() : null);
            o08Var.f0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            o08Var.getMessagesController().O3(b2, null, o08Var, 0);
        }
        return true;
    }

    @Override // ptc, un9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        o08 o08Var;
        eu1 eu1Var;
        int i = this.q3;
        if (i != 2 && (eu1Var = (o08Var = this.F3).x) != null && i == eu1Var.getCurrentPosition()) {
            float U1 = o08Var.U1(i);
            if (U1 != this.t3) {
                this.t3 = U1;
                o08Var.m2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.v3;
        if (!z && (view instanceof vh4) && ((vh4) view).U0) {
            return false;
        }
        if (!z && (view instanceof eh4) && ((eh4) view).S) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        if (!(view instanceof vh4)) {
            if (view instanceof eh4) {
                ((eh4) view).p();
                return;
            }
            return;
        }
        vh4 vh4Var = (vh4) view;
        if (vh4Var.J0 != xwa.S0) {
            qh7 qh7Var = vh4Var.U;
            if (qh7Var != null) {
                vh4Var.x(qh7Var, vh4Var.V);
            } else {
                vh4Var.a();
            }
        }
        vh4Var.B();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void l0(View view) {
        if (this.w3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o(Canvas canvas, View view, long j) {
        this.v3 = true;
        drawChild(canvas, view, j);
        this.v3 = false;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (V1(motionEvent)) {
            return true;
        }
        W1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        U1();
        Rect rect = this.I1;
        if (rect.isEmpty() || (view = this.H1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
        k3a k3aVar = this.F1;
        if (k3aVar != null) {
            k3aVar.setBounds(rect);
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!V1(motionEvent)) {
            if (this.r3) {
                W1(motionEvent);
                return true;
            }
            if (motionEvent.getActionMasked() != 0) {
                W1(motionEvent);
            }
            return super.onTouchEvent(motionEvent);
        }
        if (!this.y3) {
            this.y3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.onTouchEvent(obtain);
            obtain.recycle();
        }
        return true;
    }
}
