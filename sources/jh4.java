// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jh4 extends vg0 {
    public boolean K;
    public int L;
    public hh7 M;
    public float N;
    public final Paint O;
    public final ez6 P;

    public jh4(Context context) {
        super(context);
        this.N = 1.0f;
        Paint paint = new Paint(1);
        this.O = paint;
        ez6 ez6Var = new ez6();
        this.P = ez6Var;
        paint.setColor(1711276032);
        ez6Var.d(0, false);
        ez6Var.c(-1);
    }

    @Override // vg0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mb2.e(this);
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        jh4 jh4Var;
        Canvas canvas2;
        hh7 hh7Var;
        super.onDraw(canvas);
        if (this.K || (hh7Var = this.M) == null || PhotoViewer.O0(hh7Var)) {
            jh4Var = this;
            canvas2 = canvas;
            mb2.e(jh4Var);
        } else {
            fo l = getImageReceiver().l();
            if (l != null) {
                jh4Var = this;
                canvas2 = canvas;
                mb2.a(jh4Var, canvas2, this.L, this.M, l, getImageReceiver(), 34);
            } else {
                jh4Var = this;
                canvas2 = canvas;
                mb2.e(jh4Var);
            }
        }
        if (!jh4Var.K || jh4Var.N <= 0.0f) {
            return;
        }
        int width = jh4Var.getWidth() / 2;
        int height = jh4Var.getHeight() / 2;
        int M = an.M(22.0f);
        float V1 = an.V1(0.5f, 1.0f, jh4Var.N);
        canvas2.save();
        float f = width;
        float f2 = height;
        canvas2.scale(V1, V1, f, f2);
        int i = (int) (jh4Var.N * 102.0f);
        Paint paint = jh4Var.O;
        paint.setAlpha(i);
        canvas2.drawCircle(f, f2, M, paint);
        float f3 = jh4Var.N;
        ez6 ez6Var = jh4Var.P;
        ez6Var.o = f3;
        ez6Var.setBounds(width - M, height - M, width + M, height + M);
        ez6Var.draw(canvas2);
        canvas2.restore();
    }
}
