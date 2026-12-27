// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class mqd extends TextView {
    public boolean a;
    public final go b;
    public final lm2 c;

    public mqd(Context context) {
        super(context);
        this.a = false;
        this.b = new go(320L, this, d93.h);
        this.c = new lm2(-1);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.b.e(this.a);
        if (e < 1.0f) {
            if (e <= 0.0f) {
                canvas.save();
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - e) * 255.0f), 31);
            }
            canvas2.translate(0.0f, an.M(6.0f) * e);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (e > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = width - ((int) ((1.0f - e) * an.M(6.0f)));
            lm2 lm2Var = this.c;
            lm2Var.setAlpha((int) (e * 255.0f));
            lm2Var.setBounds(M - (lm2Var.getIntrinsicWidth() / 2), height - (lm2Var.getIntrinsicWidth() / 2), (lm2Var.getIntrinsicWidth() / 2) + M, (lm2Var.getIntrinsicHeight() / 2) + height);
            lm2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
