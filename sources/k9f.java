// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k9f extends Drawable {
    public final n39 a;
    public int b;
    public final TextPaint c;

    public k9f(TextPaint textPaint) {
        yo yoVar = new yo(this, (byte) 13);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        n39 n39Var = new n39(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = n39Var;
        n39Var.setCallback(yoVar);
        n39Var.G(1);
        n39Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        n39Var.F(true);
        n39Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        n39 n39Var = this.a;
        if (color != i) {
            n39Var.d0 = true;
            n39Var.M(color, "Comp 1");
            n39Var.j();
            n39Var.F(true);
            n39Var.R(0L);
            this.b = color;
        }
        n39Var.draw(canvas);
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
