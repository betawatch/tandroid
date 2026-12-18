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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class rs0 extends Drawable implements oz {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public final Drawable f;
    public int h;

    public rs0(Context context, TLRPC.User user, TLRPC.User user2) {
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
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(-1);
        Drawable mutate = context.getResources().getDrawable(R.drawable.filled_location).mutate();
        this.f = mutate;
        int v0 = j6c.v0(null, j6c.F5, false);
        this.h = v0;
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.q(user);
        imageReceiver.T(user, ld0Var, null);
        imageReceiver.p0(cm.M(25.0f));
        ld0 ld0Var2 = new ld0((f6c) null);
        ld0Var2.q(user2);
        imageReceiver2.T(user2, ld0Var2, null);
        imageReceiver2.p0(cm.M(25.0f));
    }

    @Override // oz
    public final void a(ei9 ei9Var) {
        this.e.o0(ei9Var);
        this.d.o0(ei9Var);
    }

    @Override // oz
    public final void b(ImageReceiver imageReceiver) {
        this.d.J();
        this.e.J();
    }

    @Override // oz
    public final void c(ImageReceiver imageReceiver) {
        this.d.H();
        this.e.H();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = j6c.F5;
        int v0 = j6c.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        float M = cm.M(136.0f) / 2.0f;
        float centerY = bounds.centerY() - cm.M(25.0f);
        float M2 = cm.M(50.0f);
        float M3 = cm.M(50.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.h0(bounds.centerX() - M, centerY, M2, M3);
        imageReceiver.g(canvas);
        float centerX = (bounds.centerX() - M) + cm.M(41.0f);
        float M4 = cm.M(16.0f) + bounds.centerY();
        canvas.drawCircle(centerX, M4, cm.M(14.0f), paint);
        canvas.drawCircle(centerX, M4, cm.M(12.0f), this.c);
        int v02 = j6c.v0(null, i, false);
        int i2 = this.h;
        Drawable drawable = this.f;
        if (v02 != i2) {
            this.h = v02;
            drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        drawable.setBounds((int) (centerX - cm.M(9.0f)), (int) (M4 - cm.M(9.0f)), (int) (centerX + cm.M(9.0f)), (int) (M4 + cm.M(9.0f)));
        drawable.draw(canvas);
        float centerX2 = bounds.centerX() - cm.M(3.33f);
        float centerY2 = bounds.centerY() - cm.M(7.0f);
        float M5 = cm.M(3.33f) + bounds.centerX();
        float centerY3 = bounds.centerY();
        Paint paint2 = this.a;
        canvas.drawLine(centerX2, centerY2, M5, centerY3, paint2);
        canvas.drawLine(bounds.centerX() - cm.M(3.33f), cm.M(7.0f) + bounds.centerY(), cm.M(3.33f) + bounds.centerX(), bounds.centerY(), paint2);
        float centerY4 = bounds.centerY() - cm.M(25.0f);
        float M6 = cm.M(50.0f);
        float M7 = cm.M(50.0f);
        ImageReceiver imageReceiver2 = this.e;
        imageReceiver2.h0((bounds.centerX() + M) - cm.M(50.0f), centerY4, M6, M7);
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
