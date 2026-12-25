// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class imc extends Drawable {
    public final vi9 a;
    public int b;
    public final TextPaint c;

    public imc(TextPaint textPaint) {
        lp lpVar = new lp(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        vi9 vi9Var = new vi9(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = vi9Var;
        vi9Var.setCallback(lpVar);
        vi9Var.G(1);
        vi9Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        vi9Var.F(true);
        vi9Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        vi9 vi9Var = this.a;
        if (color != i) {
            vi9Var.d0 = true;
            vi9Var.M(color, "Comp 1");
            vi9Var.j();
            vi9Var.F(true);
            vi9Var.R(0L);
            this.b = color;
        }
        vi9Var.draw(canvas);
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
