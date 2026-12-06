// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lac extends Drawable {
    public final d99 a;
    public int b;
    public final TextPaint c;

    public lac(TextPaint textPaint) {
        bo boVar = new bo(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        d99 d99Var = new d99(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = d99Var;
        d99Var.setCallback(boVar);
        d99Var.G(1);
        d99Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        d99Var.F(true);
        d99Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        d99 d99Var = this.a;
        if (color != i) {
            d99Var.a0 = true;
            d99Var.M(color, "Comp 1");
            d99Var.j();
            d99Var.F(true);
            d99Var.R(0L);
            this.b = color;
        }
        d99Var.draw(canvas);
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
