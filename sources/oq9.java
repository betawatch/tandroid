// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class oq9 extends Drawable {
    public final Context a;
    public final Drawable b;
    public Drawable c;
    public int d;
    public int e;
    public Drawable f;
    public boolean g;

    public oq9(Context context, int i) {
        Drawable e = h50.e(context, i);
        this.d = yle.X5;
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
        drawable.setBounds(oq1.z(2, centerX, drawable), oq1.y(2, centerY, drawable), oq1.w(2, centerX, drawable), oq1.j(2, centerY, drawable));
        drawable.draw(canvas);
        if (this.g) {
            int M = nm.M(9.0f) + centerX;
            int M2 = nm.M(9.0f) + centerY;
            int v0 = yle.v0(null, this.d, false);
            Drawable drawable2 = this.c;
            Context context = this.a;
            if (drawable2 == null) {
                Drawable e = h50.e(context, R.drawable.star_premium_cutout);
                this.c = e;
                this.e = v0;
                e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            if (v0 != this.e) {
                Drawable drawable3 = this.c;
                this.e = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            if (this.f == null) {
                this.f = h50.e(context, R.drawable.star_premium);
            }
            this.c.setBounds(M - nm.M(9.0f), M2 - nm.M(9.0f), nm.M(9.0f) + M, nm.M(9.0f) + M2);
            this.c.draw(canvas);
            this.f.setBounds(M - nm.M(9.0f), M2 - nm.M(9.0f), nm.M(9.0f) + M, nm.M(9.0f) + M2);
            this.f.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(nm.M(38.0f), this.b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(nm.M(38.0f), this.b.getIntrinsicWidth());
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
