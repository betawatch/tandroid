// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o00 extends q15 {
    Path A0;
    public final /* synthetic */ r00 B0;
    public final RectF y0;
    public final RectF z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o00(r00 r00Var, Context context, int i, nvb nvbVar) {
        super(i, nvbVar, context);
        this.B0 = r00Var;
        this.y0 = new RectF();
        this.z0 = new RectF();
        this.A0 = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r00 r00Var = this.B0;
        m00 m00Var = r00Var.R1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = m00Var.b;
            l00 l00Var = r00Var.P1;
            RectF rectF = this.y0;
            if (!wqc.c(frameLayout2, l00Var, rectF)) {
                return true;
            }
            RectF rectF2 = this.z0;
            if (!wqc.c(frameLayout, this, rectF2)) {
                return true;
            }
            float centerX = rectF2.centerX() - ul.M(40.0f);
            float centerY = rectF2.centerY() - ul.M(40.0f);
            if (!rectF.isEmpty()) {
                canvas.save();
                canvas.clipPath(this.A0);
                canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                to9.n(m00Var.getHeight(), 2.0f, rectF2.centerY(), rectF2.centerX() - (m00Var.getWidth() / 2.0f), canvas);
                m00Var.b(m00Var.getWidth() / 2.0f, ul.M(104.0f), m00Var.getWidth(), m00Var.getHeight(), canvas);
                m00Var.c(m00Var.getWidth() / 2.0f, ul.M(104.0f), m00Var.getWidth(), m00Var.getHeight(), canvas);
                canvas.restore();
                canvas.save();
                canvas.translate(centerX, centerY);
                canvas.scale(ul.M(80.0f) / rectF.width(), ul.M(80.0f) / rectF.height());
                m00Var.b.draw(canvas);
                canvas.restore();
            }
        }
        return drawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.A0.rewind();
        RectF rectF = this.y0;
        rectF.set(0.0f, 0.0f, i, i2);
        rectF.inset(ul.M(3.33f), ul.M(4.0f));
        this.A0.addRoundRect(rectF, ul.M(11.0f), ul.M(11.0f), Path.Direction.CW);
    }
}
