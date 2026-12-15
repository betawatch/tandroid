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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bs0 extends Drawable implements jz {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public final Drawable f;
    public int h;

    public bs0(Context context, TLRPC.User user, TLRPC.User user2) {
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
        int v0 = cyb.v0(null, cyb.F5, false);
        this.h = v0;
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.q(user);
        imageReceiver.U(user, ad0Var, null);
        imageReceiver.q0(bm.M(25.0f));
        ad0 ad0Var2 = new ad0((yxb) null);
        ad0Var2.q(user2);
        imageReceiver2.U(user2, ad0Var2, null);
        imageReceiver2.q0(bm.M(25.0f));
    }

    @Override // jz
    public final void a(gb9 gb9Var) {
        this.e.p0(gb9Var);
        this.d.p0(gb9Var);
    }

    @Override // jz
    public final void b(ImageReceiver imageReceiver) {
        this.d.K();
        this.e.K();
    }

    @Override // jz
    public final void c(ImageReceiver imageReceiver) {
        this.d.I();
        this.e.I();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = cyb.F5;
        int v0 = cyb.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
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
        int v02 = cyb.v0(null, i, false);
        int i2 = this.h;
        Drawable drawable = this.f;
        if (v02 != i2) {
            this.h = v02;
            drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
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
