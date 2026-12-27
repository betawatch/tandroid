// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r23 extends Drawable {
    public final /* synthetic */ byte a = 0;
    public final TextPaint b;
    public String c;
    public final RectF d;
    public float e;
    public final Paint f;
    public final Object g;

    public r23(z7a z7aVar) {
        this.g = z7aVar;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Paint(1);
        String M0 = oo6.M0(2131742919, null);
        this.c = M0;
        this.d = new RectF();
        textPaint.setTextSize(an.M(11.0f));
        textPaint.setTypeface(an.o());
        textPaint.setColor(-1);
        this.e = textPaint.measureText(M0);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        TextPaint textPaint = this.b;
        Object obj = this.g;
        Paint paint = this.f;
        RectF rectF = this.d;
        switch (b) {
            case 0:
                Rect bounds = getBounds();
                rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), (TextPaint) paint);
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(an.M(2.0f) + bounds.left, an.M(1.0f) + bounds.top, drawable.getIntrinsicWidth() + an.M(2.0f) + bounds.left, drawable.getIntrinsicHeight() + an.M(1.0f) + getBounds().top);
                drawable.draw(canvas);
                String str = this.c;
                if (str != null) {
                    canvas.drawText(str, an.M(16.5f) + bounds.left, an.M(13.0f) + bounds.top, textPaint);
                    break;
                }
                break;
            default:
                Rect bounds2 = getBounds();
                float M = an.M(6.0f) + bounds2.left;
                float f = bounds2.top;
                int M2 = an.M(6.0f) + bounds2.left;
                float f2 = this.e;
                rectF.set(M, f, dd9.v(16.0f, (int) Math.ceil(f2), M2), bounds2.bottom);
                z7a z7aVar = (z7a) obj;
                paint.setColor(fr2.f(z7aVar.A0, -12761513, -1163700));
                canvas.drawRoundRect(rectF, an.M(9.0f), an.M(9.0f), paint);
                Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                canvas.drawText(this.c, rectF.centerX() - (f2 / 2.0f), rw2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rectF.centerY()), textPaint);
                if (z7aVar.z0) {
                    paint.setColor(-1163700);
                    canvas.drawCircle(rectF.right + an.M(10.0f), rectF.centerY(), an.M(4.0f), paint);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.a) {
        }
        return an.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return (int) (an.M(23.0f) + this.e);
            default:
                return dd9.v(16.0f, (int) Math.ceil(this.e), an.M(6.0f)) + (((z7a) this.g).z0 ? an.M(14.0f) : 0);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.a) {
            case 0:
                return -1;
            default:
                return -3;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        byte b = this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    private final void d(ColorFilter colorFilter) {
    }

    public r23(Context context) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.f = textPaint2;
        this.d = new RectF();
        textPaint.setColor(-1);
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.M(12.0f));
        textPaint2.setColor(-6915073);
        this.g = context.getDrawable(R.drawable.mini_boost_badge);
    }
}
