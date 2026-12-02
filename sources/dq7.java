// default package

import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class dq7 extends vec implements jb4, va4 {
    public static final /* synthetic */ int w3 = 0;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public final qq7 q3;
    public boolean r3;
    public boolean s3;
    public boolean t3;
    public boolean u3;
    public final /* synthetic */ hq7 v3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dq7(hq7 hq7Var, Context context, int i, f fVar, af afVar, vg vgVar) {
        super(context, r2, r3, false, fVar, afVar, vgVar, r8);
        int i2;
        int i3;
        atb atbVar;
        atb atbVar2;
        this.v3 = hq7Var;
        i2 = ((e) hq7Var).currentAccount;
        i3 = ((e) hq7Var).classGuid;
        atbVar = ((e) hq7Var).resourceProvider;
        atbVar2 = ((e) hq7Var).resourceProvider;
        this.q3 = new qq7(hq7Var, atbVar2, new gp6(this, (byte) 18));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        cq7 cq7Var = new cq7(this, i);
        this.f3 = cq7Var;
        setLayoutManager(cq7Var);
    }

    @Override // ub9
    public final boolean L0(View view, float f, float f2) {
        if (!(view instanceof mb4)) {
            return true;
        }
        mb4 mb4Var = (mb4) view;
        fb4 fb4Var = mb4Var.E;
        return mb4Var.T <= 0.0f || fb4Var.getVisibility() != 0 || f2 < ((float) fb4Var.getTop()) || f2 > ((float) fb4Var.getBottom());
    }

    public final void R1() {
        int childCount;
        float top;
        hq7 hq7Var = this.v3;
        boolean G0 = hq7Var.G0();
        if ((G0 || this.s3) && (childCount = getChildCount()) != 0) {
            if (!G0) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.s3 = false;
                return;
            }
            aq7 aq7Var = hq7Var.Y[this.n3];
            View m = (aq7Var == null || !aq7Var.c) ? null : this.f3.m(aq7Var.e);
            if (m != null) {
                top = (aq7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += hq7.C0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= hq7.C0(childAt2, -1.0f);
                childAt2.setTranslationY(top - childAt2.getTop());
            }
            this.s3 = true;
        }
    }

    public final void S1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = ue6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z = ue6.a0;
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
            float M = gl.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = nf4.A(max, M, 0.3f, M);
            }
            boolean z2 = max >= M;
            if (z2 == this.p3) {
                throw null;
            }
            this.p3 = z2;
            if (!z2) {
                throw null;
            }
            this.v3.B0();
            throw null;
        }
    }

    public final boolean T1(z77 z77Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        hq7 hq7Var = this.v3;
        kc4 kc4Var = hq7Var.b0;
        boolean z = clickableSpan instanceof odc;
        TLRPC.User X1 = z ? hq7Var.getMessagesController().X1(Utilities.A(((odc) clickableSpan).getURL())) : null;
        if (z) {
            if (X1 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof mq4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = zqe.b(url, url != null && y01.h(url));
        boolean z2 = b != null && kc4Var.b != null && url.equals(hq7Var.c0) && SystemClock.uptimeMillis() - kc4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            hq7Var.j0(hq7Var.t0(this.n3, z77Var, str, b), false, equals ? y01.C(Uri.parse(url)).toString() : null);
            hq7Var.c0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            hq7Var.getMessagesController().I3(X1, null, hq7Var, 0);
        }
        return true;
    }

    @Override // ub9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.t3 = false;
        }
        if (!this.t3) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.u3) {
            this.u3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.t3 = false;
        return true;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.r3;
        if (!z && (view instanceof mb4) && ((mb4) view).r0) {
            return false;
        }
        if (!z && (view instanceof xa4) && ((xa4) view).P) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView
    public final void i0(View view) {
        super.i0(view);
        if (!(view instanceof mb4)) {
            if (view instanceof xa4) {
                ((xa4) view).p();
                return;
            }
            return;
        }
        mb4 mb4Var = (mb4) view;
        if (mb4Var.g0 != wja.S0) {
            z77 z77Var = mb4Var.K;
            if (z77Var != null) {
                mb4Var.r(z77Var, mb4Var.L);
            } else {
                mb4Var.a();
            }
        }
        mb4Var.u();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void j0(View view) {
        if (this.s3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void m(Canvas canvas, View view, long j) {
        this.r3 = true;
        drawChild(canvas, view, j);
        this.r3 = false;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        S1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        R1();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.o3) {
            S1(motionEvent);
            return true;
        }
        if (motionEvent.getActionMasked() != 0) {
            S1(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
