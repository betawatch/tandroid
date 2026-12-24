// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.HashSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ae extends Drawable implements h0c {
    public final fd9 a;
    public final GradientDrawable b;
    public final int c;
    public final int d;
    public final k0c e;

    public ae(fd9 fd9Var, int i, int i2, int i3, k0c k0cVar) {
        this.a = fd9Var;
        this.c = i2;
        this.d = i3;
        this.e = k0cVar;
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.b = gradientDrawable;
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(bm.M(128.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int width = this.a.getWidth();
        int i = this.c;
        GradientDrawable gradientDrawable = this.b;
        gradientDrawable.setBounds((int) ((width - i) / 2.0f), (int) ((r0.getHeight() - i) / 2.0f), (int) ((r0.getWidth() + i) / 2.0f), (int) ((r0.getHeight() + i) / 2.0f));
        gradientDrawable.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.b.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }

    @Override // h0c
    public final void updateColors() {
        int i = this.d;
        if (i >= 0) {
            this.b.setColor(p0c.u0(i, this.e));
            invalidateSelf();
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
