// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r6c extends Drawable {
    public final p59 a;
    public int b;
    public final TextPaint c;

    public r6c(TextPaint textPaint) {
        jn jnVar = new jn(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        p59 p59Var = new p59(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = p59Var;
        p59Var.setCallback(jnVar);
        p59Var.F(1);
        p59Var.H((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        p59Var.E(true);
        p59Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        p59 p59Var = this.a;
        if (color != i) {
            p59Var.a0 = true;
            p59Var.L(color, "Comp 1");
            p59Var.j();
            p59Var.E(true);
            p59Var.Q(0L);
            this.b = color;
        }
        p59Var.draw(canvas);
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
