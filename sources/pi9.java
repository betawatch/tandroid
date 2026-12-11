// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pi9 extends Drawable {
    public final ql3 e;
    public final ql3 f;
    public float h;
    public float i;
    public final Rect a = new Rect();
    public final r63 b = nv3.b;
    public final int c = am.M(24.0f);
    public final int d = am.M(24.0f);
    public long g = -1;

    public pi9() {
        ql3 ql3Var = new ql3((byte) 2);
        this.e = ql3Var;
        ql3Var.b.setColor(-2130706433);
        ql3 ql3Var2 = new ql3((byte) 2);
        this.f = ql3Var2;
        ql3Var2.b.setColor(-2130706433);
    }

    public final void a(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        int M = (int) (am.M(2.0f) * this.h);
        Rect rect = this.a;
        rect.left = M;
        int M2 = bounds.bottom - ((int) (am.M(6.0f) * this.i));
        rect.bottom = M2;
        rect.right = bounds.right - rect.left;
        rect.top = M2 - ((int) (am.M(4.0f) * this.i));
        ql3 ql3Var = this.f;
        ql3Var.setBounds(rect);
        ql3Var.draw(canvas);
        int M3 = am.M(12.0f);
        rect.right = M3;
        rect.left = M3;
        int M4 = am.M(8.0f);
        rect.bottom = M4;
        rect.top = M4;
        rect.inset(-am.M(am.X1(interpolation, 10, 11)), -am.M(am.X1(interpolation, 2, 3)));
        ql3 ql3Var2 = this.e;
        ql3Var2.setBounds(rect);
        ql3Var2.setAlpha(am.X1(interpolation, 128, ru7.d4));
        ql3Var2.draw(canvas);
    }

    public final void b(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        int M = (int) (am.M(2.0f) * this.h);
        Rect rect = this.a;
        rect.left = M;
        int M2 = bounds.bottom - ((int) (am.M(6.0f) * this.i));
        rect.bottom = M2;
        rect.right = bounds.right - rect.left;
        rect.top = M2 - ((int) (am.M(4.0f) * this.i));
        rect.offset(0, am.M(am.X1(interpolation, 0, -8)));
        ql3 ql3Var = this.f;
        ql3Var.setBounds(rect);
        ql3Var.draw(canvas);
        rect.left = (int) (am.O(am.X1(interpolation, 1, 2)) * this.h);
        int O = (int) (am.O(am.X1(interpolation, 5, 6)) * this.i);
        rect.top = O;
        rect.right = bounds.right - rect.left;
        rect.bottom = O + ((int) (am.O(am.X1(interpolation, 6, 4)) * this.i));
        rect.offset(0, am.M(am.X1(interpolation, 0, 8)));
        ql3 ql3Var2 = this.e;
        ql3Var2.setBounds(rect);
        ql3Var2.setAlpha(ru7.d4);
        ql3Var2.draw(canvas);
    }

    public final void c(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        int M = (int) (am.M(2.0f) * this.h);
        Rect rect = this.a;
        rect.left = M;
        int M2 = bounds.bottom - ((int) (am.M(6.0f) * this.i));
        rect.bottom = M2;
        rect.right = bounds.right - rect.left;
        rect.top = M2 - ((int) (am.M(4.0f) * this.i));
        rect.offset(0, am.M(-8.0f));
        ql3 ql3Var = this.f;
        ql3Var.setBounds(rect);
        ql3Var.draw(canvas);
        rect.left = (int) (am.O(2.0f) * this.h);
        int O = (int) (am.O(6.0f) * this.i);
        rect.top = O;
        rect.right = bounds.right - rect.left;
        rect.bottom = O + ((int) (am.O(4.0f) * this.i));
        rect.offset(0, am.M(8.0f));
        ql3 ql3Var2 = this.e;
        ql3Var2.setBounds(rect);
        ql3Var2.setAlpha(am.X1(interpolation, ru7.d4, 128));
        ql3Var2.draw(canvas);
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
