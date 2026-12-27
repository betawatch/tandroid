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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mt0 extends Drawable implements o00 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public final Drawable f;
    public int h;

    public mt0(Context context, TLRPC.User user, TLRPC.User user2) {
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
        paint.setStrokeWidth(an.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(-1);
        Drawable mutate = context.getResources().getDrawable(R.drawable.filled_location).mutate();
        this.f = mutate;
        int v0 = fqd.v0(null, fqd.F5, false);
        this.h = v0;
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        je0 je0Var = new je0((bqd) null);
        je0Var.q(user);
        imageReceiver.T(user, je0Var, null);
        imageReceiver.p0(an.M(25.0f));
        je0 je0Var2 = new je0((bqd) null);
        je0Var2.q(user2);
        imageReceiver2.T(user2, je0Var2, null);
        imageReceiver2.p0(an.M(25.0f));
    }

    @Override // o00
    public final void a(ti9 ti9Var) {
        this.e.o0(ti9Var);
        this.d.o0(ti9Var);
    }

    @Override // o00
    public final void b(ImageReceiver imageReceiver) {
        this.d.J();
        this.e.J();
    }

    @Override // o00
    public final void c(ImageReceiver imageReceiver) {
        this.d.H();
        this.e.H();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = fqd.F5;
        int v0 = fqd.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        float M = an.M(136.0f) / 2.0f;
        float centerY = bounds.centerY() - an.M(25.0f);
        float M2 = an.M(50.0f);
        float M3 = an.M(50.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.h0(bounds.centerX() - M, centerY, M2, M3);
        imageReceiver.g(canvas);
        float centerX = (bounds.centerX() - M) + an.M(41.0f);
        float M4 = an.M(16.0f) + bounds.centerY();
        canvas.drawCircle(centerX, M4, an.M(14.0f), paint);
        canvas.drawCircle(centerX, M4, an.M(12.0f), this.c);
        int v02 = fqd.v0(null, i, false);
        int i2 = this.h;
        Drawable drawable = this.f;
        if (v02 != i2) {
            this.h = v02;
            drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        drawable.setBounds((int) (centerX - an.M(9.0f)), (int) (M4 - an.M(9.0f)), (int) (centerX + an.M(9.0f)), (int) (M4 + an.M(9.0f)));
        drawable.draw(canvas);
        float centerX2 = bounds.centerX() - an.M(3.33f);
        float centerY2 = bounds.centerY() - an.M(7.0f);
        float M5 = an.M(3.33f) + bounds.centerX();
        float centerY3 = bounds.centerY();
        Paint paint2 = this.a;
        canvas.drawLine(centerX2, centerY2, M5, centerY3, paint2);
        canvas.drawLine(bounds.centerX() - an.M(3.33f), an.M(7.0f) + bounds.centerY(), an.M(3.33f) + bounds.centerX(), bounds.centerY(), paint2);
        float centerY4 = bounds.centerY() - an.M(25.0f);
        float M6 = an.M(50.0f);
        float M7 = an.M(50.0f);
        ImageReceiver imageReceiver2 = this.e;
        imageReceiver2.h0((bounds.centerX() + M) - an.M(50.0f), centerY4, M6, M7);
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
