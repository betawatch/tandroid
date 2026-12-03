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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tq7 extends qfc implements ec4, qb4 {
    public static final /* synthetic */ int w3 = 0;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public final gr7 q3;
    public boolean r3;
    public boolean s3;
    public boolean t3;
    public boolean u3;
    public final /* synthetic */ xq7 v3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tq7(xq7 xq7Var, Context context, int i, f fVar, kf kfVar, eh ehVar) {
        super(context, r2, r3, false, fVar, kfVar, ehVar, r8);
        int i2;
        int i3;
        stb stbVar;
        stb stbVar2;
        this.v3 = xq7Var;
        i2 = ((e) xq7Var).currentAccount;
        i3 = ((e) xq7Var).classGuid;
        stbVar = ((e) xq7Var).resourceProvider;
        stbVar2 = ((e) xq7Var).resourceProvider;
        this.q3 = new gr7(xq7Var, stbVar2, new bq6(this, (byte) 18));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        sq7 sq7Var = new sq7(this, i);
        this.f3 = sq7Var;
        setLayoutManager(sq7Var);
    }

    @Override // mc9
    public final boolean L0(View view, float f, float f2) {
        if (!(view instanceof hc4)) {
            return true;
        }
        hc4 hc4Var = (hc4) view;
        ac4 ac4Var = hc4Var.E;
        return hc4Var.T <= 0.0f || ac4Var.getVisibility() != 0 || f2 < ((float) ac4Var.getTop()) || f2 > ((float) ac4Var.getBottom());
    }

    public final void S1() {
        int childCount;
        float top;
        xq7 xq7Var = this.v3;
        boolean H0 = xq7Var.H0();
        if ((H0 || this.s3) && (childCount = getChildCount()) != 0) {
            if (!H0) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.s3 = false;
                return;
            }
            qq7 qq7Var = xq7Var.Y[this.n3];
            View m = (qq7Var == null || !qq7Var.c) ? null : this.f3.m(qq7Var.e);
            if (m != null) {
                top = (qq7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += xq7.D0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= xq7.D0(childAt2, -1.0f);
                childAt2.setTranslationY(top - childAt2.getTop());
            }
            this.s3 = true;
        }
    }

    public final void T1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = qf6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z = qf6.a0;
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
            float M = pl.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = en4.z(max, M, 0.3f, M);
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

    public final boolean U1(u87 u87Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        xq7 xq7Var = this.v3;
        gd4 gd4Var = xq7Var.b0;
        boolean z = clickableSpan instanceof jec;
        TLRPC.User X1 = z ? xq7Var.getMessagesController().X1(Utilities.A(((jec) clickableSpan).getURL())) : null;
        if (z) {
            if (X1 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof hr4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = xre.b(url, url != null && l11.h(url));
        boolean z2 = b != null && gd4Var.b != null && url.equals(xq7Var.c0) && SystemClock.uptimeMillis() - gd4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            xq7Var.j0(xq7Var.t0(this.n3, u87Var, str, b), false, equals ? l11.C(Uri.parse(url)).toString() : null);
            xq7Var.c0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            xq7Var.getMessagesController().J3(X1, null, xq7Var, 0);
        }
        return true;
    }

    @Override // mc9, android.view.ViewGroup, android.view.View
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

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.r3;
        if (!z && (view instanceof hc4) && ((hc4) view).r0) {
            return false;
        }
        if (!z && (view instanceof sb4) && ((sb4) view).P) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView
    public final void i0(View view) {
        super.i0(view);
        if (!(view instanceof hc4)) {
            if (view instanceof sb4) {
                ((sb4) view).p();
                return;
            }
            return;
        }
        hc4 hc4Var = (hc4) view;
        if (hc4Var.g0 != mka.R0) {
            u87 u87Var = hc4Var.K;
            if (u87Var != null) {
                hc4Var.r(u87Var, hc4Var.L);
            } else {
                hc4Var.a();
            }
        }
        hc4Var.u();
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

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        T1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        S1();
        Rect rect = this.F1;
        if (rect.isEmpty() || (view = this.E1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
        fg0 fg0Var = this.C1;
        if (fg0Var != null) {
            fg0Var.setBounds(rect);
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
