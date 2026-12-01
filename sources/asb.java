// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class asb extends TextView {
    public boolean a;
    public final lm b;
    public final fj2 c;

    public asb(Context context) {
        super(context);
        this.a = false;
        this.b = new lm(320L, this, q53.h);
        this.c = new fj2(-1);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(this.a);
        if (d < 1.0f) {
            if (d <= 0.0f) {
                canvas.save();
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - d) * 255.0f), 31);
            }
            canvas2.translate(0.0f, gl.M(6.0f) * d);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (d > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = width - ((int) ((1.0f - d) * gl.M(6.0f)));
            fj2 fj2Var = this.c;
            fj2Var.setAlpha((int) (d * 255.0f));
            fj2Var.setBounds(M - (fj2Var.getIntrinsicWidth() / 2), height - (fj2Var.getIntrinsicWidth() / 2), (fj2Var.getIntrinsicWidth() / 2) + M, (fj2Var.getIntrinsicHeight() / 2) + height);
            fj2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
