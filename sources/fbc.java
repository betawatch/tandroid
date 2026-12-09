// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fbc extends Drawable {
    public final ia9 a;
    public int b;
    public final TextPaint c;

    public fbc(TextPaint textPaint) {
        jo joVar = new jo(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        ia9 ia9Var = new ia9(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = ia9Var;
        ia9Var.setCallback(joVar);
        ia9Var.G(1);
        ia9Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        ia9Var.F(true);
        ia9Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        ia9 ia9Var = this.a;
        if (color != i) {
            ia9Var.a0 = true;
            ia9Var.M(color, "Comp 1");
            ia9Var.j();
            ia9Var.F(true);
            ia9Var.R(0L);
            this.b = color;
        }
        ia9Var.draw(canvas);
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
