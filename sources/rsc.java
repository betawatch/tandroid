// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rsc extends ftc {
    public boolean W;
    private final Path a0;
    public final /* synthetic */ ssc b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rsc(ssc sscVar, Context context) {
        super(context, null);
        this.b0 = sscVar;
        this.a0 = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = bm.O(24.0f);
            RectF rectF = bm.P;
            rectF.set(0.0f, bm.m, getWidth(), getHeight());
            this.a0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.a0);
        }
        super.dispatchDraw(canvas);
        if (this.W) {
            canvas.restore();
        }
    }

    @Override // ftc
    public final boolean f(MotionEvent motionEvent) {
        Object d0 = ((zp6) this.b0).d0();
        if (d0 instanceof yp6) {
            return ((yp6) d0).X(motionEvent, false);
        }
        return false;
    }

    @Override // ftc
    public final boolean g(MotionEvent motionEvent) {
        Object d0 = ((zp6) this.b0).d0();
        if (d0 instanceof yp6) {
            return ((yp6) d0).X(motionEvent, true);
        }
        return false;
    }

    @Override // ftc
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override // ftc
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // ftc
    public final void s(View view, View view2, int i, int i2) {
        this.b0.a0();
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void setTabletLayout(boolean z) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        invalidate();
    }

    @Override // ftc
    public final void t() {
        om3 om3Var;
        ssc sscVar = this.b0;
        zp6 zp6Var = (zp6) sscVar;
        if (zp6Var.J != null) {
            zp6Var.v0(zp6Var.c.getCurrentPosition(), true);
            zp6Var.w0(false, 0.0f);
        }
        zp6Var.e0();
        rsc rscVar = zp6Var.c;
        if (rscVar != null) {
            int currentPosition = rscVar.getCurrentPosition();
            zp6Var.j0(true);
            if (currentPosition != 3) {
                zp6Var.c0(3);
            }
            Integer num = zp6Var.M;
            if (num != null && currentPosition == zp6Var.w && (om3Var = zp6Var.N) != null) {
                om3Var.R4(num.intValue());
                zp6Var.M = null;
            }
        }
        if (zp6Var.y) {
            zp6Var.y = false;
            bm.f3(new up6(zp6Var, (byte) 7));
        }
        sscVar.a0();
    }

    @Override // ftc
    public final void w(boolean z) {
        ssc sscVar = this.b0;
        zp6 zp6Var = (zp6) sscVar;
        boolean z2 = !z;
        if (zp6Var.J != null) {
            float positionAnimated = zp6Var.c.getPositionAnimated();
            zp6Var.w0(z2, positionAnimated);
            if (!z) {
                zp6Var.v0(Math.round(positionAnimated), true);
            }
        }
        zp6Var.k0();
        zp6Var.e0();
        zp6Var.b.invalidate();
        sscVar.a0();
        sscVar.checkSystemBarColors();
    }
}
