// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class frf extends srf {
    public boolean c0;
    private final Path d0;
    public final /* synthetic */ dl6 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public frf(dl6 dl6Var, Context context) {
        super(context, null);
        this.e0 = dl6Var;
        this.d0 = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c0) {
            this.d0.rewind();
            float O = pm.O(24.0f);
            RectF rectF = pm.P;
            rectF.set(0.0f, pm.m, getWidth(), getHeight());
            this.d0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.d0);
        }
        super.dispatchDraw(canvas);
        if (this.c0) {
            canvas.restore();
        }
    }

    @Override // srf
    public final boolean g(MotionEvent motionEvent) {
        Object u0 = this.e0.u0();
        if (u0 instanceof cl6) {
            return ((cl6) u0).c0(motionEvent, false);
        }
        return false;
    }

    @Override // srf
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override // srf
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override // srf
    public final boolean i(MotionEvent motionEvent) {
        Object u0 = this.e0.u0();
        if (u0 instanceof cl6) {
            return ((cl6) u0).c0(motionEvent, true);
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

    @Override // srf
    public final void t(View view, View view2, int i, int i2) {
        this.e0.j0();
    }

    @Override // srf
    public final void u() {
        dk3 dk3Var;
        dl6 dl6Var = this.e0;
        if (dl6Var.M != null) {
            dl6Var.C0(dl6Var.c.getCurrentPosition(), true);
            dl6Var.D0(false, 0.0f);
        }
        dl6Var.e0();
        frf frfVar = dl6Var.c;
        if (frfVar != null) {
            int currentPosition = frfVar.getCurrentPosition();
            dl6Var.l0(true);
            if (currentPosition != 3) {
                dl6Var.t0(3);
            }
            Integer num = dl6Var.P;
            if (num != null && currentPosition == dl6Var.w && (dk3Var = dl6Var.Q) != null) {
                dk3Var.Y4(num.intValue());
                dl6Var.P = null;
            }
        }
        if (dl6Var.y) {
            dl6Var.y = false;
            pm.h3(new yk6(dl6Var, (byte) 7));
        }
        dl6Var.j0();
    }

    @Override // srf
    public final void w(boolean z) {
        boolean z2 = !z;
        dl6 dl6Var = this.e0;
        if (dl6Var.M != null) {
            float positionAnimated = dl6Var.c.getPositionAnimated();
            dl6Var.D0(z2, positionAnimated);
            if (!z) {
                dl6Var.C0(Math.round(positionAnimated), true);
            }
        }
        dl6Var.m0();
        dl6Var.e0();
        dl6Var.b.invalidate();
        dl6Var.j0();
        dl6Var.checkSystemBarColors();
    }
}
