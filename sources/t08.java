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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t08 extends cee implements mh4, xg4 {
    public static final /* synthetic */ int G3 = 0;
    public float A3;
    public float B3;
    public float C3;
    public float D3;
    public VelocityTracker E3;
    public final /* synthetic */ y08 F3;
    public final int q3;
    public boolean r3;
    public boolean s3;
    public float t3;
    public final m18 u3;
    public boolean v3;
    public boolean w3;
    public boolean x3;
    public boolean y3;
    public boolean z3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t08(y08 y08Var, Context context, int i, e eVar, wg wgVar, qi qiVar) {
        super(context, r2, r3, false, eVar, wgVar, qiVar, r8);
        int i2;
        int i3;
        krd krdVar;
        krd krdVar2;
        this.F3 = y08Var;
        i2 = ((e) y08Var).currentAccount;
        i3 = ((e) y08Var).classGuid;
        krdVar = ((e) y08Var).resourceProvider;
        this.t3 = -1.0f;
        krdVar2 = ((e) y08Var).resourceProvider;
        this.u3 = new m18(y08Var, krdVar2, new cs6(this, (byte) 23));
        this.q3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        s08 s08Var = new s08(this, i);
        this.i3 = s08Var;
        setLayoutManager(s08Var);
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

    @Override // oo9
    public final boolean O0(View view, float f, float f2) {
        if (!(view instanceof qh4)) {
            return true;
        }
        qh4 qh4Var = (qh4) view;
        hh4 hh4Var = qh4Var.O;
        return qh4Var.h0 <= 0.0f || hh4Var.getVisibility() != 0 || f2 < ((float) hh4Var.getTop()) || f2 > ((float) hh4Var.getBottom());
    }

    public final void U1() {
        int childCount;
        float top;
        y08 y08Var = this.F3;
        boolean c1 = y08Var.c1();
        if ((c1 || this.w3) && (childCount = getChildCount()) != 0) {
            if (!c1) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.w3 = false;
                return;
            }
            q08 q08Var = y08Var.b0[this.q3];
            View m = (q08Var == null || !q08Var.c) ? null : this.i3.m(q08Var.e);
            if (m != null) {
                top = (q08Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += y08.Z0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= y08.Z0(childAt2, -1.0f);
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
        y08 y08Var = this.F3;
        if (actionMasked != 5 || this.x3 || motionEvent.getPointerCount() != 2 || this.r3 || y08Var.b1(i)) {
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
                        float y = ayb.y(this.B3, (float) (Math.log(r0 / this.A3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float a2 = a2(-1, motionEvent) + this.C3;
                        q08 q08Var = y08Var.b0[i];
                        if (q08Var != null && q08Var.h && q08Var.i != a2) {
                            z = true;
                        }
                        if (z) {
                            q08Var.i = a2;
                        }
                        v08 v08Var = y08Var.Y;
                        if (v08Var.a != y) {
                            v08Var.c(y);
                            return true;
                        }
                        if (z) {
                            y08Var.u0(i);
                            return true;
                        }
                    }
                }
                return true;
            }
        } else if (b2(-1, motionEvent) >= an.M(16.0f)) {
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
        float f = qo6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.r3 = false;
            getWidth();
            boolean z = qo6.a0;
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
            float M = an.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = kl4.z(max, M, 0.3f, M);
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
        u08[] u08VarArr;
        q08 q08Var;
        VelocityTracker velocityTracker;
        float f;
        float a2 = a2(i, motionEvent);
        y08 y08Var = this.F3;
        v08 v08Var = y08Var.Y;
        q08[] q08VarArr = y08Var.b0;
        int i2 = this.q3;
        if (z) {
            v08Var.c(v08Var.a);
            int i3 = 0;
            while (true) {
                u08VarArr = y08Var.b;
                if (i3 >= u08VarArr.length) {
                    break;
                }
                if (i3 != i2) {
                    q08VarArr[i3] = y08Var.A0(i3);
                }
                i3++;
            }
            t08 t08Var = u08VarArr[i2].h;
            if (t08Var != null) {
                float f2 = Float.MAX_VALUE;
                View view = null;
                for (int i4 = 0; i4 < t08Var.getChildCount(); i4++) {
                    View childAt = t08Var.getChildAt(i4);
                    if (RecyclerView.U(childAt) != -1) {
                        float translationY = childAt.getTranslationY() + childAt.getTop();
                        float Z0 = y08.Z0(childAt, -1.0f) + translationY;
                        float f3 = a2 < translationY ? translationY - a2 : a2 > Z0 ? a2 - Z0 : 0.0f;
                        if (f3 < f2) {
                            f2 = f3;
                            view = childAt;
                        }
                    }
                }
                if (view != null) {
                    float translationY2 = view.getTranslationY() + view.getTop();
                    float Z02 = y08.Z0(view, -1.0f);
                    q08Var = new q08();
                    q08Var.h = true;
                    q08Var.e = RecyclerView.U(view);
                    q08Var.i = a2;
                    q08Var.j = Z02 > 0.0f ? sw2.j(a2, translationY2, Z02, 1.0f, 0.0f) : 0.0f;
                    q08Var.k = v08Var.a;
                    q08Var.l = translationY2;
                    q08Var.m = translationY2 + Z02;
                    u08 u08Var = u08VarArr[i2];
                    int[] iArr = new int[2];
                    u08Var.h.getLocationInWindow(iArr);
                    float f4 = iArr[1];
                    float R0 = y08Var.R0();
                    View view2 = y08Var.fragmentView;
                    if (view2 != null) {
                        view2.getLocationInWindow(iArr);
                        f = (iArr[1] - f4) + R0;
                    } else {
                        f = R0 - f4;
                    }
                    w08 w08Var = u08Var.l;
                    LinearLayout linearLayout = u08Var.m;
                    if (w08Var != null && linearLayout != null && Boolean.TRUE.equals(u08Var.p) && linearLayout.isAttachedToWindow()) {
                        w08Var.getLocationInWindow(iArr);
                        f = Math.max(f, ((((((w08Var.getScaleY() - 1.0f) * w08Var.getHeight()) / 2.0f) + (iArr[1] - w08Var.getTranslationY())) + linearLayout.getTop()) + linearLayout.getHeight()) - f4);
                    }
                    q08Var.n = f + an.M(6.0f);
                    q08Var.o = t08Var.getHeight() - t08Var.getPaddingBottom();
                    if (q08Var == null) {
                        q08Var = y08Var.A0(i2);
                    }
                    q08VarArr[i2] = q08Var;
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
            q08Var = null;
            if (q08Var == null) {
            }
            q08VarArr[i2] = q08Var;
            this.C3 = 0.0f;
            velocityTracker = this.E3;
            if (velocityTracker == null) {
            }
            velocityTracker.clear();
            this.E3.addMovement(motionEvent);
            this.D3 = b2(i, motionEvent);
        } else {
            q08 q08Var2 = q08VarArr[i2];
            this.C3 = (q08Var2 == null || !q08Var2.h) ? 0.0f : q08Var2.i - a2;
        }
        this.z3 = true;
        this.A3 = Math.max(an.M(16.0f), b2(i, motionEvent));
        this.B3 = v08Var.a;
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
        y08 y08Var = this.F3;
        v08 v08Var = y08Var.Y;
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
                f = w50.A(this.E3.getYVelocity(pointerId2) - this.E3.getYVelocity(pointerId), y, (this.E3.getXVelocity(pointerId2) - this.E3.getXVelocity(pointerId)) * x, hypot);
                float max = Math.max(an.M(16.0f), b2(-1, motionEvent));
                float f3 = (float) ((f / max) / 0.7884573820386862d);
                float f4 = v08Var.b;
                float f5 = f4 <= 0.5f ? -1.0f : 1.0f;
                float f6 = (v08Var.a - f4) * f5;
                f2 = f * f5;
                float f7 = (max - this.D3) * f5;
                if (f2 >= an.M(300.0f) ? f2 <= (-an.M(300.0f)) || f6 < 0.35f : f7 < an.M(12.0f) && f6 < 0.35f) {
                }
                z2 = z == y08Var.X;
                float f8 = z ? 1.0f : 0.0f;
                if (!z2) {
                    f8 = v08Var.b;
                }
                if (v08Var.f) {
                    v08Var.a(f8);
                } else {
                    v08Var.f = false;
                    if (v08Var.a == f8) {
                        v08Var.b = f8;
                        v08Var.g.C1();
                    } else {
                        v08Var.a(f8);
                        z8b z8bVar = v08Var.c;
                        if (z8bVar.f) {
                            z8bVar.a = f3;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                y08Var.O0();
                y08Var.W1(z, true);
                return;
            }
        }
        f = 0.0f;
        float max2 = Math.max(an.M(16.0f), b2(-1, motionEvent));
        float f32 = (float) ((f / max2) / 0.7884573820386862d);
        float f42 = v08Var.b;
        if (f42 <= 0.5f) {
        }
        float f62 = (v08Var.a - f42) * f5;
        f2 = f * f5;
        float f72 = (max2 - this.D3) * f5;
        if (f2 >= an.M(300.0f)) {
        }
        if (z == y08Var.X) {
        }
        if (z) {
        }
        if (!z2) {
        }
        if (v08Var.f) {
        }
        if (z2) {
        }
    }

    public final boolean Z1(vh7 vh7Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        y08 y08Var = this.F3;
        xi4 xi4Var = y08Var.e0;
        boolean z = clickableSpan instanceof sce;
        TLRPC.User b2 = z ? y08Var.getMessagesController().b2(Utilities.A(((sce) clickableSpan).getURL())) : null;
        if (z) {
            if (b2 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof fx4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = wtg.b(url, url != null && g31.h(url));
        boolean z2 = b != null && xi4Var.b != null && url.equals(y08Var.f0) && SystemClock.uptimeMillis() - xi4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            y08Var.x0(y08Var.M0(this.q3, vh7Var, str, b), false, equals ? g31.C(Uri.parse(url)).toString() : null);
            y08Var.f0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            y08Var.getMessagesController().P3(b2, null, y08Var, 0);
        }
        return true;
    }

    @Override // cee, oo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        y08 y08Var;
        zt1 zt1Var;
        int i = this.q3;
        if (i != 2 && (zt1Var = (y08Var = this.F3).x) != null && i == zt1Var.getCurrentPosition()) {
            float U1 = y08Var.U1(i);
            if (U1 != this.t3) {
                this.t3 = U1;
                y08Var.m2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.v3;
        if (!z && (view instanceof qh4) && ((qh4) view).U0) {
            return false;
        }
        if (!z && (view instanceof zg4) && ((zg4) view).S) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        if (!(view instanceof qh4)) {
            if (view instanceof zg4) {
                ((zg4) view).p();
                return;
            }
            return;
        }
        qh4 qh4Var = (qh4) view;
        if (qh4Var.J0 != pxa.S0) {
            vh7 vh7Var = qh4Var.U;
            if (vh7Var != null) {
                qh4Var.x(vh7Var, qh4Var.V);
            } else {
                qh4Var.a();
            }
        }
        qh4Var.B();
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

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (V1(motionEvent)) {
            return true;
        }
        W1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        U1();
        Rect rect = this.I1;
        if (rect.isEmpty() || (view = this.H1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
        e4a e4aVar = this.F1;
        if (e4aVar != null) {
            e4aVar.setBounds(rect);
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
