// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class scc extends Drawable {
    public final ab9 a;
    public int b;
    public final TextPaint c;

    public scc(TextPaint textPaint) {
        ko koVar = new ko(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        ab9 ab9Var = new ab9(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = ab9Var;
        ab9Var.setCallback(koVar);
        ab9Var.G(1);
        ab9Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        ab9Var.F(true);
        ab9Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        ab9 ab9Var = this.a;
        if (color != i) {
            ab9Var.a0 = true;
            ab9Var.M(color, "Comp 1");
            ab9Var.j();
            ab9Var.F(true);
            ab9Var.R(0L);
            this.b = color;
        }
        ab9Var.draw(canvas);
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
