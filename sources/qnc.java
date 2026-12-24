// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qnc extends Drawable {
    public final vj9 a;
    public int b;
    public final TextPaint c;

    public qnc(TextPaint textPaint) {
        lp lpVar = new lp(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        vj9 vj9Var = new vj9(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = vj9Var;
        vj9Var.setCallback(lpVar);
        vj9Var.G(1);
        vj9Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        vj9Var.F(true);
        vj9Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        vj9 vj9Var = this.a;
        if (color != i) {
            vj9Var.d0 = true;
            vj9Var.M(color, "Comp 1");
            vj9Var.j();
            vj9Var.F(true);
            vj9Var.R(0L);
            this.b = color;
        }
        vj9Var.draw(canvas);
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
