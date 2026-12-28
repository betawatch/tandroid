// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class um0 extends Drawable {
    public final /* synthetic */ byte a;
    public final Drawable b;
    public int c;
    public int d;

    public um0() {
        this.a = (byte) 1;
        this.d = yv7.d4;
        this.b = h50.e(a.b, R.drawable.settings_arrow);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Drawable drawable = this.b;
        switch (b) {
            case 0:
                drawable.draw(canvas);
                break;
            default:
                float exactCenterX = getBounds().exactCenterX();
                float exactCenterY = getBounds().exactCenterY();
                int v0 = aje.v0(null, aje.A6, false);
                int v02 = aje.v0(null, aje.X5, false);
                if (this.c != v02) {
                    this.c = v02;
                    drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
                }
                canvas.drawCircle(exactCenterX, exactCenterY, nm.M(7.6666665f), aje.k0(ro2.p(v02, this.d)));
                canvas.drawCircle(exactCenterX, exactCenterY, nm.M(6.6666665f), aje.k0(ro2.p(v0, this.d)));
                ru3.d(drawable, exactCenterX, exactCenterY, 17);
                canvas.translate(0.0f, nm.M(0.66f));
                canvas.save();
                canvas.rotate(90.0f, exactCenterX, exactCenterY);
                ru3.b(canvas, drawable, 0.8f);
                canvas.restore();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        switch (this.a) {
            case 0:
                return this.b.getAlpha();
            default:
                return this.d;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 1:
                return nm.M(13.333333f);
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 1:
                return nm.M(13.333333f);
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.a) {
            case 0:
                return this.b.getOpacity();
            default:
                return -3;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        switch (this.a) {
            case 0:
                super.onBoundsChange(rect);
                int width = rect.width();
                int i = this.c;
                int i2 = (width - i) / 2;
                int height = rect.height();
                int i3 = this.d;
                int i4 = (height - i3) / 2;
                this.b.setBounds(i2, i4, i + i2, i3 + i4);
                break;
            default:
                super.onBoundsChange(rect);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        byte b = this.a;
        Drawable drawable = this.b;
        switch (b) {
            case 0:
                drawable.setAlpha(i);
                break;
            default:
                this.d = i;
                drawable.setAlpha(i);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    public um0(int i, int i2, Drawable drawable) {
        this.a = (byte) 0;
        this.c = i;
        this.d = i2;
        this.b = drawable;
    }

    private final void a(ColorFilter colorFilter) {
    }

    private final void b(ColorFilter colorFilter) {
    }
}
