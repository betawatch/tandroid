// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class r8c extends Drawable {
    public final l79 a;
    public int b;
    public final TextPaint c;

    public r8c(TextPaint textPaint) {
        wn wnVar = new wn(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        l79 l79Var = new l79(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = l79Var;
        l79Var.setCallback(wnVar);
        l79Var.G(1);
        l79Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        l79Var.F(true);
        l79Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        l79 l79Var = this.a;
        if (color != i) {
            l79Var.a0 = true;
            l79Var.M(color, "Comp 1");
            l79Var.j();
            l79Var.F(true);
            l79Var.R(0L);
            this.b = color;
        }
        l79Var.draw(canvas);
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
