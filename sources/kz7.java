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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kz7 extends qsc implements pg4, ag4 {
    public static final /* synthetic */ int J3 = 0;
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public VelocityTracker F3;
    public boolean G3;
    public boolean H3;
    public final /* synthetic */ pz7 I3;
    public final int r3;
    public boolean s3;
    public boolean t3;
    public float u3;
    public final e08 v3;
    public boolean w3;
    public boolean x3;
    public boolean y3;
    public boolean z3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kz7(pz7 pz7Var, Context context, int i, e eVar, xf xfVar, rh rhVar) {
        super(context, r2, r3, false, eVar, xfVar, rhVar, r8);
        int i2;
        int i3;
        f6c f6cVar;
        f6c f6cVar2;
        this.I3 = pz7Var;
        i2 = ((e) pz7Var).currentAccount;
        i3 = ((e) pz7Var).classGuid;
        f6cVar = ((e) pz7Var).resourceProvider;
        this.u3 = -1.0f;
        f6cVar2 = ((e) pz7Var).resourceProvider;
        this.v3 = new e08(pz7Var, f6cVar2, new vw6(this, (byte) 19));
        this.r3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        jz7 jz7Var = new jz7(this, i);
        this.j3 = jz7Var;
        setLayoutManager(jz7Var);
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

    @Override // bn9
    public final boolean N0(View view, float f, float f2) {
        if (!(view instanceof tg4)) {
            return true;
        }
        tg4 tg4Var = (tg4) view;
        jg4 jg4Var = tg4Var.N;
        return tg4Var.g0 <= 0.0f || jg4Var.getVisibility() != 0 || f2 < ((float) jg4Var.getTop()) || f2 > ((float) jg4Var.getBottom());
    }

    public final void S1() {
        int childCount;
        float top;
        pz7 pz7Var = this.I3;
        boolean f1 = pz7Var.f1();
        if ((f1 || this.x3) && (childCount = getChildCount()) != 0) {
            if (!f1) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.x3 = false;
                return;
            }
            hz7 hz7Var = pz7Var.b0[this.r3];
            View m = (hz7Var == null || !hz7Var.c) ? null : this.j3.m(hz7Var.e);
            if (m != null) {
                top = (hz7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += pz7.c1(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= pz7.c1(childAt2, -1.0f);
                childAt2.setTranslationY(top - childAt2.getTop());
            }
            this.x3 = true;
        }
    }

    public final boolean T1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.A3 = false;
            this.z3 = false;
            this.y3 = false;
            return false;
        }
        int i = this.r3;
        pz7 pz7Var = this.I3;
        if (actionMasked != 5 || this.y3 || motionEvent.getPointerCount() != 2 || this.s3 || pz7Var.e1(i)) {
            if (this.y3) {
                VelocityTracker velocityTracker = this.F3;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (actionMasked == 5) {
                    if (motionEvent.getPointerCount() == 2 && !this.A3) {
                        V1(motionEvent, -1, true);
                        return true;
                    }
                    if (this.A3) {
                        V1(motionEvent, -1, false);
                        return true;
                    }
                } else if (actionMasked != 2 || motionEvent.getPointerCount() < 2) {
                    if (actionMasked == 6) {
                        if (motionEvent.getPointerCount() == 2) {
                            W1(motionEvent);
                            return true;
                        }
                        if (this.A3) {
                            V1(motionEvent, motionEvent.getActionIndex(), false);
                            return true;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        W1(motionEvent);
                        this.y3 = false;
                        VelocityTracker velocityTracker2 = this.F3;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                            this.F3 = null;
                        }
                    }
                } else if (this.A3) {
                    if (Z1(-1, motionEvent) > 0.0f) {
                        float y = cyb.y(this.C3, (float) (Math.log(r0 / this.B3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float Y1 = Y1(-1, motionEvent) + this.D3;
                        hz7 hz7Var = pz7Var.b0[i];
                        if (hz7Var != null && hz7Var.h && hz7Var.i != Y1) {
                            z = true;
                        }
                        if (z) {
                            hz7Var.i = Y1;
                        }
                        mz7 mz7Var = pz7Var.Y;
                        if (mz7Var.a != y) {
                            mz7Var.c(y);
                            return true;
                        }
                        if (z) {
                            pz7Var.u0(i);
                            return true;
                        }
                    }
                }
                return true;
            }
        } else if (Z1(-1, motionEvent) >= cm.M(16.0f)) {
            this.y3 = true;
            I0();
            O0(true);
            getParent().requestDisallowInterceptTouchEvent(true);
            V1(motionEvent, -1, true);
            return true;
        }
        return false;
    }

    public final void U1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = on6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.s3 = false;
            getWidth();
            boolean z = on6.a0;
            motionEvent.getX();
            if (z) {
                getWidth();
            }
            H(motionEvent.getX(), motionEvent.getY());
            return;
        }
        if (actionMasked != 2) {
            if ((actionMasked == 1 || actionMasked == 3) && this.s3) {
                this.s3 = false;
                throw null;
            }
            return;
        }
        float x = (motionEvent.getX() - 0.0f) * f;
        motionEvent.getY();
        if (this.s3) {
            float M = cm.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = nk4.z(max, M, 0.3f, M);
            }
            boolean z2 = max >= M;
            if (z2 == this.t3) {
                throw null;
            }
            this.t3 = z2;
            if (!z2) {
                throw null;
            }
            this.I3.Y0();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V1(MotionEvent motionEvent, int i, boolean z) {
        lz7[] lz7VarArr;
        hz7 hz7Var;
        VelocityTracker velocityTracker;
        float f;
        float Y1 = Y1(i, motionEvent);
        pz7 pz7Var = this.I3;
        mz7 mz7Var = pz7Var.Y;
        hz7[] hz7VarArr = pz7Var.b0;
        int i2 = this.r3;
        if (z) {
            mz7Var.c(mz7Var.a);
            int i3 = 0;
            while (true) {
                lz7VarArr = pz7Var.b;
                if (i3 >= lz7VarArr.length) {
                    break;
                }
                if (i3 != i2) {
                    hz7VarArr[i3] = pz7Var.C0(i3);
                }
                i3++;
            }
            kz7 kz7Var = lz7VarArr[i2].g;
            if (kz7Var != null) {
                float f2 = Float.MAX_VALUE;
                View view = null;
                for (int i4 = 0; i4 < kz7Var.getChildCount(); i4++) {
                    View childAt = kz7Var.getChildAt(i4);
                    if (RecyclerView.U(childAt) != -1) {
                        float translationY = childAt.getTranslationY() + childAt.getTop();
                        float c1 = pz7.c1(childAt, -1.0f) + translationY;
                        float f3 = Y1 < translationY ? translationY - Y1 : Y1 > c1 ? Y1 - c1 : 0.0f;
                        if (f3 < f2) {
                            f2 = f3;
                            view = childAt;
                        }
                    }
                }
                if (view != null) {
                    float translationY2 = view.getTranslationY() + view.getTop();
                    float c12 = pz7.c1(view, -1.0f);
                    hz7Var = new hz7();
                    hz7Var.h = true;
                    hz7Var.e = RecyclerView.U(view);
                    hz7Var.i = Y1;
                    hz7Var.j = c12 > 0.0f ? xv2.j(Y1, translationY2, c12, 1.0f, 0.0f) : 0.0f;
                    hz7Var.k = mz7Var.a;
                    hz7Var.l = translationY2;
                    hz7Var.m = translationY2 + c12;
                    lz7 lz7Var = lz7VarArr[i2];
                    int[] iArr = new int[2];
                    lz7Var.g.getLocationInWindow(iArr);
                    float f4 = iArr[1];
                    float U0 = pz7Var.U0();
                    View view2 = pz7Var.fragmentView;
                    if (view2 != null) {
                        view2.getLocationInWindow(iArr);
                        f = (iArr[1] - f4) + U0;
                    } else {
                        f = U0 - f4;
                    }
                    nz7 nz7Var = lz7Var.k;
                    LinearLayout linearLayout = lz7Var.l;
                    if (nz7Var != null && linearLayout != null && Boolean.TRUE.equals(lz7Var.o) && linearLayout.isAttachedToWindow()) {
                        nz7Var.getLocationInWindow(iArr);
                        f = Math.max(f, ((((((nz7Var.getScaleY() - 1.0f) * nz7Var.getHeight()) / 2.0f) + (iArr[1] - nz7Var.getTranslationY())) + linearLayout.getTop()) + linearLayout.getHeight()) - f4);
                    }
                    hz7Var.n = f + cm.M(6.0f);
                    hz7Var.o = kz7Var.getHeight() - kz7Var.getPaddingBottom();
                    if (hz7Var == null) {
                        hz7Var = pz7Var.C0(i2);
                    }
                    hz7VarArr[i2] = hz7Var;
                    this.D3 = 0.0f;
                    velocityTracker = this.F3;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.F3 = velocityTracker;
                    }
                    velocityTracker.clear();
                    this.F3.addMovement(motionEvent);
                    this.E3 = Z1(i, motionEvent);
                }
            }
            hz7Var = null;
            if (hz7Var == null) {
            }
            hz7VarArr[i2] = hz7Var;
            this.D3 = 0.0f;
            velocityTracker = this.F3;
            if (velocityTracker == null) {
            }
            velocityTracker.clear();
            this.F3.addMovement(motionEvent);
            this.E3 = Z1(i, motionEvent);
        } else {
            hz7 hz7Var2 = hz7VarArr[i2];
            this.D3 = (hz7Var2 == null || !hz7Var2.h) ? 0.0f : hz7Var2.i - Y1;
        }
        this.A3 = true;
        this.B3 = Math.max(cm.M(16.0f), Z1(i, motionEvent));
        this.C3 = mz7Var.a;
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
        pz7 pz7Var = this.I3;
        mz7 mz7Var = pz7Var.Y;
        if (!this.A3) {
            return;
        }
        this.A3 = false;
        if (this.F3 != null && motionEvent.getPointerCount() >= 2) {
            this.F3.computeCurrentVelocity(1000);
            int pointerId = motionEvent.getPointerId(0);
            int pointerId2 = motionEvent.getPointerId(1);
            float x = motionEvent.getX(1) - motionEvent.getX(0);
            float y = motionEvent.getY(1) - motionEvent.getY(0);
            float hypot = (float) Math.hypot(x, y);
            if (hypot > 0.0f) {
                f = y40.A(this.F3.getYVelocity(pointerId2) - this.F3.getYVelocity(pointerId), y, (this.F3.getXVelocity(pointerId2) - this.F3.getXVelocity(pointerId)) * x, hypot);
                float max = Math.max(cm.M(16.0f), Z1(-1, motionEvent));
                float f3 = (float) ((f / max) / 0.7884573820386862d);
                float f4 = mz7Var.b;
                float f5 = f4 <= 0.5f ? -1.0f : 1.0f;
                float f6 = (mz7Var.a - f4) * f5;
                f2 = f * f5;
                float f7 = (max - this.E3) * f5;
                if (f2 >= cm.M(300.0f) ? f2 <= (-cm.M(300.0f)) || f6 < 0.35f : f7 < cm.M(12.0f) && f6 < 0.35f) {
                }
                z2 = z == pz7Var.X;
                float f8 = z ? 1.0f : 0.0f;
                if (!z2) {
                    f8 = mz7Var.b;
                }
                if (mz7Var.f) {
                    mz7Var.a(f8);
                } else {
                    mz7Var.f = false;
                    if (mz7Var.a == f8) {
                        mz7Var.b = f8;
                        mz7Var.g.E1();
                    } else {
                        mz7Var.a(f8);
                        j7b j7bVar = mz7Var.c;
                        if (j7bVar.f) {
                            j7bVar.a = f3;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                pz7Var.R0();
                pz7Var.W1(z, true);
                return;
            }
        }
        f = 0.0f;
        float max2 = Math.max(cm.M(16.0f), Z1(-1, motionEvent));
        float f32 = (float) ((f / max2) / 0.7884573820386862d);
        float f42 = mz7Var.b;
        if (f42 <= 0.5f) {
        }
        float f62 = (mz7Var.a - f42) * f5;
        f2 = f * f5;
        float f72 = (max2 - this.E3) * f5;
        if (f2 >= cm.M(300.0f)) {
        }
        if (z == pz7Var.X) {
        }
        if (z) {
        }
        if (!z2) {
        }
        if (mz7Var.f) {
        }
        if (z2) {
        }
    }

    public final boolean X1(ug7 ug7Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        pz7 pz7Var = this.I3;
        ai4 ai4Var = pz7Var.e0;
        boolean z = clickableSpan instanceof grc;
        TLRPC.User X1 = z ? pz7Var.getMessagesController().X1(Utilities.A(((grc) clickableSpan).getURL())) : null;
        if (z) {
            if (X1 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof hw4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = a8f.b(url, url != null && l21.h(url));
        boolean z2 = b != null && ai4Var.b != null && url.equals(pz7Var.f0) && SystemClock.uptimeMillis() - ai4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            pz7Var.y0(pz7Var.N0(this.r3, ug7Var, str, b), false, equals ? l21.C(Uri.parse(url)).toString() : null);
            pz7Var.f0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            pz7Var.getMessagesController().J3(X1, null, pz7Var, 0);
        }
        return true;
    }

    @Override // qsc, bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pz7 pz7Var;
        jt1 jt1Var;
        int i = this.r3;
        if (i != 2 && (jt1Var = (pz7Var = this.I3).x) != null && i == jt1Var.getCurrentPosition()) {
            float U1 = pz7Var.U1(i);
            if (U1 != this.u3) {
                this.u3 = U1;
                pz7Var.m2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.G3 = false;
        }
        if (!this.G3) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.H3) {
            this.H3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.G3 = false;
        return true;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.w3;
        if (!z && (view instanceof tg4) && ((tg4) view).T0) {
            return false;
        }
        if (!z && (view instanceof cg4) && ((cg4) view).S) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        if (!(view instanceof tg4)) {
            if (view instanceof cg4) {
                ((cg4) view).p();
                return;
            }
            return;
        }
        tg4 tg4Var = (tg4) view;
        if (tg4Var.I0 != hwa.S0) {
            ug7 ug7Var = tg4Var.T;
            if (ug7Var != null) {
                tg4Var.x(ug7Var, tg4Var.U);
            } else {
                tg4Var.a();
            }
        }
        tg4Var.B();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void l0(View view) {
        if (this.x3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o(Canvas canvas, View view, long j) {
        this.w3 = true;
        drawChild(canvas, view, j);
        this.w3 = false;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (T1(motionEvent)) {
            return true;
        }
        U1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        S1();
        Rect rect = this.I1;
        if (rect.isEmpty() || (view = this.H1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
        w2a w2aVar = this.F1;
        if (w2aVar != null) {
            w2aVar.setBounds(rect);
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!T1(motionEvent)) {
            if (this.s3) {
                U1(motionEvent);
                return true;
            }
            if (motionEvent.getActionMasked() != 0) {
                U1(motionEvent);
            }
            return super.onTouchEvent(motionEvent);
        }
        if (!this.z3) {
            this.z3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.onTouchEvent(obtain);
            obtain.recycle();
        }
        return true;
    }
}
