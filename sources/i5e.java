// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i5e extends Drawable {
    public final qi9 a;
    public int b;
    public final TextPaint c;

    public i5e(TextPaint textPaint) {
        jp jpVar = new jp(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        qi9 qi9Var = new qi9(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = qi9Var;
        qi9Var.setCallback(jpVar);
        qi9Var.G(1);
        qi9Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        qi9Var.F(true);
        qi9Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        qi9 qi9Var = this.a;
        if (color != i) {
            qi9Var.d0 = true;
            qi9Var.M(color, "Comp 1");
            qi9Var.j();
            qi9Var.F(true);
            qi9Var.R(0L);
            this.b = color;
        }
        qi9Var.draw(canvas);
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
