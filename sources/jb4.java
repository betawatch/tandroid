// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jb4 extends ne0 {
    public boolean H;
    public final Paint I;
    public final ep6 J;

    public jb4(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.I = paint;
        ep6 ep6Var = new ep6();
        this.J = ep6Var;
        paint.setColor(1711276032);
        ep6Var.d(0, false);
        ep6Var.c(-1);
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = gl.M(22.0f);
            canvas.drawCircle(width, height, M, this.I);
            ep6 ep6Var = this.J;
            ep6Var.setBounds(width - M, height - M, width + M, height + M);
            ep6Var.draw(canvas);
        }
    }
}
