// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lq9 extends np9 implements Drawable.Callback {
    public final fgc Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public kqf e0;
    public Bitmap f0;

    public lq9(rq9 rq9Var, Rect rect, int i, int i2, int i3) {
        super(rq9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        fgc fgcVar = new fgc();
        this.Z = fgcVar;
        fgcVar.setCallback(this);
        fgcVar.n = pf6.M0(2131743472, null);
        fgcVar.o = pf6.M0(2131743473, null);
        fgcVar.p = pf6.M0(2131743467, null);
        fgcVar.j = new ua9(rq9Var, (byte) 16);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = fgcVar.a(i4);
    }

    @Override // np9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.b0 + rect.bottom;
    }

    @Override // np9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view != null) {
            return this.Z.i.a(view, motionEvent);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    public final float j0(sd2 sd2Var) {
        int i;
        if (sd2Var != null) {
            rq9 rq9Var = this.a;
            if (rq9Var.s || rq9Var.u) {
                i = ol.V1(Math.max(0.0f, Math.min(1.0f, sd2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(sd2 sd2Var) {
        if (sd2Var != null) {
            rq9 rq9Var = this.a;
            if (rq9Var.s || rq9Var.u) {
                return ol.S1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, sd2Var.L1)));
            }
        }
        return this.P;
    }

    @Override // np9
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = this.a0 + i;
        int i4 = this.b0 + i2;
        fgc fgcVar = this.Z;
        fgcVar.setBounds(i, i2, i3, i4);
        fgcVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
