// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ioc extends woc {
    public boolean W;
    private final Path a0;
    public final /* synthetic */ joc b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ioc(joc jocVar, Context context) {
        super(context, null);
        this.b0 = jocVar;
        this.a0 = new Path();
    }

    @Override // woc
    public final boolean d(MotionEvent motionEvent) {
        Object c0 = ((fn6) this.b0).c0();
        if (c0 instanceof en6) {
            return ((en6) c0).X(motionEvent, false);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = ol.O(24.0f);
            RectF rectF = ol.P;
            rectF.set(0.0f, ol.m, getWidth(), getHeight());
            this.a0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.a0);
        }
        super.dispatchDraw(canvas);
        if (this.W) {
            canvas.restore();
        }
    }

    @Override // woc
    public final boolean g(MotionEvent motionEvent) {
        Object c0 = ((fn6) this.b0).c0();
        if (c0 instanceof en6) {
            return ((en6) c0).X(motionEvent, true);
        }
        return false;
    }

    @Override // woc
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override // woc
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // woc
    public final void r(View view, View view2, int i, int i2) {
        this.b0.Z();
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

    @Override // woc
    public final void t() {
        rl3 rl3Var;
        joc jocVar = this.b0;
        fn6 fn6Var = (fn6) jocVar;
        if (fn6Var.J != null) {
            fn6Var.u0(fn6Var.c.getCurrentPosition(), true);
            fn6Var.v0(false, 0.0f);
        }
        fn6Var.d0();
        ioc iocVar = fn6Var.c;
        if (iocVar != null) {
            int currentPosition = iocVar.getCurrentPosition();
            fn6Var.i0(true);
            if (currentPosition != 3) {
                fn6Var.b0(3);
            }
            Integer num = fn6Var.M;
            if (num != null && currentPosition == fn6Var.w && (rl3Var = fn6Var.N) != null) {
                rl3Var.Q4(num.intValue());
                fn6Var.M = null;
            }
        }
        if (fn6Var.y) {
            fn6Var.y = false;
            ol.d3(new an6(fn6Var, (byte) 6));
        }
        jocVar.Z();
    }

    @Override // woc
    public final void v(boolean z) {
        joc jocVar = this.b0;
        fn6 fn6Var = (fn6) jocVar;
        boolean z2 = !z;
        if (fn6Var.J != null) {
            float positionAnimated = fn6Var.c.getPositionAnimated();
            fn6Var.v0(z2, positionAnimated);
            if (!z) {
                fn6Var.u0(Math.round(positionAnimated), true);
            }
        }
        fn6Var.j0();
        fn6Var.d0();
        fn6Var.b.invalidate();
        jocVar.Z();
        jocVar.checkSystemBarColors();
    }
}
