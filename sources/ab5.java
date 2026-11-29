// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ab5 extends Drawable {
    public long b;
    public boolean d;
    public final View e;
    public final Paint a = new Paint(1);
    public float c = 1.0f;

    public ab5(View view) {
        this.e = view;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int L;
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        View view = this.e;
        if (view instanceof yoa) {
            L = hm.L(1.0f) + centerY;
            centerX -= hm.L(3.0f);
        } else {
            L = hm.L(2.0f) + centerY;
        }
        Paint paint = this.a;
        paint.setColor(-1147527);
        paint.setAlpha((int) (this.c * 255.0f));
        canvas.drawCircle(centerX, L, hm.L(4.0f), paint);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        if (j > 17) {
            j = 17;
        }
        this.b = elapsedRealtime;
        boolean z = this.d;
        if (!z) {
            float f = (j / 2000.0f) + this.c;
            this.c = f;
            if (f >= 1.0f) {
                this.c = 1.0f;
                this.d = true;
            }
        } else if (z) {
            float f2 = this.c - (j / 2000.0f);
            this.c = f2;
            if (f2 < 0.5f) {
                this.c = 0.5f;
                this.d = false;
            }
        }
        view.invalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return hm.L(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return hm.L(24.0f);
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
