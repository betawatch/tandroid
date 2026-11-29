// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u5c extends Drawable {
    public final q49 a;
    public int b;
    public final TextPaint c;

    public u5c(TextPaint textPaint) {
        ko koVar = new ko(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        q49 q49Var = new q49(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = q49Var;
        q49Var.setCallback(koVar);
        q49Var.F(1);
        q49Var.H((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        q49Var.E(true);
        q49Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        q49 q49Var = this.a;
        if (color != i) {
            q49Var.a0 = true;
            q49Var.L(color, "Comp 1");
            q49Var.j();
            q49Var.E(true);
            q49Var.Q(0L);
            this.b = color;
        }
        q49Var.draw(canvas);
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
