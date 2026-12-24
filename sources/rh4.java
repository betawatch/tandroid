// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rh4 extends yg0 {
    public boolean K;
    public int L;
    public fi7 M;
    public float N;
    public final Paint O;
    public final a07 P;

    public rh4(Context context) {
        super(context);
        this.N = 1.0f;
        Paint paint = new Paint(1);
        this.O = paint;
        a07 a07Var = new a07();
        this.P = a07Var;
        paint.setColor(1711276032);
        a07Var.d(0, false);
        a07Var.c(-1);
    }

    @Override // yg0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vb2.e(this);
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        rh4 rh4Var;
        Canvas canvas2;
        fi7 fi7Var;
        super.onDraw(canvas);
        if (this.K || (fi7Var = this.M) == null || PhotoViewer.O0(fi7Var)) {
            rh4Var = this;
            canvas2 = canvas;
            vb2.e(rh4Var);
        } else {
            ho l = getImageReceiver().l();
            if (l != null) {
                rh4Var = this;
                canvas2 = canvas;
                vb2.a(rh4Var, canvas2, this.L, this.M, l, getImageReceiver(), 34);
            } else {
                rh4Var = this;
                canvas2 = canvas;
                vb2.e(rh4Var);
            }
        }
        if (!rh4Var.K || rh4Var.N <= 0.0f) {
            return;
        }
        int width = rh4Var.getWidth() / 2;
        int height = rh4Var.getHeight() / 2;
        int M = cn.M(22.0f);
        float V1 = cn.V1(0.5f, 1.0f, rh4Var.N);
        canvas2.save();
        float f = width;
        float f2 = height;
        canvas2.scale(V1, V1, f, f2);
        int i = (int) (rh4Var.N * 102.0f);
        Paint paint = rh4Var.O;
        paint.setAlpha(i);
        canvas2.drawCircle(f, f2, M, paint);
        float f3 = rh4Var.N;
        a07 a07Var = rh4Var.P;
        a07Var.o = f3;
        a07Var.setBounds(width - M, height - M, width + M, height + M);
        a07Var.draw(canvas2);
        canvas2.restore();
    }
}
