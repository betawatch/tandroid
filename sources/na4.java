// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class na4 extends de0 {
    public boolean H;
    public final Paint I;
    public final go6 J;

    public na4(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.I = paint;
        go6 go6Var = new go6();
        this.J = go6Var;
        paint.setColor(1711276032);
        go6Var.d(0, false);
        go6Var.c(-1);
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = hl.M(22.0f);
            canvas.drawCircle(width, height, M, this.I);
            go6 go6Var = this.J;
            go6Var.setBounds(width - M, height - M, width + M, height + M);
            go6Var.draw(canvas);
        }
    }
}
