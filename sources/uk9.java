// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uk9 extends wj9 implements Drawable.Callback {
    public final fhf c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public hjh h0;
    public Bitmap i0;

    public uk9(al9 al9Var, Rect rect, int i, int i2, int i3) {
        super(al9Var, rect, i);
        this.f0 = i2;
        this.g0 = i3;
        fhf fhfVar = new fhf();
        this.c0 = fhfVar;
        fhfVar.setCallback(this);
        fhfVar.n = md6.M0(2131743182, null);
        fhfVar.o = md6.M0(2131743183, null);
        fhfVar.p = md6.M0(2131743177, null);
        fhfVar.j = new vf9(al9Var, (byte) 6);
        int i4 = this.c;
        this.d0 = i4;
        this.e0 = fhfVar.a(i4);
    }

    @Override // wj9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.e0 + rect.bottom;
    }

    @Override // wj9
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

    public final float j0(tb2 tb2Var) {
        int i;
        if (tb2Var != null) {
            al9 al9Var = this.a;
            if (al9Var.s || al9Var.u) {
                i = pm.Y1(Math.max(0.0f, Math.min(1.0f, tb2Var.N1)), this.V, this.T);
                return i;
            }
        }
        i = this.T;
        return i;
    }

    public final float k0(tb2 tb2Var) {
        if (tb2Var != null) {
            al9 al9Var = this.a;
            if (al9Var.s || al9Var.u) {
                return pm.V1(this.U, this.S, Math.max(0.0f, Math.min(1.0f, tb2Var.N1)));
            }
        }
        return this.S;
    }

    @Override // wj9
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = this.d0 + i;
        int i4 = this.e0 + i2;
        fhf fhfVar = this.c0;
        fhfVar.setBounds(i, i2, i3, i4);
        fhfVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
