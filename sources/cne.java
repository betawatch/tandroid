// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cne extends qne {
    public boolean c0;
    private final Path d0;
    public final /* synthetic */ dne e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cne(dne dneVar, Context context) {
        super(context, null);
        this.e0 = dneVar;
        this.d0 = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c0) {
            this.d0.rewind();
            float O = an.O(24.0f);
            RectF rectF = an.P;
            rectF.set(0.0f, an.m, getWidth(), getHeight());
            this.d0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.d0);
        }
        super.dispatchDraw(canvas);
        if (this.c0) {
            canvas.restore();
        }
    }

    @Override // qne
    public final boolean g(MotionEvent motionEvent) {
        Object k0 = ((jw6) this.e0).k0();
        if (k0 instanceof iw6) {
            return ((iw6) k0).d0(motionEvent, false);
        }
        return false;
    }

    @Override // qne
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override // qne
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override // qne
    public final boolean h(MotionEvent motionEvent) {
        Object k0 = ((jw6) this.e0).k0();
        if (k0 instanceof iw6) {
            return ((iw6) k0).d0(motionEvent, true);
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // qne
    public final void s(View view, View view2, int i, int i2) {
        this.e0.h0();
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

    @Override // qne
    public final void t() {
        yp3 yp3Var;
        dne dneVar = this.e0;
        jw6 jw6Var = (jw6) dneVar;
        if (jw6Var.M != null) {
            jw6Var.C0(jw6Var.c.getCurrentPosition(), true);
            jw6Var.D0(false, 0.0f);
        }
        jw6Var.l0();
        cne cneVar = jw6Var.c;
        if (cneVar != null) {
            int currentPosition = cneVar.getCurrentPosition();
            jw6Var.q0(true);
            if (currentPosition != 3) {
                jw6Var.j0(3);
            }
            Integer num = jw6Var.P;
            if (num != null && currentPosition == jw6Var.w && (yp3Var = jw6Var.Q) != null) {
                yp3Var.Y4(num.intValue());
                jw6Var.P = null;
            }
        }
        if (jw6Var.y) {
            jw6Var.y = false;
            an.h3(new ew6(jw6Var, (byte) 7));
        }
        dneVar.h0();
    }

    @Override // qne
    public final void v(boolean z) {
        dne dneVar = this.e0;
        jw6 jw6Var = (jw6) dneVar;
        boolean z2 = !z;
        if (jw6Var.M != null) {
            float positionAnimated = jw6Var.c.getPositionAnimated();
            jw6Var.D0(z2, positionAnimated);
            if (!z) {
                jw6Var.C0(Math.round(positionAnimated), true);
            }
        }
        jw6Var.r0();
        jw6Var.l0();
        jw6Var.b.invalidate();
        dneVar.h0();
        dneVar.checkSystemBarColors();
    }
}
