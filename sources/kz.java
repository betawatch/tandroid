// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kz extends View {
    public final ImageReceiver a;
    public final Drawable b;
    public final Paint c;
    public final Paint d;

    public kz(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.setAlpha(0.0f);
        imageReceiver.k1 = new l0(this, (byte) 23);
        this.b = context.getDrawable(R.drawable.input_attach).mutate().getConstantState().newDrawable();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(3.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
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
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), nm.M(10.0f) + getHeight());
        canvas.drawRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), this.d);
        float M = nm.M(42.0f);
        float M2 = nm.M(42.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0((getWidth() / 2.0f) - nm.M(66.0f), (getHeight() / 2.0f) - (nm.M(42.0f) / 2.0f), M, M2);
        imageReceiver.g(canvas);
        Paint paint = this.c;
        canvas.drawLine((getWidth() / 2.0f) - nm.M(8.0f), getHeight() / 2.0f, (getWidth() / 2.0f) + nm.M(8.0f), getHeight() / 2.0f, paint);
        canvas.drawLine(getWidth() / 2.0f, (getHeight() / 2.0f) - nm.M(8.0f), getWidth() / 2.0f, nm.M(8.0f) + (getHeight() / 2.0f), paint);
        int M3 = nm.M(24.0f) + (getWidth() / 2);
        int height = (getHeight() / 2) - (nm.M(42.0f) / 2);
        int M4 = nm.M(66.0f) + (getWidth() / 2);
        int M5 = (nm.M(42.0f) / 2) + (getHeight() / 2);
        Drawable drawable = this.b;
        drawable.setBounds(M3, height, M4, M5);
        drawable.draw(canvas);
    }

    public void setAttachBot(wrb wrbVar) {
        yrb m0 = zz6.m0(wrbVar);
        if (m0 != null) {
            this.a.b0(au5.b(m0.icon), "42_42", bt3.f(m0.icon, yle.k5, 1.0f, null), "svg", wrbVar, 0);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.d.setColor(i);
    }

    public void setColor(int i) {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.b.setColorFilter(i, mode);
        this.c.setColor(i);
        this.a.r1 = new PorterDuffColorFilter(i, mode);
    }
}
