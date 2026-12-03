// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class i00 extends b15 {
    public final /* synthetic */ l00 A0;
    public final RectF x0;
    public final RectF y0;
    Path z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i00(l00 l00Var, Context context, int i, stb stbVar) {
        super(i, stbVar, context);
        this.A0 = l00Var;
        this.x0 = new RectF();
        this.y0 = new RectF();
        this.z0 = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        l00 l00Var = this.A0;
        g00 g00Var = l00Var.R1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = g00Var.b;
            f00 f00Var = l00Var.P1;
            RectF rectF = this.x0;
            if (!zoc.c(frameLayout2, f00Var, rectF)) {
                return true;
            }
            RectF rectF2 = this.y0;
            if (!zoc.c(frameLayout, this, rectF2)) {
                return true;
            }
            float centerX = rectF2.centerX() - ol.M(40.0f);
            float centerY = rectF2.centerY() - ol.M(40.0f);
            if (!rectF.isEmpty()) {
                canvas.save();
                canvas.clipPath(this.z0);
                canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                dn9.n(g00Var.getHeight(), 2.0f, rectF2.centerY(), rectF2.centerX() - (g00Var.getWidth() / 2.0f), canvas);
                g00Var.b(g00Var.getWidth() / 2.0f, ol.M(104.0f), g00Var.getWidth(), g00Var.getHeight(), canvas);
                g00Var.c(g00Var.getWidth() / 2.0f, ol.M(104.0f), g00Var.getWidth(), g00Var.getHeight(), canvas);
                canvas.restore();
                canvas.save();
                canvas.translate(centerX, centerY);
                canvas.scale(ol.M(80.0f) / rectF.width(), ol.M(80.0f) / rectF.height());
                g00Var.b.draw(canvas);
                canvas.restore();
            }
        }
        return drawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.z0.rewind();
        RectF rectF = this.x0;
        rectF.set(0.0f, 0.0f, i, i2);
        rectF.inset(ol.M(3.33f), ol.M(4.0f));
        this.z0.addRoundRect(rectF, ol.M(11.0f), ol.M(11.0f), Path.Direction.CW);
    }
}
