// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class npb extends TextView {
    public boolean a;
    public final lm b;
    public final li2 c;

    public npb(Context context) {
        super(context);
        this.a = false;
        this.b = new lm(320L, this, t43.h);
        this.c = new li2(-1);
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
            li2 li2Var = this.c;
            li2Var.setAlpha((int) (d * 255.0f));
            li2Var.setBounds(M - (li2Var.getIntrinsicWidth() / 2), height - (li2Var.getIntrinsicWidth() / 2), (li2Var.getIntrinsicWidth() / 2) + M, (li2Var.getIntrinsicHeight() / 2) + height);
            li2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
