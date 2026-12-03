// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sq7 extends pfc implements dc4, pb4 {
    public static final /* synthetic */ int w3 = 0;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public final fr7 q3;
    public boolean r3;
    public boolean s3;
    public boolean t3;
    public boolean u3;
    public final /* synthetic */ wq7 v3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sq7(wq7 wq7Var, Context context, int i, f fVar, jf jfVar, dh dhVar) {
        super(context, r2, r3, false, fVar, jfVar, dhVar, r8);
        int i2;
        int i3;
        rtb rtbVar;
        rtb rtbVar2;
        this.v3 = wq7Var;
        i2 = ((e) wq7Var).currentAccount;
        i3 = ((e) wq7Var).classGuid;
        rtbVar = ((e) wq7Var).resourceProvider;
        rtbVar2 = ((e) wq7Var).resourceProvider;
        this.q3 = new fr7(wq7Var, rtbVar2, new zp6(this, (byte) 18));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        rq7 rq7Var = new rq7(this, i);
        this.f3 = rq7Var;
        setLayoutManager(rq7Var);
    }

    @Override // lc9
    public final boolean L0(View view, float f, float f2) {
        if (!(view instanceof gc4)) {
            return true;
        }
        gc4 gc4Var = (gc4) view;
        zb4 zb4Var = gc4Var.E;
        return gc4Var.T <= 0.0f || zb4Var.getVisibility() != 0 || f2 < ((float) zb4Var.getTop()) || f2 > ((float) zb4Var.getBottom());
    }

    public final void S1() {
        int childCount;
        float top;
        wq7 wq7Var = this.v3;
        boolean H0 = wq7Var.H0();
        if ((H0 || this.s3) && (childCount = getChildCount()) != 0) {
            if (!H0) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.s3 = false;
                return;
            }
            pq7 pq7Var = wq7Var.Y[this.n3];
            View m = (pq7Var == null || !pq7Var.c) ? null : this.f3.m(pq7Var.e);
            if (m != null) {
                top = (pq7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += wq7.D0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= wq7.D0(childAt2, -1.0f);
                childAt2.setTranslationY(top - childAt2.getTop());
            }
            this.s3 = true;
        }
    }

    public final void T1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = of6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z = of6.a0;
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
            float M = ol.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = ig4.A(max, M, 0.3f, M);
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

    public final boolean U1(s87 s87Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        wq7 wq7Var = this.v3;
        fd4 fd4Var = wq7Var.b0;
        boolean z = clickableSpan instanceof iec;
        TLRPC.User X1 = z ? wq7Var.getMessagesController().X1(Utilities.A(((iec) clickableSpan).getURL())) : null;
        if (z) {
            if (X1 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof fr4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = xre.b(url, url != null && k11.h(url));
        boolean z2 = b != null && fd4Var.b != null && url.equals(wq7Var.c0) && SystemClock.uptimeMillis() - fd4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            wq7Var.j0(wq7Var.t0(this.n3, s87Var, str, b), false, equals ? k11.C(Uri.parse(url)).toString() : null);
            wq7Var.c0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            wq7Var.getMessagesController().H3(X1, null, wq7Var, 0);
        }
        return true;
    }

    @Override // lc9, android.view.ViewGroup, android.view.View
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

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.r3;
        if (!z && (view instanceof gc4) && ((gc4) view).r0) {
            return false;
        }
        if (!z && (view instanceof rb4) && ((rb4) view).P) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView
    public final void i0(View view) {
        super.i0(view);
        if (!(view instanceof gc4)) {
            if (view instanceof rb4) {
                ((rb4) view).p();
                return;
            }
            return;
        }
        gc4 gc4Var = (gc4) view;
        if (gc4Var.g0 != lka.R0) {
            s87 s87Var = gc4Var.K;
            if (s87Var != null) {
                gc4Var.r(s87Var, gc4Var.L);
            } else {
                gc4Var.a();
            }
        }
        gc4Var.u();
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

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        T1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        S1();
        Rect rect = this.F1;
        if (rect.isEmpty() || (view = this.E1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
        eg0 eg0Var = this.C1;
        if (eg0Var != null) {
            eg0Var.setBounds(rect);
        }
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.o3) {
            T1(motionEvent);
            return true;
        }
        if (motionEvent.getActionMasked() != 0) {
            T1(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
