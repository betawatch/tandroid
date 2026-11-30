// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ke9 extends Drawable {
    public final vj3 e;
    public final vj3 f;
    public float h;
    public float i;
    public final Rect a = new Rect();
    public final v43 b = rt3.b;
    public final int c = hl.M(24.0f);
    public final int d = hl.M(24.0f);
    public long g = -1;

    public ke9() {
        vj3 vj3Var = new vj3((byte) 2);
        this.e = vj3Var;
        vj3Var.b.setColor(-2130706433);
        vj3 vj3Var2 = new vj3((byte) 2);
        this.f = vj3Var2;
        vj3Var2.b.setColor(-2130706433);
    }

    public final void a(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        int M = (int) (hl.M(2.0f) * this.h);
        Rect rect = this.a;
        rect.left = M;
        int M2 = bounds.bottom - ((int) (hl.M(6.0f) * this.i));
        rect.bottom = M2;
        rect.right = bounds.right - rect.left;
        rect.top = M2 - ((int) (hl.M(4.0f) * this.i));
        vj3 vj3Var = this.f;
        vj3Var.setBounds(rect);
        vj3Var.draw(canvas);
        int M3 = hl.M(12.0f);
        rect.right = M3;
        rect.left = M3;
        int M4 = hl.M(8.0f);
        rect.bottom = M4;
        rect.top = M4;
        rect.inset(-hl.M(hl.V1(interpolation, 10, 11)), -hl.M(hl.V1(interpolation, 2, 3)));
        vj3 vj3Var2 = this.e;
        vj3Var2.setBounds(rect);
        vj3Var2.setAlpha(hl.V1(interpolation, 128, lq7.d4));
        vj3Var2.draw(canvas);
    }

    public final void b(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        int M = (int) (hl.M(2.0f) * this.h);
        Rect rect = this.a;
        rect.left = M;
        int M2 = bounds.bottom - ((int) (hl.M(6.0f) * this.i));
        rect.bottom = M2;
        rect.right = bounds.right - rect.left;
        rect.top = M2 - ((int) (hl.M(4.0f) * this.i));
        rect.offset(0, hl.M(hl.V1(interpolation, 0, -8)));
        vj3 vj3Var = this.f;
        vj3Var.setBounds(rect);
        vj3Var.draw(canvas);
        rect.left = (int) (hl.O(hl.V1(interpolation, 1, 2)) * this.h);
        int O = (int) (hl.O(hl.V1(interpolation, 5, 6)) * this.i);
        rect.top = O;
        rect.right = bounds.right - rect.left;
        rect.bottom = O + ((int) (hl.O(hl.V1(interpolation, 6, 4)) * this.i));
        rect.offset(0, hl.M(hl.V1(interpolation, 0, 8)));
        vj3 vj3Var2 = this.e;
        vj3Var2.setBounds(rect);
        vj3Var2.setAlpha(lq7.d4);
        vj3Var2.draw(canvas);
    }

    public final void c(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        int M = (int) (hl.M(2.0f) * this.h);
        Rect rect = this.a;
        rect.left = M;
        int M2 = bounds.bottom - ((int) (hl.M(6.0f) * this.i));
        rect.bottom = M2;
        rect.right = bounds.right - rect.left;
        rect.top = M2 - ((int) (hl.M(4.0f) * this.i));
        rect.offset(0, hl.M(-8.0f));
        vj3 vj3Var = this.f;
        vj3Var.setBounds(rect);
        vj3Var.draw(canvas);
        rect.left = (int) (hl.O(2.0f) * this.h);
        int O = (int) (hl.O(6.0f) * this.i);
        rect.top = O;
        rect.right = bounds.right - rect.left;
        rect.bottom = O + ((int) (hl.O(4.0f) * this.i));
        rect.offset(0, hl.M(8.0f));
        vj3 vj3Var2 = this.e;
        vj3Var2.setBounds(rect);
        vj3Var2.setAlpha(hl.V1(interpolation, lq7.d4, 128));
        vj3Var2.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.g <= 0) {
            a(canvas, 0.0f);
            return;
        }
        int currentTimeMillis = (int) (System.currentTimeMillis() - this.g);
        int i = currentTimeMillis - 300;
        if (i < 0) {
            a(canvas, 0.0f);
        } else if (i < 150) {
            a(canvas, i / 150.0f);
        } else {
            int i2 = currentTimeMillis - 750;
            if (i2 < 0) {
                a(canvas, 1.0f);
            } else if (i2 < 200) {
                b(canvas, i2 / 200.0f);
            } else {
                int i3 = currentTimeMillis - 1250;
                if (i3 < 0) {
                    b(canvas, 1.0f);
                } else if (i3 < 150) {
                    c(canvas, i3 / 150.0f);
                } else {
                    c(canvas, 1.0f);
                    if (currentTimeMillis - 1400 >= 100) {
                        this.g = System.currentTimeMillis();
                    }
                }
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.h = rect.width() / this.c;
        this.i = rect.height() / this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.e.setColorFilter(colorFilter);
        this.f.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }
}
