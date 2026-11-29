// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class he extends Drawable implements tqb {
    public final t49 a;
    public final GradientDrawable b;
    public final int c;
    public final int d;
    public final wqb e;

    public he(t49 t49Var, int i, int i2, int i3, wqb wqbVar) {
        this.a = t49Var;
        this.c = i2;
        this.d = i3;
        this.e = wqbVar;
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.b = gradientDrawable;
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(hm.L(128.0f));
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

    @Override // tqb
    public final void updateColors() {
        int i = this.d;
        if (i >= 0) {
            this.b.setColor(brb.v0(i, this.e));
            invalidateSelf();
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
