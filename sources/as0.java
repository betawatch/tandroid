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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class as0 extends Drawable implements kz {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public final Drawable f;
    public int h;

    public as0(Context context, TLRPC.User user, TLRPC.User user2) {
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
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(-1);
        Drawable mutate = context.getResources().getDrawable(R.drawable.filled_location).mutate();
        this.f = mutate;
        int x0 = nwb.x0(null, nwb.L5, false);
        this.h = x0;
        mutate.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.q(user);
        imageReceiver.U(user, zc0Var, null);
        imageReceiver.q0(bm.M(25.0f));
        zc0 zc0Var2 = new zc0((iwb) null);
        zc0Var2.q(user2);
        imageReceiver2.U(user2, zc0Var2, null);
        imageReceiver2.q0(bm.M(25.0f));
    }

    @Override // kz
    public final void a(la9 la9Var) {
        this.e.p0(la9Var);
        this.d.p0(la9Var);
    }

    @Override // kz
    public final void b(ImageReceiver imageReceiver) {
        this.d.K();
        this.e.K();
    }

    @Override // kz
    public final void c(ImageReceiver imageReceiver) {
        this.d.I();
        this.e.I();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = nwb.L5;
        int x0 = nwb.x0(null, i, false);
        Paint paint = this.b;
        paint.setColor(x0);
        float M = bm.M(136.0f) / 2.0f;
        float centerY = bounds.centerY() - bm.M(25.0f);
        float M2 = bm.M(50.0f);
        float M3 = bm.M(50.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(bounds.centerX() - M, centerY, M2, M3);
        imageReceiver.h(canvas, null);
        float centerX = (bounds.centerX() - M) + bm.M(41.0f);
        float M4 = bm.M(16.0f) + bounds.centerY();
        canvas.drawCircle(centerX, M4, bm.M(14.0f), paint);
        canvas.drawCircle(centerX, M4, bm.M(12.0f), this.c);
        int x02 = nwb.x0(null, i, false);
        int i2 = this.h;
        Drawable drawable = this.f;
        if (x02 != i2) {
            this.h = x02;
            drawable.setColorFilter(new PorterDuffColorFilter(x02, PorterDuff.Mode.SRC_IN));
        }
        drawable.setBounds((int) (centerX - bm.M(9.0f)), (int) (M4 - bm.M(9.0f)), (int) (centerX + bm.M(9.0f)), (int) (M4 + bm.M(9.0f)));
        drawable.draw(canvas);
        float centerX2 = bounds.centerX() - bm.M(3.33f);
        float centerY2 = bounds.centerY() - bm.M(7.0f);
        float M5 = bm.M(3.33f) + bounds.centerX();
        float centerY3 = bounds.centerY();
        Paint paint2 = this.a;
        canvas.drawLine(centerX2, centerY2, M5, centerY3, paint2);
        canvas.drawLine(bounds.centerX() - bm.M(3.33f), bm.M(7.0f) + bounds.centerY(), bm.M(3.33f) + bounds.centerX(), bounds.centerY(), paint2);
        float centerY4 = bounds.centerY() - bm.M(25.0f);
        float M6 = bm.M(50.0f);
        float M7 = bm.M(50.0f);
        ImageReceiver imageReceiver2 = this.e;
        imageReceiver2.i0((bounds.centerX() + M) - bm.M(50.0f), centerY4, M6, M7);
        imageReceiver2.h(canvas, null);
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
