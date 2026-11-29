// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class to4 extends Drawable {
    public final Drawable a;
    private final Path b;
    public boolean c = true;
    public final Paint d;
    public final Paint e;

    public to4(Context context, int i, int i2) {
        this.a = context.getResources().getDrawable(i);
        if (i2 < 0) {
            this.b = null;
            this.d = null;
            this.e = null;
            return;
        }
        this.b = new Path();
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setPathEffect(new CornerPathEffect(hm.L(1.0f)));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        Paint paint2 = new Paint(1);
        this.e = paint2;
        paint2.setStyle(Paint.Style.FILL);
        int[] iArr = brb.r8;
        paint2.setColor(brb.w0(null, iArr[i2 % iArr.length], false));
        paint2.setPathEffect(new CornerPathEffect(hm.L(1.0f)));
    }

    public final int a(float f) {
        return hm.U1(f, getBounds().left, getBounds().right);
    }

    public final int b(float f) {
        return hm.U1(f, getBounds().top, getBounds().bottom);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Path path = this.b;
        Drawable drawable = this.a;
        if (path == null) {
            drawable.setBounds(getBounds());
            drawable.draw(canvas);
            return;
        }
        canvas.saveLayerAlpha(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, op7.d4);
        drawable.setBounds(getBounds());
        drawable.draw(canvas);
        boolean z = this.c;
        Paint paint = this.d;
        if (z) {
            this.b.rewind();
            this.b.moveTo(a(0.4871f), b(0.6025f));
            this.b.lineTo(a(0.8974f), b(0.6025f));
            this.b.lineTo(a(1.0f), b(0.7564f));
            this.b.lineTo(a(0.8974f), b(0.9102f));
            this.b.lineTo(a(0.4871f), b(0.9102f));
            this.b.close();
            this.c = false;
            paint.setStrokeWidth(hm.L(3.0f));
        }
        canvas.drawPath(this.b, paint);
        canvas.drawPath(this.b, this.e);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.c = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
