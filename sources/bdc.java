// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bdc extends Drawable {
    public final eb9 a;
    public int b;
    public final TextPaint c;

    public bdc(TextPaint textPaint) {
        ko koVar = new ko(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        eb9 eb9Var = new eb9(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = eb9Var;
        eb9Var.setCallback(koVar);
        eb9Var.G(1);
        eb9Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        eb9Var.F(true);
        eb9Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        eb9 eb9Var = this.a;
        if (color != i) {
            eb9Var.a0 = true;
            eb9Var.M(color, "Comp 1");
            eb9Var.j();
            eb9Var.F(true);
            eb9Var.R(0L);
            this.b = color;
        }
        eb9Var.draw(canvas);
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
