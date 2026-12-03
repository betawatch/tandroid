// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sd6 extends View {
    public final Drawable a;
    public final Paint b;
    public final Paint c;
    public final tm d;
    public boolean e;

    public sd6(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = new tm(this, 0L, 320L, j63.h);
        d5f.a(this);
        this.a = context.getResources().getDrawable(R.drawable.media_live_on).mutate();
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setColor(-65536);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setStyle(style);
        paint.setColor(-1);
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        if (!z2) {
            this.d.a(z);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.d.d(!this.e);
        int width = getWidth();
        Drawable drawable = this.a;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + getWidth()) / 2, (drawable.getIntrinsicHeight() + getHeight()) / 2);
        Rect bounds = drawable.getBounds();
        float width2 = (bounds.width() * 0.325f) + bounds.left;
        float height = (bounds.height() * 0.152f) + bounds.top;
        float height2 = bounds.bottom - (bounds.height() * 0.152f);
        float width3 = bounds.right - (bounds.width() * 0.101f);
        if (d > 0.0f) {
            float M = ol.M(4.0f);
            Paint paint = this.c;
            paint.setStrokeWidth(M);
            canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, ds7.d4, 31);
            drawable.draw(canvas);
            if (this.e) {
                canvas.drawLine(width3 - ol.M(4.0f), height2 - ol.M(4.0f), ol.S1(width3 - ol.M(4.0f), ol.M(4.0f) + width2, d), ol.S1(height2 - ol.M(4.0f), ol.M(4.0f) + height, d), paint);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(width2 + ol.M(4.0f), height + ol.M(4.0f), ol.S1(ol.M(4.0f) + width2, width3 - ol.M(4.0f), d), ol.S1(ol.M(4.0f) + height, height2 - ol.M(4.0f), d), paint);
            }
            canvas2.restore();
        } else {
            canvas2 = canvas;
            drawable.draw(canvas2);
        }
        if (d > 0.0f) {
            float M2 = ol.M(2.0f);
            Paint paint2 = this.b;
            paint2.setStrokeWidth(M2);
            if (!this.e) {
                canvas.drawLine(width2, height, ol.S1(width2, width3, d), ol.S1(height, height2, d), paint2);
            } else {
                canvas2.drawLine(width3, height2, ol.S1(width3, width2, d), ol.S1(height2, height, d), paint2);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(45.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(45.0f), TLObject.FLAG_30));
    }
}
