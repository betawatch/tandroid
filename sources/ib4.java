// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ib4 extends ne0 {
    public boolean H;
    public final Paint I;
    public final dp6 J;

    public ib4(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.I = paint;
        dp6 dp6Var = new dp6();
        this.J = dp6Var;
        paint.setColor(1711276032);
        dp6Var.d(0, false);
        dp6Var.c(-1);
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = gl.M(22.0f);
            canvas.drawCircle(width, height, M, this.I);
            dp6 dp6Var = this.J;
            dp6Var.setBounds(width - M, height - M, width + M, height + M);
            dp6Var.draw(canvas);
        }
    }
}
