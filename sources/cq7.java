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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cq7 extends tec implements kb4, wa4 {
    public static final /* synthetic */ int w3 = 0;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public final pq7 q3;
    public boolean r3;
    public boolean s3;
    public boolean t3;
    public boolean u3;
    public final /* synthetic */ gq7 v3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cq7(gq7 gq7Var, Context context, int i, f fVar, af afVar, vg vgVar) {
        super(context, r2, r3, false, fVar, afVar, vgVar, r8);
        int i2;
        int i3;
        ysb ysbVar;
        ysb ysbVar2;
        this.v3 = gq7Var;
        i2 = ((e) gq7Var).currentAccount;
        i3 = ((e) gq7Var).classGuid;
        ysbVar = ((e) gq7Var).resourceProvider;
        ysbVar2 = ((e) gq7Var).resourceProvider;
        this.q3 = new pq7(gq7Var, ysbVar2, new hp6(this, (byte) 19));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        bq7 bq7Var = new bq7(this, i);
        this.f3 = bq7Var;
        setLayoutManager(bq7Var);
    }

    @Override // tb9
    public final boolean L0(View view, float f, float f2) {
        if (!(view instanceof nb4)) {
            return true;
        }
        nb4 nb4Var = (nb4) view;
        gb4 gb4Var = nb4Var.y;
        return nb4Var.S <= 0.0f || gb4Var.getVisibility() != 0 || f2 < ((float) gb4Var.getTop()) || f2 > ((float) gb4Var.getBottom());
    }

    public final void R1() {
        int childCount;
        float top;
        gq7 gq7Var = this.v3;
        boolean A0 = gq7Var.A0();
        if ((A0 || this.s3) && (childCount = getChildCount()) != 0) {
            if (!A0) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.s3 = false;
                return;
            }
            zp7 zp7Var = gq7Var.X[this.n3];
            View m = (zp7Var == null || !zp7Var.c) ? null : this.f3.m(zp7Var.e);
            if (m != null) {
                top = (zp7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += gq7.w0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= gq7.w0(childAt2, -1.0f);
                childAt2.setTranslationY(top - childAt2.getTop());
            }
            this.s3 = true;
        }
    }

    public final void S1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = ve6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z = ve6.a0;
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
                max = of4.A(max, M, 0.3f, M);
            }
            boolean z2 = max >= M;
            if (z2 == this.p3) {
                throw null;
            }
            this.p3 = z2;
            if (!z2) {
                throw null;
            }
            this.v3.v0();
            throw null;
        }
    }

    public final boolean T1(a87 a87Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        gq7 gq7Var = this.v3;
        lc4 lc4Var = gq7Var.a0;
        boolean z = clickableSpan instanceof mdc;
        TLRPC.User X1 = z ? gq7Var.getMessagesController().X1(Utilities.A(((mdc) clickableSpan).getURL())) : null;
        if (z) {
            if (X1 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof nq4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = yqe.b(url, url != null && y01.h(url));
        boolean z2 = b != null && lc4Var.b != null && url.equals(gq7Var.b0) && SystemClock.uptimeMillis() - lc4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            gq7Var.i0(gq7Var.p0(this.n3, a87Var, str, b), false, equals ? y01.C(Uri.parse(url)).toString() : null);
            gq7Var.b0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            gq7Var.getMessagesController().I3(X1, null, gq7Var, 0);
        }
        return true;
    }

    @Override // tb9, android.view.ViewGroup, android.view.View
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

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.r3;
        if (!z && (view instanceof nb4) && ((nb4) view).o0) {
            return false;
        }
        if (!z && (view instanceof ya4) && ((ya4) view).P) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView
    public final void i0(View view) {
        super.i0(view);
        if (view instanceof nb4) {
            ((nb4) view).r();
        } else if (view instanceof ya4) {
            ((ya4) view).p();
        }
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

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        S1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        R1();
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
