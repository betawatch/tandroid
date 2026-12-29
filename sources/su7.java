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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class su7 extends l8f implements ud4, fd4 {
    public static final /* synthetic */ int G3 = 0;
    public float A3;
    public float B3;
    public float C3;
    public float D3;
    public VelocityTracker E3;
    public final /* synthetic */ xu7 F3;
    public final int q3;
    public boolean r3;
    public boolean s3;
    public float t3;
    public final ov7 u3;
    public boolean v3;
    public boolean w3;
    public boolean x3;
    public boolean y3;
    public boolean z3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public su7(xu7 xu7Var, Context context, int i, e eVar, tg tgVar, oi oiVar) {
        super(context, r2, r3, false, eVar, tgVar, oiVar, r8);
        int i2;
        int i3;
        ule uleVar;
        ule uleVar2;
        this.F3 = xu7Var;
        i2 = ((e) xu7Var).currentAccount;
        i3 = ((e) xu7Var).classGuid;
        uleVar = ((e) xu7Var).resourceProvider;
        this.t3 = -1.0f;
        uleVar2 = ((e) xu7Var).resourceProvider;
        this.u3 = new ov7(xu7Var, uleVar2, new b96(this, (byte) 25));
        this.q3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        ru7 ru7Var = new ru7(this, i);
        this.i3 = ru7Var;
        setLayoutManager(ru7Var);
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

    @Override // ch9
    public final boolean O0(View view, float f, float f2) {
        if (!(view instanceof yd4)) {
            return true;
        }
        yd4 yd4Var = (yd4) view;
        pd4 pd4Var = yd4Var.O;
        return yd4Var.h0 <= 0.0f || pd4Var.getVisibility() != 0 || f2 < ((float) pd4Var.getTop()) || f2 > ((float) pd4Var.getBottom());
    }

    public final void U1() {
        int childCount;
        float top;
        xu7 xu7Var = this.F3;
        boolean c1 = xu7Var.c1();
        if ((c1 || this.w3) && (childCount = getChildCount()) != 0) {
            if (!c1) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.w3 = false;
                return;
            }
            pu7 pu7Var = xu7Var.b0[this.q3];
            View m = (pu7Var == null || !pu7Var.c) ? null : this.i3.m(pu7Var.e);
            if (m != null) {
                top = (pu7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += xu7.Z0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= xu7.Z0(childAt2, -1.0f);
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
        xu7 xu7Var = this.F3;
        if (actionMasked != 5 || this.x3 || motionEvent.getPointerCount() != 2 || this.r3 || xu7Var.b1(i)) {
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
                        float y = mob.y(this.B3, (float) (Math.log(r0 / this.A3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float a2 = a2(-1, motionEvent) + this.C3;
                        pu7 pu7Var = xu7Var.b0[i];
                        if (pu7Var != null && pu7Var.h && pu7Var.i != a2) {
                            z = true;
                        }
                        if (z) {
                            pu7Var.i = a2;
                        }
                        uu7 uu7Var = xu7Var.Y;
                        if (uu7Var.a != y) {
                            uu7Var.c(y);
                            return true;
                        }
                        if (z) {
                            xu7Var.u0(i);
                            return true;
                        }
                    }
                }
                return true;
            }
        } else if (b2(-1, motionEvent) >= nm.M(16.0f)) {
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
        float f = fj6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.r3 = false;
            getWidth();
            boolean z = fj6.a0;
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
            float M = nm.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = sh4.z(max, M, 0.3f, M);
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
        tu7[] tu7VarArr;
        pu7 pu7Var;
        VelocityTracker velocityTracker;
        float f;
        float a2 = a2(i, motionEvent);
        xu7 xu7Var = this.F3;
        uu7 uu7Var = xu7Var.Y;
        pu7[] pu7VarArr = xu7Var.b0;
        int i2 = this.q3;
        if (z) {
            uu7Var.c(uu7Var.a);
            int i3 = 0;
            while (true) {
                tu7VarArr = xu7Var.b;
                if (i3 >= tu7VarArr.length) {
                    break;
                }
                if (i3 != i2) {
                    pu7VarArr[i3] = xu7Var.A0(i3);
                }
                i3++;
            }
            su7 su7Var = tu7VarArr[i2].h;
            if (su7Var != null) {
                float f2 = Float.MAX_VALUE;
                View view = null;
                for (int i4 = 0; i4 < su7Var.getChildCount(); i4++) {
                    View childAt = su7Var.getChildAt(i4);
                    if (RecyclerView.U(childAt) != -1) {
                        float translationY = childAt.getTranslationY() + childAt.getTop();
                        float Z0 = xu7.Z0(childAt, -1.0f) + translationY;
                        float f3 = a2 < translationY ? translationY - a2 : a2 > Z0 ? a2 - Z0 : 0.0f;
                        if (f3 < f2) {
                            f2 = f3;
                            view = childAt;
                        }
                    }
                }
                if (view != null) {
                    float translationY2 = view.getTranslationY() + view.getTop();
                    float Z02 = xu7.Z0(view, -1.0f);
                    pu7Var = new pu7();
                    pu7Var.h = true;
                    pu7Var.e = RecyclerView.U(view);
                    pu7Var.i = a2;
                    pu7Var.j = Z02 > 0.0f ? eu2.j(a2, translationY2, Z02, 1.0f, 0.0f) : 0.0f;
                    pu7Var.k = uu7Var.a;
                    pu7Var.l = translationY2;
                    pu7Var.m = translationY2 + Z02;
                    tu7 tu7Var = tu7VarArr[i2];
                    int[] iArr = new int[2];
                    tu7Var.h.getLocationInWindow(iArr);
                    float f4 = iArr[1];
                    float R0 = xu7Var.R0();
                    View view2 = xu7Var.fragmentView;
                    if (view2 != null) {
                        view2.getLocationInWindow(iArr);
                        f = (iArr[1] - f4) + R0;
                    } else {
                        f = R0 - f4;
                    }
                    vu7 vu7Var = tu7Var.l;
                    LinearLayout linearLayout = tu7Var.m;
                    if (vu7Var != null && linearLayout != null && Boolean.TRUE.equals(tu7Var.p) && linearLayout.isAttachedToWindow()) {
                        vu7Var.getLocationInWindow(iArr);
                        f = Math.max(f, ((((((vu7Var.getScaleY() - 1.0f) * vu7Var.getHeight()) / 2.0f) + (iArr[1] - vu7Var.getTranslationY())) + linearLayout.getTop()) + linearLayout.getHeight()) - f4);
                    }
                    pu7Var.n = f + nm.M(6.0f);
                    pu7Var.o = su7Var.getHeight() - su7Var.getPaddingBottom();
                    if (pu7Var == null) {
                        pu7Var = xu7Var.A0(i2);
                    }
                    pu7VarArr[i2] = pu7Var;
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
            pu7Var = null;
            if (pu7Var == null) {
            }
            pu7VarArr[i2] = pu7Var;
            this.C3 = 0.0f;
            velocityTracker = this.E3;
            if (velocityTracker == null) {
            }
            velocityTracker.clear();
            this.E3.addMovement(motionEvent);
            this.D3 = b2(i, motionEvent);
        } else {
            pu7 pu7Var2 = pu7VarArr[i2];
            this.C3 = (pu7Var2 == null || !pu7Var2.h) ? 0.0f : pu7Var2.i - a2;
        }
        this.z3 = true;
        this.A3 = Math.max(nm.M(16.0f), b2(i, motionEvent));
        this.B3 = uu7Var.a;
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
        xu7 xu7Var = this.F3;
        uu7 uu7Var = xu7Var.Y;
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
                f = h50.A(this.E3.getYVelocity(pointerId2) - this.E3.getYVelocity(pointerId), y, (this.E3.getXVelocity(pointerId2) - this.E3.getXVelocity(pointerId)) * x, hypot);
                float max = Math.max(nm.M(16.0f), b2(-1, motionEvent));
                float f3 = (float) ((f / max) / 0.7884573820386862d);
                float f4 = uu7Var.b;
                float f5 = f4 <= 0.5f ? -1.0f : 1.0f;
                float f6 = (uu7Var.a - f4) * f5;
                f2 = f * f5;
                float f7 = (max - this.D3) * f5;
                if (f2 >= nm.M(300.0f) ? f2 <= (-nm.M(300.0f)) || f6 < 0.35f : f7 < nm.M(12.0f) && f6 < 0.35f) {
                }
                z2 = z == xu7Var.X;
                float f8 = z ? 1.0f : 0.0f;
                if (!z2) {
                    f8 = uu7Var.b;
                }
                if (uu7Var.f) {
                    uu7Var.a(f8);
                } else {
                    uu7Var.f = false;
                    if (uu7Var.a == f8) {
                        uu7Var.b = f8;
                        uu7Var.g.C1();
                    } else {
                        uu7Var.a(f8);
                        sza szaVar = uu7Var.c;
                        if (szaVar.f) {
                            szaVar.a = f3;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                xu7Var.O0();
                xu7Var.W1(z, true);
                return;
            }
        }
        f = 0.0f;
        float max2 = Math.max(nm.M(16.0f), b2(-1, motionEvent));
        float f32 = (float) ((f / max2) / 0.7884573820386862d);
        float f42 = uu7Var.b;
        if (f42 <= 0.5f) {
        }
        float f62 = (uu7Var.a - f42) * f5;
        f2 = f * f5;
        float f72 = (max2 - this.D3) * f5;
        if (f2 >= nm.M(300.0f)) {
        }
        if (z == xu7Var.X) {
        }
        if (z) {
        }
        if (!z2) {
        }
        if (uu7Var.f) {
        }
        if (z2) {
        }
    }

    public final boolean Z1(dc7 dc7Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        xu7 xu7Var = this.F3;
        ff4 ff4Var = xu7Var.e0;
        boolean z = clickableSpan instanceof c7f;
        k2d b2 = z ? xu7Var.getMessagesController().b2(Utilities.B(((c7f) clickableSpan).getURL())) : null;
        if (z) {
            if (b2 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof ht4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = koh.b(url, url != null && f21.h(url));
        boolean z2 = b != null && ff4Var.b != null && url.equals(xu7Var.f0) && SystemClock.uptimeMillis() - ff4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            xu7Var.x0(xu7Var.M0(this.q3, dc7Var, str, b), false, equals ? f21.C(Uri.parse(url)).toString() : null);
            xu7Var.f0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            xu7Var.getMessagesController().N3(b2, null, xu7Var, 0);
        }
        return true;
    }

    @Override // l8f, ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xu7 xu7Var;
        os1 os1Var;
        int i = this.q3;
        if (i != 2 && (os1Var = (xu7Var = this.F3).x) != null && i == os1Var.getCurrentPosition()) {
            float U1 = xu7Var.U1(i);
            if (U1 != this.t3) {
                this.t3 = U1;
                xu7Var.m2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.v3;
        if (!z && (view instanceof yd4) && ((yd4) view).U0) {
            return false;
        }
        if (!z && (view instanceof hd4) && ((hd4) view).S) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        if (!(view instanceof yd4)) {
            if (view instanceof hd4) {
                ((hd4) view).p();
                return;
            }
            return;
        }
        yd4 yd4Var = (yd4) view;
        if (yd4Var.J0 != apa.S0) {
            dc7 dc7Var = yd4Var.U;
            if (dc7Var != null) {
                yd4Var.x(dc7Var, yd4Var.V);
            } else {
                yd4Var.a();
            }
        }
        yd4Var.B();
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

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (V1(motionEvent)) {
            return true;
        }
        W1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        U1();
        Rect rect = this.I1;
        if (rect.isEmpty() || (view = this.H1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
        qw9 qw9Var = this.F1;
        if (qw9Var != null) {
            qw9Var.setBounds(rect);
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
