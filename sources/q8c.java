// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q8c extends Drawable {
    public final k79 a;
    public int b;
    public final TextPaint c;

    public q8c(TextPaint textPaint) {
        vn vnVar = new vn(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        k79 k79Var = new k79(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = k79Var;
        k79Var.setCallback(vnVar);
        k79Var.G(1);
        k79Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        k79Var.F(true);
        k79Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        k79 k79Var = this.a;
        if (color != i) {
            k79Var.a0 = true;
            k79Var.M(color, "Comp 1");
            k79Var.j();
            k79Var.F(true);
            k79Var.R(0L);
            this.b = color;
        }
        k79Var.draw(canvas);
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
