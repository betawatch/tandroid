// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ddc extends Drawable {
    public final gb9 a;
    public int b;
    public final TextPaint c;

    public ddc(TextPaint textPaint) {
        ko koVar = new ko(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        gb9 gb9Var = new gb9(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = gb9Var;
        gb9Var.setCallback(koVar);
        gb9Var.G(1);
        gb9Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        gb9Var.F(true);
        gb9Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        gb9 gb9Var = this.a;
        if (color != i) {
            gb9Var.a0 = true;
            gb9Var.M(color, "Comp 1");
            gb9Var.j();
            gb9Var.F(true);
            gb9Var.R(0L);
            this.b = color;
        }
        gb9Var.draw(canvas);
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
