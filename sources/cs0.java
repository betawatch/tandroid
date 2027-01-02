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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cs0 extends Drawable implements uz {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public final Drawable f;
    public int h;

    public cs0(Context context, w8d w8dVar, w8d w8dVar2) {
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
        paint.setStrokeWidth(pm.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(-1);
        Drawable mutate = context.getResources().getDrawable(R.drawable.filled_location).mutate();
        this.f = mutate;
        int v0 = eve.v0(null, eve.F5, false);
        this.h = v0;
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        md0 md0Var = new md0((ave) null);
        md0Var.p(w8dVar);
        imageReceiver.S(w8dVar, md0Var, null);
        imageReceiver.o0(pm.M(25.0f));
        md0 md0Var2 = new md0((ave) null);
        md0Var2.p(w8dVar2);
        imageReceiver2.S(w8dVar2, md0Var2, null);
        imageReceiver2.o0(pm.M(25.0f));
    }

    @Override // uz
    public final void a(p39 p39Var) {
        this.e.n0(p39Var);
        this.d.n0(p39Var);
    }

    @Override // uz
    public final void b(ImageReceiver imageReceiver) {
        this.d.J();
        this.e.J();
    }

    @Override // uz
    public final void c(ImageReceiver imageReceiver) {
        this.d.H();
        this.e.H();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = eve.F5;
        int v0 = eve.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        float M = pm.M(136.0f) / 2.0f;
        float centerY = bounds.centerY() - pm.M(25.0f);
        float M2 = pm.M(50.0f);
        float M3 = pm.M(50.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.g0(bounds.centerX() - M, centerY, M2, M3);
        imageReceiver.g(canvas);
        float centerX = (bounds.centerX() - M) + pm.M(41.0f);
        float M4 = pm.M(16.0f) + bounds.centerY();
        canvas.drawCircle(centerX, M4, pm.M(14.0f), paint);
        canvas.drawCircle(centerX, M4, pm.M(12.0f), this.c);
        int v02 = eve.v0(null, i, false);
        int i2 = this.h;
        Drawable drawable = this.f;
        if (v02 != i2) {
            this.h = v02;
            drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        drawable.setBounds((int) (centerX - pm.M(9.0f)), (int) (M4 - pm.M(9.0f)), (int) (centerX + pm.M(9.0f)), (int) (M4 + pm.M(9.0f)));
        drawable.draw(canvas);
        float centerX2 = bounds.centerX() - pm.M(3.33f);
        float centerY2 = bounds.centerY() - pm.M(7.0f);
        float M5 = pm.M(3.33f) + bounds.centerX();
        float centerY3 = bounds.centerY();
        Paint paint2 = this.a;
        canvas.drawLine(centerX2, centerY2, M5, centerY3, paint2);
        canvas.drawLine(bounds.centerX() - pm.M(3.33f), pm.M(7.0f) + bounds.centerY(), pm.M(3.33f) + bounds.centerX(), bounds.centerY(), paint2);
        float centerY4 = bounds.centerY() - pm.M(25.0f);
        float M6 = pm.M(50.0f);
        float M7 = pm.M(50.0f);
        ImageReceiver imageReceiver2 = this.e;
        imageReceiver2.g0((bounds.centerX() + M) - pm.M(50.0f), centerY4, M6, M7);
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
