// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class os0 extends Drawable implements zz {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public final Drawable f;
    public int h;

    public os0(Context context, k2d k2dVar, k2d k2dVar2) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        Paint paint2 = new Paint(1);
        this.c = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.d = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.e = imageReceiver2;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(-1);
        Drawable mutate = context.getResources().getDrawable(R.drawable.filled_location).mutate();
        this.f = mutate;
        int v0 = yle.v0(null, yle.F5, false);
        this.h = v0;
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p(k2dVar);
        imageReceiver.S(k2dVar, sd0Var, null);
        imageReceiver.o0(nm.M(25.0f));
        sd0 sd0Var2 = new sd0((ule) null);
        sd0Var2.p(k2dVar2);
        imageReceiver2.S(k2dVar2, sd0Var2, null);
        imageReceiver2.o0(nm.M(25.0f));
    }

    @Override // zz
    public final void a(lc9 lc9Var) {
        this.e.n0(lc9Var);
        this.d.n0(lc9Var);
    }

    @Override // zz
    public final void b(ImageReceiver imageReceiver) {
        this.d.J();
        this.e.J();
    }

    @Override // zz
    public final void c(ImageReceiver imageReceiver) {
        this.d.H();
        this.e.H();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = yle.F5;
        int v0 = yle.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        float M = nm.M(136.0f) / 2.0f;
        float centerY = bounds.centerY() - nm.M(25.0f);
        float M2 = nm.M(50.0f);
        float M3 = nm.M(50.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.g0(bounds.centerX() - M, centerY, M2, M3);
        imageReceiver.g(canvas);
        float centerX = (bounds.centerX() - M) + nm.M(41.0f);
        float M4 = nm.M(16.0f) + bounds.centerY();
        canvas.drawCircle(centerX, M4, nm.M(14.0f), paint);
        canvas.drawCircle(centerX, M4, nm.M(12.0f), this.c);
        int v02 = yle.v0(null, i, false);
        int i2 = this.h;
        Drawable drawable = this.f;
        if (v02 != i2) {
            this.h = v02;
            drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        drawable.setBounds((int) (centerX - nm.M(9.0f)), (int) (M4 - nm.M(9.0f)), (int) (centerX + nm.M(9.0f)), (int) (M4 + nm.M(9.0f)));
        drawable.draw(canvas);
        float centerX2 = bounds.centerX() - nm.M(3.33f);
        float centerY2 = bounds.centerY() - nm.M(7.0f);
        float M5 = nm.M(3.33f) + bounds.centerX();
        float centerY3 = bounds.centerY();
        Paint paint2 = this.a;
        canvas.drawLine(centerX2, centerY2, M5, centerY3, paint2);
        canvas.drawLine(bounds.centerX() - nm.M(3.33f), nm.M(7.0f) + bounds.centerY(), nm.M(3.33f) + bounds.centerX(), bounds.centerY(), paint2);
        float centerY4 = bounds.centerY() - nm.M(25.0f);
        float M6 = nm.M(50.0f);
        float M7 = nm.M(50.0f);
        ImageReceiver imageReceiver2 = this.e;
        imageReceiver2.g0((bounds.centerX() + M) - nm.M(50.0f), centerY4, M6, M7);
        imageReceiver2.g(canvas);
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
