// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fac extends Drawable {
    public final u89 a;
    public int b;
    public final TextPaint c;

    public fac(TextPaint textPaint) {
        wn wnVar = new wn(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        u89 u89Var = new u89(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = u89Var;
        u89Var.setCallback(wnVar);
        u89Var.G(1);
        u89Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        u89Var.F(true);
        u89Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        u89 u89Var = this.a;
        if (color != i) {
            u89Var.a0 = true;
            u89Var.M(color, "Comp 1");
            u89Var.j();
            u89Var.F(true);
            u89Var.R(0L);
            this.b = color;
        }
        u89Var.draw(canvas);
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
