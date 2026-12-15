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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kt7 extends akc implements bd4, nc4 {
    public static final /* synthetic */ int G3 = 0;
    public float A3;
    public float B3;
    public VelocityTracker C3;
    public boolean D3;
    public boolean E3;
    public final /* synthetic */ pt7 F3;
    public final int o3;
    public boolean p3;
    public boolean q3;
    public float r3;
    public final eu7 s3;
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
    public kt7(pt7 pt7Var, Context context, int i, f fVar, wf wfVar, qh qhVar) {
        super(context, r2, r3, false, fVar, wfVar, qhVar, r8);
        int i2;
        int i3;
        cyb cybVar;
        cyb cybVar2;
        this.F3 = pt7Var;
        i2 = ((e) pt7Var).currentAccount;
        i3 = ((e) pt7Var).classGuid;
        cybVar = ((e) pt7Var).resourceProvider;
        this.r3 = -1.0f;
        cybVar2 = ((e) pt7Var).resourceProvider;
        this.s3 = new eu7(pt7Var, cybVar2, new ws6(this, (byte) 18));
        this.o3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        jt7 jt7Var = new jt7(this, i);
        this.g3 = jt7Var;
        setLayoutManager(jt7Var);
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

    @Override // gg9
    public final boolean N0(View view, float f, float f2) {
        if (!(view instanceof fd4)) {
            return true;
        }
        fd4 fd4Var = (fd4) view;
        wc4 wc4Var = fd4Var.K;
        return fd4Var.d0 <= 0.0f || wc4Var.getVisibility() != 0 || f2 < ((float) wc4Var.getTop()) || f2 > ((float) wc4Var.getBottom());
    }

    public final void S1() {
        int childCount;
        float top;
        pt7 pt7Var = this.F3;
        boolean Y0 = pt7Var.Y0();
        if ((Y0 || this.u3) && (childCount = getChildCount()) != 0) {
            if (!Y0) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.u3 = false;
                return;
            }
            ht7 ht7Var = pt7Var.Y[this.o3];
            View m = (ht7Var == null || !ht7Var.c) ? null : this.g3.m(ht7Var.e);
            if (m != null) {
                top = (ht7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += pt7.V0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= pt7.V0(childAt2, -1.0f);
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
        pt7 pt7Var = this.F3;
        if (actionMasked != 5 || this.v3 || motionEvent.getPointerCount() != 2 || this.p3 || pt7Var.X0(i)) {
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
                        float y = ss9.y(this.z3, (float) (Math.log(r0 / this.y3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float Y1 = Y1(-1, motionEvent) + this.A3;
                        ht7 ht7Var = pt7Var.Y[i];
                        if (ht7Var != null && ht7Var.h && ht7Var.i != Y1) {
                            z = true;
                        }
                        if (z) {
                            ht7Var.i = Y1;
                        }
                        mt7 mt7Var = pt7Var.V;
                        if (mt7Var.a != y) {
                            mt7Var.c(y);
                            return true;
                        }
                        if (z) {
                            pt7Var.o0(i);
                            return true;
                        }
                    }
                }
                return true;
            }
        } else if (Z1(-1, motionEvent) >= bm.M(16.0f)) {
            this.v3 = true;
            H0();
            O0(true);
            getParent().requestDisallowInterceptTouchEvent(true);
            V1(motionEvent, -1, true);
            return true;
        }
        return false;
    }

    public final void U1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = ki6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.p3 = false;
            getWidth();
            boolean z = ki6.a0;
            motionEvent.getX();
            if (z) {
                getWidth();
            }
            G(motionEvent.getX(), motionEvent.getY());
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
                max = jo4.z(max, M, 0.3f, M);
            }
            boolean z2 = max >= M;
            if (z2 == this.q3) {
                throw null;
            }
            this.q3 = z2;
            if (!z2) {
                throw null;
            }
            this.F3.R0();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V1(MotionEvent motionEvent, int i, boolean z) {
        lt7[] lt7VarArr;
        ht7 ht7Var;
        VelocityTracker velocityTracker;
        float f;
        float Y1 = Y1(i, motionEvent);
        pt7 pt7Var = this.F3;
        mt7 mt7Var = pt7Var.V;
        ht7[] ht7VarArr = pt7Var.Y;
        int i2 = this.o3;
        if (z) {
            mt7Var.c(mt7Var.a);
            int i3 = 0;
            while (true) {
                lt7VarArr = pt7Var.b;
                if (i3 >= lt7VarArr.length) {
                    break;
                }
                if (i3 != i2) {
                    ht7VarArr[i3] = pt7Var.v0(i3);
                }
                i3++;
            }
            kt7 kt7Var = lt7VarArr[i2].g;
            if (kt7Var != null) {
                float f2 = Float.MAX_VALUE;
                View view = null;
                for (int i4 = 0; i4 < kt7Var.getChildCount(); i4++) {
                    View childAt = kt7Var.getChildAt(i4);
                    if (RecyclerView.T(childAt) != -1) {
                        float translationY = childAt.getTranslationY() + childAt.getTop();
                        float V0 = pt7.V0(childAt, -1.0f) + translationY;
                        float f3 = Y1 < translationY ? translationY - Y1 : Y1 > V0 ? Y1 - V0 : 0.0f;
                        if (f3 < f2) {
                            f2 = f3;
                            view = childAt;
                        }
                    }
                }
                if (view != null) {
                    float translationY2 = view.getTranslationY() + view.getTop();
                    float V02 = pt7.V0(view, -1.0f);
                    ht7Var = new ht7();
                    ht7Var.h = true;
                    ht7Var.e = RecyclerView.T(view);
                    ht7Var.i = Y1;
                    ht7Var.j = V02 > 0.0f ? zu2.g(Y1, translationY2, V02, 1.0f, 0.0f) : 0.0f;
                    ht7Var.k = mt7Var.a;
                    ht7Var.l = translationY2;
                    ht7Var.m = translationY2 + V02;
                    lt7 lt7Var = lt7VarArr[i2];
                    int[] iArr = new int[2];
                    lt7Var.g.getLocationInWindow(iArr);
                    float f4 = iArr[1];
                    float N0 = pt7Var.N0();
                    View view2 = pt7Var.fragmentView;
                    if (view2 != null) {
                        view2.getLocationInWindow(iArr);
                        f = (iArr[1] - f4) + N0;
                    } else {
                        f = N0 - f4;
                    }
                    nt7 nt7Var = lt7Var.k;
                    LinearLayout linearLayout = lt7Var.l;
                    if (nt7Var != null && linearLayout != null && Boolean.TRUE.equals(lt7Var.o) && linearLayout.isAttachedToWindow()) {
                        nt7Var.getLocationInWindow(iArr);
                        f = Math.max(f, ((((((nt7Var.getScaleY() - 1.0f) * nt7Var.getHeight()) / 2.0f) + (iArr[1] - nt7Var.getTranslationY())) + linearLayout.getTop()) + linearLayout.getHeight()) - f4);
                    }
                    ht7Var.n = f + bm.M(6.0f);
                    ht7Var.o = kt7Var.getHeight() - kt7Var.getPaddingBottom();
                    if (ht7Var == null) {
                        ht7Var = pt7Var.v0(i2);
                    }
                    ht7VarArr[i2] = ht7Var;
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
            ht7Var = null;
            if (ht7Var == null) {
            }
            ht7VarArr[i2] = ht7Var;
            this.A3 = 0.0f;
            velocityTracker = this.C3;
            if (velocityTracker == null) {
            }
            velocityTracker.clear();
            this.C3.addMovement(motionEvent);
            this.B3 = Z1(i, motionEvent);
        } else {
            ht7 ht7Var2 = ht7VarArr[i2];
            this.A3 = (ht7Var2 == null || !ht7Var2.h) ? 0.0f : ht7Var2.i - Y1;
        }
        this.x3 = true;
        this.y3 = Math.max(bm.M(16.0f), Z1(i, motionEvent));
        this.z3 = mt7Var.a;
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
        pt7 pt7Var = this.F3;
        mt7 mt7Var = pt7Var.V;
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
                f = o40.A(this.C3.getYVelocity(pointerId2) - this.C3.getYVelocity(pointerId), y, (this.C3.getXVelocity(pointerId2) - this.C3.getXVelocity(pointerId)) * x, hypot);
                float max = Math.max(bm.M(16.0f), Z1(-1, motionEvent));
                float f3 = (float) ((f / max) / 0.7884573820386862d);
                float f4 = mt7Var.b;
                float f5 = f4 <= 0.5f ? -1.0f : 1.0f;
                float f6 = (mt7Var.a - f4) * f5;
                f2 = f * f5;
                float f7 = (max - this.B3) * f5;
                if (f2 >= bm.M(300.0f) ? f2 <= (-bm.M(300.0f)) || f6 < 0.35f : f7 < bm.M(12.0f) && f6 < 0.35f) {
                }
                z2 = z == pt7Var.U;
                float f8 = z ? 1.0f : 0.0f;
                if (!z2) {
                    f8 = mt7Var.b;
                }
                if (mt7Var.f) {
                    mt7Var.a(f8);
                } else {
                    mt7Var.f = false;
                    if (mt7Var.a == f8) {
                        mt7Var.b = f8;
                        mt7Var.g.x1();
                    } else {
                        mt7Var.a(f8);
                        pza pzaVar = mt7Var.c;
                        if (pzaVar.f) {
                            pzaVar.a = f3;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                pt7Var.K0();
                pt7Var.P1(z, true);
                return;
            }
        }
        f = 0.0f;
        float max2 = Math.max(bm.M(16.0f), Z1(-1, motionEvent));
        float f32 = (float) ((f / max2) / 0.7884573820386862d);
        float f42 = mt7Var.b;
        if (f42 <= 0.5f) {
        }
        float f62 = (mt7Var.a - f42) * f5;
        f2 = f * f5;
        float f72 = (max2 - this.B3) * f5;
        if (f2 >= bm.M(300.0f)) {
        }
        if (z == pt7Var.U) {
        }
        if (z) {
        }
        if (!z2) {
        }
        if (mt7Var.f) {
        }
        if (z2) {
        }
    }

    public final boolean X1(db7 db7Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        pt7 pt7Var = this.F3;
        ne4 ne4Var = pt7Var.b0;
        boolean z = clickableSpan instanceof ric;
        TLRPC.User X1 = z ? pt7Var.getMessagesController().X1(Utilities.A(((ric) clickableSpan).getURL())) : null;
        if (z) {
            if (X1 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof ls4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = owe.b(url, url != null && v11.h(url));
        boolean z2 = b != null && ne4Var.b != null && url.equals(pt7Var.c0) && SystemClock.uptimeMillis() - ne4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            pt7Var.s0(pt7Var.G0(this.o3, db7Var, str, b), false, equals ? v11.C(Uri.parse(url)).toString() : null);
            pt7Var.c0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            pt7Var.getMessagesController().J3(X1, null, pt7Var, 0);
        }
        return true;
    }

    @Override // akc, gg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pt7 pt7Var;
        rs1 rs1Var;
        int i = this.o3;
        if (i != 2 && (rs1Var = (pt7Var = this.F3).x) != null && i == rs1Var.getCurrentPosition()) {
            float N1 = pt7Var.N1(i);
            if (N1 != this.r3) {
                this.r3 = N1;
                pt7Var.f2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // gg9, android.view.ViewGroup, android.view.View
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

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.t3;
        if (!z && (view instanceof fd4) && ((fd4) view).Q0) {
            return false;
        }
        if (!z && (view instanceof pc4) && ((pc4) view).P) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView
    public final void j0(View view) {
        super.j0(view);
        if (!(view instanceof fd4)) {
            if (view instanceof pc4) {
                ((pc4) view).p();
                return;
            }
            return;
        }
        fd4 fd4Var = (fd4) view;
        if (fd4Var.F0 != joa.S0) {
            db7 db7Var = fd4Var.Q;
            if (db7Var != null) {
                fd4Var.x(db7Var, fd4Var.R);
            } else {
                fd4Var.a();
            }
        }
        fd4Var.B();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        if (this.u3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n(Canvas canvas, View view, long j) {
        this.t3 = true;
        drawChild(canvas, view, j);
        this.t3 = false;
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (T1(motionEvent)) {
            return true;
        }
        U1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        S1();
        Rect rect = this.F1;
        if (rect.isEmpty() || (view = this.E1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
        zv9 zv9Var = this.C1;
        if (zv9Var != null) {
            zv9Var.setBounds(rect);
        }
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
