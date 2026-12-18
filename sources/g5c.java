// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class g5c extends TextView {
    public boolean a;
    public final hn b;
    public final ql2 c;

    public g5c(Context context) {
        super(context);
        this.a = false;
        this.b = new hn(320L, this, i83.h);
        this.c = new ql2(-1);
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
            canvas2.translate(0.0f, cm.M(6.0f) * d);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (d > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = width - ((int) ((1.0f - d) * cm.M(6.0f)));
            ql2 ql2Var = this.c;
            ql2Var.setAlpha((int) (d * 255.0f));
            ql2Var.setBounds(M - (ql2Var.getIntrinsicWidth() / 2), height - (ql2Var.getIntrinsicWidth() / 2), (ql2Var.getIntrinsicWidth() / 2) + M, (ql2Var.getIntrinsicHeight() / 2) + height);
            ql2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
