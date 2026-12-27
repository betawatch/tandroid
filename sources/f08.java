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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f08 extends qce implements lh4, wg4 {
    public static final /* synthetic */ int G3 = 0;
    public float A3;
    public float B3;
    public float C3;
    public float D3;
    public VelocityTracker E3;
    public final /* synthetic */ k08 F3;
    public final int q3;
    public boolean r3;
    public boolean s3;
    public float t3;
    public final y08 u3;
    public boolean v3;
    public boolean w3;
    public boolean x3;
    public boolean y3;
    public boolean z3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f08(k08 k08Var, Context context, int i, e eVar, wg wgVar, qi qiVar) {
        super(context, r2, r3, false, eVar, wgVar, qiVar, r8);
        int i2;
        int i3;
        bqd bqdVar;
        bqd bqdVar2;
        this.F3 = k08Var;
        i2 = ((e) k08Var).currentAccount;
        i3 = ((e) k08Var).classGuid;
        bqdVar = ((e) k08Var).resourceProvider;
        this.t3 = -1.0f;
        bqdVar2 = ((e) k08Var).resourceProvider;
        this.u3 = new y08(k08Var, bqdVar2, new as6(this, (byte) 22));
        this.q3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        e08 e08Var = new e08(this, i);
        this.i3 = e08Var;
        setLayoutManager(e08Var);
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

    @Override // pn9
    public final boolean O0(View view, float f, float f2) {
        if (!(view instanceof ph4)) {
            return true;
        }
        ph4 ph4Var = (ph4) view;
        gh4 gh4Var = ph4Var.O;
        return ph4Var.h0 <= 0.0f || gh4Var.getVisibility() != 0 || f2 < ((float) gh4Var.getTop()) || f2 > ((float) gh4Var.getBottom());
    }

    public final void U1() {
        int childCount;
        float top;
        k08 k08Var = this.F3;
        boolean c1 = k08Var.c1();
        if ((c1 || this.w3) && (childCount = getChildCount()) != 0) {
            if (!c1) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.w3 = false;
                return;
            }
            c08 c08Var = k08Var.b0[this.q3];
            View m = (c08Var == null || !c08Var.c) ? null : this.i3.m(c08Var.e);
            if (m != null) {
                top = (c08Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += k08.Z0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= k08.Z0(childAt2, -1.0f);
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
        k08 k08Var = this.F3;
        if (actionMasked != 5 || this.x3 || motionEvent.getPointerCount() != 2 || this.r3 || k08Var.b1(i)) {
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
                        float y = uwb.y(this.B3, (float) (Math.log(r0 / this.A3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float a2 = a2(-1, motionEvent) + this.C3;
                        c08 c08Var = k08Var.b0[i];
                        if (c08Var != null && c08Var.h && c08Var.i != a2) {
                            z = true;
                        }
                        if (z) {
                            c08Var.i = a2;
                        }
                        h08 h08Var = k08Var.Y;
                        if (h08Var.a != y) {
                            h08Var.c(y);
                            return true;
                        }
                        if (z) {
                            k08Var.u0(i);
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
        float f = oo6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.r3 = false;
            getWidth();
            boolean z = oo6.a0;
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
                max = jl4.z(max, M, 0.3f, M);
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
        g08[] g08VarArr;
        c08 c08Var;
        VelocityTracker velocityTracker;
        float f;
        float a2 = a2(i, motionEvent);
        k08 k08Var = this.F3;
        h08 h08Var = k08Var.Y;
        c08[] c08VarArr = k08Var.b0;
        int i2 = this.q3;
        if (z) {
            h08Var.c(h08Var.a);
            int i3 = 0;
            while (true) {
                g08VarArr = k08Var.b;
                if (i3 >= g08VarArr.length) {
                    break;
                }
                if (i3 != i2) {
                    c08VarArr[i3] = k08Var.A0(i3);
                }
                i3++;
            }
            f08 f08Var = g08VarArr[i2].h;
            if (f08Var != null) {
                float f2 = Float.MAX_VALUE;
                View view = null;
                for (int i4 = 0; i4 < f08Var.getChildCount(); i4++) {
                    View childAt = f08Var.getChildAt(i4);
                    if (RecyclerView.U(childAt) != -1) {
                        float translationY = childAt.getTranslationY() + childAt.getTop();
                        float Z0 = k08.Z0(childAt, -1.0f) + translationY;
                        float f3 = a2 < translationY ? translationY - a2 : a2 > Z0 ? a2 - Z0 : 0.0f;
                        if (f3 < f2) {
                            f2 = f3;
                            view = childAt;
                        }
                    }
                }
                if (view != null) {
                    float translationY2 = view.getTranslationY() + view.getTop();
                    float Z02 = k08.Z0(view, -1.0f);
                    c08Var = new c08();
                    c08Var.h = true;
                    c08Var.e = RecyclerView.U(view);
                    c08Var.i = a2;
                    c08Var.j = Z02 > 0.0f ? rw2.j(a2, translationY2, Z02, 1.0f, 0.0f) : 0.0f;
                    c08Var.k = h08Var.a;
                    c08Var.l = translationY2;
                    c08Var.m = translationY2 + Z02;
                    g08 g08Var = g08VarArr[i2];
                    int[] iArr = new int[2];
                    g08Var.h.getLocationInWindow(iArr);
                    float f4 = iArr[1];
                    float R0 = k08Var.R0();
                    View view2 = k08Var.fragmentView;
                    if (view2 != null) {
                        view2.getLocationInWindow(iArr);
                        f = (iArr[1] - f4) + R0;
                    } else {
                        f = R0 - f4;
                    }
                    i08 i08Var = g08Var.l;
                    LinearLayout linearLayout = g08Var.m;
                    if (i08Var != null && linearLayout != null && Boolean.TRUE.equals(g08Var.p) && linearLayout.isAttachedToWindow()) {
                        i08Var.getLocationInWindow(iArr);
                        f = Math.max(f, ((((((i08Var.getScaleY() - 1.0f) * i08Var.getHeight()) / 2.0f) + (iArr[1] - i08Var.getTranslationY())) + linearLayout.getTop()) + linearLayout.getHeight()) - f4);
                    }
                    c08Var.n = f + an.M(6.0f);
                    c08Var.o = f08Var.getHeight() - f08Var.getPaddingBottom();
                    if (c08Var == null) {
                        c08Var = k08Var.A0(i2);
                    }
                    c08VarArr[i2] = c08Var;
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
            c08Var = null;
            if (c08Var == null) {
            }
            c08VarArr[i2] = c08Var;
            this.C3 = 0.0f;
            velocityTracker = this.E3;
            if (velocityTracker == null) {
            }
            velocityTracker.clear();
            this.E3.addMovement(motionEvent);
            this.D3 = b2(i, motionEvent);
        } else {
            c08 c08Var2 = c08VarArr[i2];
            this.C3 = (c08Var2 == null || !c08Var2.h) ? 0.0f : c08Var2.i - a2;
        }
        this.z3 = true;
        this.A3 = Math.max(an.M(16.0f), b2(i, motionEvent));
        this.B3 = h08Var.a;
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
        k08 k08Var = this.F3;
        h08 h08Var = k08Var.Y;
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
                float f4 = h08Var.b;
                float f5 = f4 <= 0.5f ? -1.0f : 1.0f;
                float f6 = (h08Var.a - f4) * f5;
                f2 = f * f5;
                float f7 = (max - this.D3) * f5;
                if (f2 >= an.M(300.0f) ? f2 <= (-an.M(300.0f)) || f6 < 0.35f : f7 < an.M(12.0f) && f6 < 0.35f) {
                }
                z2 = z == k08Var.X;
                float f8 = z ? 1.0f : 0.0f;
                if (!z2) {
                    f8 = h08Var.b;
                }
                if (h08Var.f) {
                    h08Var.a(f8);
                } else {
                    h08Var.f = false;
                    if (h08Var.a == f8) {
                        h08Var.b = f8;
                        h08Var.g.C1();
                    } else {
                        h08Var.a(f8);
                        a8b a8bVar = h08Var.c;
                        if (a8bVar.f) {
                            a8bVar.a = f3;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                k08Var.O0();
                k08Var.W1(z, true);
                return;
            }
        }
        f = 0.0f;
        float max2 = Math.max(an.M(16.0f), b2(-1, motionEvent));
        float f32 = (float) ((f / max2) / 0.7884573820386862d);
        float f42 = h08Var.b;
        if (f42 <= 0.5f) {
        }
        float f62 = (h08Var.a - f42) * f5;
        f2 = f * f5;
        float f72 = (max2 - this.D3) * f5;
        if (f2 >= an.M(300.0f)) {
        }
        if (z == k08Var.X) {
        }
        if (z) {
        }
        if (!z2) {
        }
        if (h08Var.f) {
        }
        if (z2) {
        }
    }

    public final boolean Z1(hh7 hh7Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        k08 k08Var = this.F3;
        wi4 wi4Var = k08Var.e0;
        boolean z = clickableSpan instanceof gbe;
        TLRPC.User b2 = z ? k08Var.getMessagesController().b2(Utilities.A(((gbe) clickableSpan).getURL())) : null;
        if (z) {
            if (b2 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof ex4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = nsg.b(url, url != null && f31.h(url));
        boolean z2 = b != null && wi4Var.b != null && url.equals(k08Var.f0) && SystemClock.uptimeMillis() - wi4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            k08Var.x0(k08Var.M0(this.q3, hh7Var, str, b), false, equals ? f31.C(Uri.parse(url)).toString() : null);
            k08Var.f0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            k08Var.getMessagesController().P3(b2, null, k08Var, 0);
        }
        return true;
    }

    @Override // qce, pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        k08 k08Var;
        yt1 yt1Var;
        int i = this.q3;
        if (i != 2 && (yt1Var = (k08Var = this.F3).x) != null && i == yt1Var.getCurrentPosition()) {
            float U1 = k08Var.U1(i);
            if (U1 != this.t3) {
                this.t3 = U1;
                k08Var.m2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.v3;
        if (!z && (view instanceof ph4) && ((ph4) view).U0) {
            return false;
        }
        if (!z && (view instanceof yg4) && ((yg4) view).S) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        if (!(view instanceof ph4)) {
            if (view instanceof yg4) {
                ((yg4) view).p();
                return;
            }
            return;
        }
        ph4 ph4Var = (ph4) view;
        if (ph4Var.J0 != pwa.S0) {
            hh7 hh7Var = ph4Var.U;
            if (hh7Var != null) {
                ph4Var.x(hh7Var, ph4Var.V);
            } else {
                ph4Var.a();
            }
        }
        ph4Var.B();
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

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (V1(motionEvent)) {
            return true;
        }
        W1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        U1();
        Rect rect = this.I1;
        if (rect.isEmpty() || (view = this.H1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
        f3a f3aVar = this.F1;
        if (f3aVar != null) {
            f3aVar.setBounds(rect);
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
