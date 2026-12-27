// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g2a extends i1a implements Drawable.Callback {
    public final uee c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public wph h0;
    public Bitmap i0;

    public g2a(m2a m2aVar, Rect rect, int i, int i2, int i3) {
        super(m2aVar, rect, i);
        this.f0 = i2;
        this.g0 = i3;
        uee ueeVar = new uee();
        this.c0 = ueeVar;
        ueeVar.setCallback(this);
        ueeVar.n = qo6.M0(2131743280, null);
        ueeVar.o = qo6.M0(2131743281, null);
        ueeVar.p = qo6.M0(2131743275, null);
        ueeVar.j = new ay9(m2aVar, (byte) 5);
        int i4 = this.c;
        this.d0 = i4;
        this.e0 = ueeVar.a(i4);
    }

    @Override // i1a
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.e0 + rect.bottom;
    }

    @Override // i1a
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view != null) {
            return this.c0.i.a(view, motionEvent);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    public final float j0(dg2 dg2Var) {
        int i;
        if (dg2Var != null) {
            m2a m2aVar = this.a;
            if (m2aVar.s || m2aVar.u) {
                i = an.Y1(Math.max(0.0f, Math.min(1.0f, dg2Var.N1)), this.V, this.T);
                return i;
            }
        }
        i = this.T;
        return i;
    }

    public final float k0(dg2 dg2Var) {
        if (dg2Var != null) {
            m2a m2aVar = this.a;
            if (m2aVar.s || m2aVar.u) {
                return an.V1(this.U, this.S, Math.max(0.0f, Math.min(1.0f, dg2Var.N1)));
            }
        }
        return this.S;
    }

    @Override // i1a
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = this.d0 + i;
        int i4 = this.e0 + i2;
        uee ueeVar = this.c0;
        ueeVar.setBounds(i, i2, i3, i4);
        ueeVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
