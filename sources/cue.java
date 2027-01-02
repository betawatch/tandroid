// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class cue extends TextView {
    public boolean a;
    public final un b;
    public final qh2 c;

    public cue(Context context) {
        super(context);
        this.a = false;
        this.b = new un(320L, this, q33.h);
        this.c = new qh2(-1);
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
            canvas2.translate(0.0f, pm.M(6.0f) * e);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (e > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = width - ((int) ((1.0f - e) * pm.M(6.0f)));
            qh2 qh2Var = this.c;
            qh2Var.setAlpha((int) (e * 255.0f));
            qh2Var.setBounds(M - (qh2Var.getIntrinsicWidth() / 2), height - (qh2Var.getIntrinsicWidth() / 2), (qh2Var.getIntrinsicWidth() / 2) + M, (qh2Var.getIntrinsicHeight() / 2) + height);
            qh2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
