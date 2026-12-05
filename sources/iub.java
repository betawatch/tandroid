// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class iub extends TextView {
    public boolean a;
    public final um b;
    public final sj2 c;

    public iub(Context context) {
        super(context);
        this.a = false;
        this.b = new um(320L, this, j63.h);
        this.c = new sj2(-1);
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
            canvas2.translate(0.0f, pl.M(6.0f) * d);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (d > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = width - ((int) ((1.0f - d) * pl.M(6.0f)));
            sj2 sj2Var = this.c;
            sj2Var.setAlpha((int) (d * 255.0f));
            sj2Var.setBounds(M - (sj2Var.getIntrinsicWidth() / 2), height - (sj2Var.getIntrinsicWidth() / 2), (sj2Var.getIntrinsicWidth() / 2) + M, (sj2Var.getIntrinsicHeight() / 2) + height);
            sj2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
