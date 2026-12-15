// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tsc extends htc {
    public boolean W;
    private final Path a0;
    public final /* synthetic */ usc b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tsc(usc uscVar, Context context) {
        super(context, null);
        this.b0 = uscVar;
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

    @Override // htc
    public final boolean f(MotionEvent motionEvent) {
        Object d0 = ((bq6) this.b0).d0();
        if (d0 instanceof aq6) {
            return ((aq6) d0).X(motionEvent, false);
        }
        return false;
    }

    @Override // htc
    public final boolean g(MotionEvent motionEvent) {
        Object d0 = ((bq6) this.b0).d0();
        if (d0 instanceof aq6) {
            return ((aq6) d0).X(motionEvent, true);
        }
        return false;
    }

    @Override // htc
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override // htc
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // htc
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

    @Override // htc
    public final void t() {
        om3 om3Var;
        usc uscVar = this.b0;
        bq6 bq6Var = (bq6) uscVar;
        if (bq6Var.J != null) {
            bq6Var.v0(bq6Var.c.getCurrentPosition(), true);
            bq6Var.w0(false, 0.0f);
        }
        bq6Var.e0();
        tsc tscVar = bq6Var.c;
        if (tscVar != null) {
            int currentPosition = tscVar.getCurrentPosition();
            bq6Var.j0(true);
            if (currentPosition != 3) {
                bq6Var.c0(3);
            }
            Integer num = bq6Var.M;
            if (num != null && currentPosition == bq6Var.w && (om3Var = bq6Var.N) != null) {
                om3Var.R4(num.intValue());
                bq6Var.M = null;
            }
        }
        if (bq6Var.y) {
            bq6Var.y = false;
            bm.f3(new wp6(bq6Var, (byte) 7));
        }
        uscVar.a0();
    }

    @Override // htc
    public final void w(boolean z) {
        usc uscVar = this.b0;
        bq6 bq6Var = (bq6) uscVar;
        boolean z2 = !z;
        if (bq6Var.J != null) {
            float positionAnimated = bq6Var.c.getPositionAnimated();
            bq6Var.w0(z2, positionAnimated);
            if (!z) {
                bq6Var.v0(Math.round(positionAnimated), true);
            }
        }
        bq6Var.k0();
        bq6Var.e0();
        bq6Var.b.invalidate();
        uscVar.a0();
        uscVar.checkSystemBarColors();
    }
}
