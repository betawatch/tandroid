// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class syb extends View implements pm4 {
    public final Drawable a;
    public final int b;
    public Bitmap c;
    public final Paint d;
    public final Paint e;
    public float f;
    public final lm h;
    private final Path n;

    public syb(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(3);
        this.e = paint2;
        this.h = new lm(this, 0L, 350L, q53.h);
        this.n = new Path();
        this.a = activity.getResources().getDrawable(R.drawable.media_dual_camera2_shadow).mutate();
        this.b = R.drawable.media_dual_camera2;
        paint.setColor(-1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.c == null) {
            this.c = BitmapFactory.decodeResource(getResources(), this.b);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            bitmap.recycle();
            this.c = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.h.e(false, this.f);
        Drawable drawable = this.a;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Rect rect = gl.Q;
        rect.set((getWidth() - intrinsicWidth) / 2, (getHeight() - intrinsicHeight) / 2, (getWidth() + intrinsicWidth) / 2, (getHeight() + intrinsicHeight) / 2);
        if (e <= 0.0f) {
            drawable.setBounds(rect);
            drawable.draw(canvas);
        } else if (e < 1.0f) {
            canvas.save();
            this.n.rewind();
            this.n.addCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(16.0f) * e, Path.Direction.CW);
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
            drawable.setBounds(rect);
            drawable.draw(canvas);
            canvas.restore();
        }
        if (e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), nr7.d4, 31);
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(16.0f) * e, this.d);
            canvas.save();
            Bitmap bitmap = this.c;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, (Rect) null, rect, this.e);
            }
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // pm4
    public void setInvert(float f) {
        this.a.setColorFilter(new PorterDuffColorFilter(yn2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.d.setColor(yn2.f(f, -1, -16777216));
    }

    public void setValue(boolean z) {
        this.f = z ? 1.0f : 0.0f;
        invalidate();
    }
}
