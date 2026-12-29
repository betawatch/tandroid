// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rva extends View {
    public final ImageReceiver a;
    public final sd0 b;
    public final Paint c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public rva(Context context) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        this.b = new sd0((ule) null);
        Paint paint = new Paint(1);
        this.c = paint;
        imageReceiver.o0(nm.M(28.0f));
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            invalidate();
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f).setDuration(200L);
        duration.setInterpolator(i63.f);
        duration.addUpdateListener(new f8a(this, (byte) 14));
        duration.addListener(new by8((Object) this, (byte) 29));
        duration.start();
        this.f = duration;
    }

    @Override // android.view.View
    public final boolean isSelected() {
        return this.d == 1.0f;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        float f = (this.d * 0.1f) + 0.9f;
        canvas.scale(f, f);
        int v0 = yle.v0(null, yle.g5, false);
        Paint paint = this.c;
        paint.setColor(v0);
        paint.setAlpha((int) (Color.alpha(paint.getColor()) * this.d));
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = nm.P;
        rectF.set(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
        canvas.drawArc(rectF, -90.0f, this.d * 360.0f, false, paint);
        canvas.restore();
        if (this.e) {
            return;
        }
        float strokeWidth2 = paint.getStrokeWidth() * 2.5f * this.d;
        float f2 = 2.0f * strokeWidth2;
        float width = getWidth() - f2;
        float height = getHeight() - f2;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(strokeWidth2, strokeWidth2, width, height);
        imageReceiver.g(canvas);
    }

    public void setAvatar(TLObject tLObject) {
        sd0 sd0Var = this.b;
        sd0Var.n(tLObject);
        this.a.S(tLObject, sd0Var, null);
    }

    public void setHideAvatar(boolean z) {
        this.e = z;
        invalidate();
    }
}
