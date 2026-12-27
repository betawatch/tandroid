// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h1a extends j0a implements Drawable.Callback {
    public final ide c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public hoh h0;
    public Bitmap i0;

    public h1a(n1a n1aVar, Rect rect, int i, int i2, int i3) {
        super(n1aVar, rect, i);
        this.f0 = i2;
        this.g0 = i3;
        ide ideVar = new ide();
        this.c0 = ideVar;
        ideVar.setCallback(this);
        ideVar.n = oo6.M0(2131743280, null);
        ideVar.o = oo6.M0(2131743281, null);
        ideVar.p = oo6.M0(2131743275, null);
        ideVar.j = new bx9(n1aVar, (byte) 5);
        int i4 = this.c;
        this.d0 = i4;
        this.e0 = ideVar.a(i4);
    }

    @Override // j0a
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.e0 + rect.bottom;
    }

    @Override // j0a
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

    public final float j0(cg2 cg2Var) {
        int i;
        if (cg2Var != null) {
            n1a n1aVar = this.a;
            if (n1aVar.s || n1aVar.u) {
                i = an.Y1(Math.max(0.0f, Math.min(1.0f, cg2Var.N1)), this.V, this.T);
                return i;
            }
        }
        i = this.T;
        return i;
    }

    public final float k0(cg2 cg2Var) {
        if (cg2Var != null) {
            n1a n1aVar = this.a;
            if (n1aVar.s || n1aVar.u) {
                return an.V1(this.U, this.S, Math.max(0.0f, Math.min(1.0f, cg2Var.N1)));
            }
        }
        return this.S;
    }

    @Override // j0a
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = this.d0 + i;
        int i4 = this.e0 + i2;
        ide ideVar = this.c0;
        ideVar.setBounds(i, i2, i3, i4);
        ideVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
