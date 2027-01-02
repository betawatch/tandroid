// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c10 extends b05 {
    public final RectF B0;
    public final RectF C0;
    Path D0;
    public final /* synthetic */ f10 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c10(f10 f10Var, Context context, int i, ave aveVar) {
        super(i, aveVar, context);
        this.E0 = f10Var;
        this.B0 = new RectF();
        this.C0 = new RectF();
        this.D0 = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        f10 f10Var = this.E0;
        b10 b10Var = f10Var.U1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = b10Var.b;
            a10 a10Var = f10Var.S1;
            RectF rectF = this.B0;
            if (!vrf.c(frameLayout2, a10Var, rectF)) {
                return true;
            }
            RectF rectF2 = this.C0;
            if (!vrf.c(frameLayout, this, rectF2)) {
                return true;
            }
            float centerX = rectF2.centerX() - pm.M(40.0f);
            float centerY = rectF2.centerY() - pm.M(40.0f);
            if (!rectF.isEmpty()) {
                canvas.save();
                canvas.clipPath(this.D0);
                canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                dja.q(b10Var.getHeight(), 2.0f, rectF2.centerY(), rectF2.centerX() - (b10Var.getWidth() / 2.0f), canvas);
                b10Var.b(b10Var.getWidth() / 2.0f, pm.M(104.0f), b10Var.getWidth(), b10Var.getHeight(), canvas);
                b10Var.c(b10Var.getWidth() / 2.0f, pm.M(104.0f), b10Var.getWidth(), b10Var.getHeight(), canvas);
                canvas.restore();
                canvas.save();
                canvas.translate(centerX, centerY);
                canvas.scale(pm.M(80.0f) / rectF.width(), pm.M(80.0f) / rectF.height());
                b10Var.b.draw(canvas);
                canvas.restore();
            }
        }
        return drawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.D0.rewind();
        RectF rectF = this.B0;
        rectF.set(0.0f, 0.0f, i, i2);
        rectF.inset(pm.M(3.33f), pm.M(4.0f));
        this.D0.addRoundRect(rectF, pm.M(11.0f), pm.M(11.0f), Path.Direction.CW);
    }
}
