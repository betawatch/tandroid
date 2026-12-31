// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j9f extends Drawable {
    public final a79 a;
    public int b;
    public final TextPaint c;

    public j9f(TextPaint textPaint) {
        yo yoVar = new yo(this, (byte) 13);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        a79 a79Var = new a79(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = a79Var;
        a79Var.setCallback(yoVar);
        a79Var.G(1);
        a79Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        a79Var.F(true);
        a79Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        a79 a79Var = this.a;
        if (color != i) {
            a79Var.d0 = true;
            a79Var.M(color, "Comp 1");
            a79Var.j();
            a79Var.F(true);
            a79Var.R(0L);
            this.b = color;
        }
        a79Var.draw(canvas);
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
