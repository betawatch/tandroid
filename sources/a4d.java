// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a4d extends o4d {
    public boolean c0;
    private final Path d0;
    public final /* synthetic */ b4d e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4d(b4d b4dVar, Context context) {
        super(context, null);
        this.e0 = b4dVar;
        this.d0 = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c0) {
            this.d0.rewind();
            float O = cn.O(24.0f);
            RectF rectF = cn.P;
            rectF.set(0.0f, cn.m, getWidth(), getHeight());
            this.d0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.d0);
        }
        super.dispatchDraw(canvas);
        if (this.c0) {
            canvas.restore();
        }
    }

    @Override // o4d
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override // o4d
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override // o4d
    public final boolean h(MotionEvent motionEvent) {
        Object j0 = ((pw6) this.e0).j0();
        if (j0 instanceof ow6) {
            return ((ow6) j0).d0(motionEvent, false);
        }
        return false;
    }

    @Override // o4d
    public final boolean i(MotionEvent motionEvent) {
        Object j0 = ((pw6) this.e0).j0();
        if (j0 instanceof ow6) {
            return ((ow6) j0).d0(motionEvent, true);
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void setTabletLayout(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        invalidate();
    }

    @Override // o4d
    public final void t(View view, View view2, int i, int i2) {
        this.e0.g0();
    }

    @Override // o4d
    public final void u() {
        eq3 eq3Var;
        b4d b4dVar = this.e0;
        pw6 pw6Var = (pw6) b4dVar;
        if (pw6Var.M != null) {
            pw6Var.C0(pw6Var.c.getCurrentPosition(), true);
            pw6Var.D0(false, 0.0f);
        }
        pw6Var.k0();
        a4d a4dVar = pw6Var.c;
        if (a4dVar != null) {
            int currentPosition = a4dVar.getCurrentPosition();
            pw6Var.p0(true);
            if (currentPosition != 3) {
                pw6Var.i0(3);
            }
            Integer num = pw6Var.P;
            if (num != null && currentPosition == pw6Var.w && (eq3Var = pw6Var.Q) != null) {
                eq3Var.Y4(num.intValue());
                pw6Var.P = null;
            }
        }
        if (pw6Var.y) {
            pw6Var.y = false;
            cn.g3(new kw6(pw6Var, (byte) 7));
        }
        b4dVar.g0();
    }

    @Override // o4d
    public final void w(boolean z) {
        b4d b4dVar = this.e0;
        pw6 pw6Var = (pw6) b4dVar;
        boolean z2 = !z;
        if (pw6Var.M != null) {
            float positionAnimated = pw6Var.c.getPositionAnimated();
            pw6Var.D0(z2, positionAnimated);
            if (!z) {
                pw6Var.C0(Math.round(positionAnimated), true);
            }
        }
        pw6Var.q0();
        pw6Var.k0();
        pw6Var.b.invalidate();
        b4dVar.g0();
        b4dVar.checkSystemBarColors();
    }
}
