// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class io9 extends Drawable {
    public final Context a;
    public final Drawable b;
    public Drawable c;
    public int d;
    public int e;
    public Drawable f;
    public boolean g;

    public io9(Context context, int i) {
        Drawable e = j10.e(context, i);
        this.d = jwb.d6;
        this.g = true;
        this.a = context;
        this.b = e;
    }

    public final void a(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int centerX = bounds.centerX();
        int centerY = bounds.centerY();
        Drawable drawable = this.b;
        drawable.setBounds(kq1.A(2, centerX, drawable), kq1.z(2, centerY, drawable), kq1.x(2, centerX, drawable), kq1.k(2, centerY, drawable));
        drawable.draw(canvas);
        if (this.g) {
            int M = am.M(9.0f) + centerX;
            int M2 = am.M(9.0f) + centerY;
            int x0 = jwb.x0(null, this.d, false);
            Drawable drawable2 = this.c;
            Context context = this.a;
            if (drawable2 == null) {
                Drawable e = j10.e(context, R.drawable.star_premium_cutout);
                this.c = e;
                this.e = x0;
                e.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
            }
            if (x0 != this.e) {
                Drawable drawable3 = this.c;
                this.e = x0;
                drawable3.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
            }
            if (this.f == null) {
                this.f = j10.e(context, R.drawable.star_premium);
            }
            this.c.setBounds(M - am.M(9.0f), M2 - am.M(9.0f), am.M(9.0f) + M, am.M(9.0f) + M2);
            this.c.draw(canvas);
            this.f.setBounds(M - am.M(9.0f), M2 - am.M(9.0f), am.M(9.0f) + M, am.M(9.0f) + M2);
            this.f.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(am.M(38.0f), this.b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(am.M(38.0f), this.b.getIntrinsicWidth());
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
}
