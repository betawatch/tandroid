// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class nja extends Drawable {
    public long a = 0;
    public final float[] b = {0.0f, -0.5f};
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final byte f;

    /* JADX WARN: Multi-variable type inference failed */
    public nja(Context context, int i) {
        this.f = i;
        if (i == 4) {
            this.c = m00.e(context, R.drawable.filled_extend_location);
            this.d = m00.e(context, R.drawable.smallanimationpinleft);
            this.e = m00.e(context, R.drawable.smallanimationpinright);
        } else if (i == 5) {
            this.c = m00.e(context, R.drawable.filled_stop_location);
            this.d = m00.e(context, R.drawable.smallanimationpinleft);
            this.e = m00.e(context, R.drawable.smallanimationpinright);
        } else if (i == 1) {
            this.c = m00.e(context, R.drawable.smallanimationpin);
            this.d = m00.e(context, R.drawable.smallanimationpinleft);
            this.e = m00.e(context, R.drawable.smallanimationpinright);
        } else {
            this.c = m00.e(context, R.drawable.animationpin);
            this.d = m00.e(context, R.drawable.animationpinleft);
            this.e = m00.e(context, R.drawable.animationpinright);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x016f  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        float[] fArr;
        int M;
        int M2;
        int M3;
        int M4;
        int A;
        int i;
        int i2;
        int M5;
        Drawable drawable = this.c;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        byte b = 3;
        byte b2 = 5;
        byte b3 = 1;
        byte b4 = 2;
        byte b5 = this.f;
        byte b6 = 4;
        int M6 = (b5 == 4 || b5 == 5) ? gl.M(24.0f) : b5 == 3 ? gl.M(44.0f) : b5 == 2 ? gl.M(32.0f) : b5 == 1 ? gl.M(30.0f) : gl.M(120.0f);
        int intrinsicHeight2 = ((getIntrinsicHeight() - M6) / 2) + getBounds().top;
        int intrinsicWidth2 = ((getIntrinsicWidth() - M6) / 2) + getBounds().left;
        int i3 = intrinsicWidth + intrinsicWidth2;
        drawable.setBounds(intrinsicWidth2, intrinsicHeight2, i3, intrinsicHeight2 + intrinsicHeight);
        drawable.draw(canvas);
        int i4 = 0;
        while (true) {
            fArr = this.b;
            if (i4 >= b4) {
                break;
            }
            float f = fArr[i4];
            if (f >= 0.0f) {
                float f2 = (f * 0.5f) + 0.5f;
                if (b5 == b6 || b5 == b2) {
                    M = gl.M(2.5f * f2);
                    M2 = gl.M(f2 * 6.5f);
                    int M7 = gl.M(fArr[i4] * 6.0f);
                    M3 = (gl.M(3.0f) + intrinsicWidth2) - M7;
                    M4 = ((intrinsicHeight / 2) + intrinsicHeight2) - gl.M(2.0f);
                    A = m00.A(3.0f, i3, M7);
                } else {
                    if (b5 == b) {
                        M5 = gl.M(5.0f * f2);
                        M2 = gl.M(f2 * 18.0f);
                        int M8 = gl.M(fArr[i4] * 15.0f);
                        M3 = (gl.M(2.0f) + intrinsicWidth2) - M8;
                        M4 = ((intrinsicHeight / 2) + intrinsicHeight2) - gl.M(7.0f);
                        i2 = m00.A(2.0f, i3, M8);
                    } else if (b5 == b4) {
                        M5 = gl.M(5.0f * f2);
                        M2 = gl.M(f2 * 18.0f);
                        int M9 = gl.M(fArr[i4] * 15.0f);
                        M3 = (gl.M(2.0f) + intrinsicWidth2) - M9;
                        M4 = (intrinsicHeight / 2) + intrinsicHeight2;
                        i2 = m00.A(2.0f, i3, M9);
                    } else if (b5 == b3) {
                        M = gl.M(2.5f * f2);
                        M2 = gl.M(f2 * 6.5f);
                        int M10 = gl.M(fArr[i4] * 6.0f);
                        M3 = (gl.M(7.0f) + intrinsicWidth2) - M10;
                        M4 = (intrinsicHeight / 2) + intrinsicHeight2;
                        A = m00.A(7.0f, i3, M10);
                    } else {
                        M5 = gl.M(5.0f * f2);
                        M2 = gl.M(f2 * 18.0f);
                        int M11 = gl.M(fArr[i4] * 15.0f);
                        M3 = (gl.M(42.0f) + intrinsicWidth2) - M11;
                        M4 = ((intrinsicHeight / 2) + intrinsicHeight2) - gl.M(7.0f);
                        i2 = m00.A(42.0f, i3, M11);
                    }
                    i = M5;
                    float f3 = fArr[i4];
                    int y = (int) ((f3 >= 0.5f ? f3 / 0.5f : nf4.y(f3, 0.5f, 0.5f, 1.0f)) * 255.0f);
                    Drawable drawable2 = this.d;
                    drawable2.setAlpha(y);
                    int i5 = M4 - M2;
                    int i6 = M4 + M2;
                    drawable2.setBounds(M3 - i, i5, M3 + i, i6);
                    drawable2.draw(canvas);
                    Drawable drawable3 = this.e;
                    drawable3.setAlpha(y);
                    drawable3.setBounds(i2 - i, i5, i2 + i, i6);
                    drawable3.draw(canvas);
                }
                int i7 = A;
                i = M;
                i2 = i7;
                float f32 = fArr[i4];
                int y2 = (int) ((f32 >= 0.5f ? f32 / 0.5f : nf4.y(f32, 0.5f, 0.5f, 1.0f)) * 255.0f);
                Drawable drawable22 = this.d;
                drawable22.setAlpha(y2);
                int i52 = M4 - M2;
                int i62 = M4 + M2;
                drawable22.setBounds(M3 - i, i52, M3 + i, i62);
                drawable22.draw(canvas);
                Drawable drawable32 = this.e;
                drawable32.setAlpha(y2);
                drawable32.setBounds(i2 - i, i52, i2 + i, i62);
                drawable32.draw(canvas);
            }
            i4++;
            b = 3;
            b2 = 5;
            b3 = 1;
            b4 = 2;
            b6 = 4;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.a;
        this.a = currentTimeMillis;
        if (j > 16) {
            j = 16;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (fArr[i8] >= 1.0f) {
                fArr[i8] = 0.0f;
            }
            float f4 = (j / 1300.0f) + fArr[i8];
            fArr[i8] = f4;
            if (f4 > 1.0f) {
                fArr[i8] = 1.0f;
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        byte b = this.f;
        return (b == 4 || b == 5) ? gl.M(42.0f) : b == 3 ? gl.M(100.0f) : b == 2 ? gl.M(74.0f) : b == 1 ? gl.M(40.0f) : gl.M(180.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        byte b = this.f;
        return (b == 4 || b == 5) ? gl.M(42.0f) : b == 3 ? gl.M(100.0f) : b == 2 ? gl.M(74.0f) : b == 1 ? gl.M(40.0f) : gl.M(120.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.setColorFilter(colorFilter);
        this.d.setColorFilter(colorFilter);
        this.e.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }
}
