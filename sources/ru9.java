// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ru9 extends tt9 implements Drawable.Callback {
    public final c9f c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public fm5 h0;
    public Bitmap i0;

    public ru9(xu9 xu9Var, Rect rect, int i, int i2, int i3) {
        super(xu9Var, rect, i);
        this.f0 = i2;
        this.g0 = i3;
        c9f c9fVar = new c9f();
        this.c0 = c9fVar;
        c9fVar.setCallback(this);
        c9fVar.n = fj6.M0(2131743246, null);
        c9fVar.o = fj6.M0(2131743247, null);
        c9fVar.p = fj6.M0(2131743241, null);
        c9fVar.j = new um9(xu9Var, (byte) 10);
        int i4 = this.c;
        this.d0 = i4;
        this.e0 = c9fVar.a(i4);
    }

    @Override // tt9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.e0 + rect.bottom;
    }

    @Override // tt9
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

    public final float j0(wd2 wd2Var) {
        int i;
        if (wd2Var != null) {
            xu9 xu9Var = this.a;
            if (xu9Var.s || xu9Var.u) {
                i = nm.Y1(Math.max(0.0f, Math.min(1.0f, wd2Var.N1)), this.V, this.T);
                return i;
            }
        }
        i = this.T;
        return i;
    }

    public final float k0(wd2 wd2Var) {
        if (wd2Var != null) {
            xu9 xu9Var = this.a;
            if (xu9Var.s || xu9Var.u) {
                return nm.V1(this.U, this.S, Math.max(0.0f, Math.min(1.0f, wd2Var.N1)));
            }
        }
        return this.S;
    }

    @Override // tt9
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = this.d0 + i;
        int i4 = this.e0 + i2;
        c9f c9fVar = this.c0;
        c9fVar.setBounds(i, i2, i3, i4);
        c9fVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
