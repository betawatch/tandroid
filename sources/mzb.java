// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class mzb extends TextView {
    public boolean a;
    public final gn b;
    public final nk2 c;

    public mzb(Context context) {
        super(context);
        this.a = false;
        this.b = new gn(320L, this, a73.h);
        this.c = new nk2(-1);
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
            canvas2.translate(0.0f, bm.M(6.0f) * e);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (e > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = width - ((int) ((1.0f - e) * bm.M(6.0f)));
            nk2 nk2Var = this.c;
            nk2Var.setAlpha((int) (e * 255.0f));
            nk2Var.setBounds(M - (nk2Var.getIntrinsicWidth() / 2), height - (nk2Var.getIntrinsicWidth() / 2), (nk2Var.getIntrinsicWidth() / 2) + M, (nk2Var.getIntrinsicHeight() / 2) + height);
            nk2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
