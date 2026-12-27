// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u6e extends Drawable {
    public final qj9 a;
    public int b;
    public final TextPaint c;

    public u6e(TextPaint textPaint) {
        jp jpVar = new jp(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        qj9 qj9Var = new qj9(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = qj9Var;
        qj9Var.setCallback(jpVar);
        qj9Var.G(1);
        qj9Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        qj9Var.F(true);
        qj9Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        qj9 qj9Var = this.a;
        if (color != i) {
            qj9Var.d0 = true;
            qj9Var.M(color, "Comp 1");
            qj9Var.j();
            qj9Var.F(true);
            qj9Var.R(0L);
            this.b = color;
        }
        qj9Var.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
