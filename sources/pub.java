// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class pub extends TextView {
    public boolean a;
    public final zm b;
    public final xj2 c;

    public pub(Context context) {
        super(context);
        this.a = false;
        this.b = new zm(320L, this, n63.h);
        this.c = new xj2(-1);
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
            canvas2.translate(0.0f, ul.M(6.0f) * d);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (d > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = width - ((int) ((1.0f - d) * ul.M(6.0f)));
            xj2 xj2Var = this.c;
            xj2Var.setAlpha((int) (d * 255.0f));
            xj2Var.setBounds(M - (xj2Var.getIntrinsicWidth() / 2), height - (xj2Var.getIntrinsicWidth() / 2), (xj2Var.getIntrinsicWidth() / 2) + M, (xj2Var.getIntrinsicHeight() / 2) + height);
            xj2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
