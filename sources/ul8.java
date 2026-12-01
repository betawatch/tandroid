// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ul8 extends pl8 implements Drawable.Callback, y94 {
    public final String b;
    public final Drawable d;
    public final fj2 f;
    public ol8 h;
    public TLRPC.WebPage n;
    public final qm0 r;
    public final qm0 s;
    public final jp c = new jp((byte) 12, false);
    public final Paint e = new Paint(1);

    public ul8(String str) {
        fj2 fj2Var = new fj2(-1);
        this.f = fj2Var;
        q53 q53Var = q53.h;
        this.r = new qm0(0, this, q53Var, 320L, false);
        this.s = new qm0(0, this, q53Var, 320L, false);
        this.b = str;
        this.a.q0(gl.M(7.0f));
        this.d = m00.e(a.b, R.drawable.media_link_24);
        fj2Var.setCallback(this);
        fj2Var.b(etb.w0(null, etb.o7, false));
        fj2Var.a = gl.M(15.0f);
    }

    @Override // pl8
    public final void a(View view) {
        super.a(view);
        this.h = (ol8) view;
    }

    @Override // pl8
    public final void b() {
        super.b();
        this.h = null;
    }

    @Override // pl8
    public final void c(Canvas canvas, int i, int i2) {
        float f = i;
        float f2 = i2;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, f, f2);
        imageReceiver.h(canvas, null);
        fj2 fj2Var = this.f;
        fj2Var.setBounds(0, 0, i, i2);
        int w0 = etb.w0(null, etb.a7, false);
        qm0 qm0Var = this.s;
        int f3 = yn2.f(qm0Var.e, w0, TLObject.FLAG_30);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, gl.M(7.0f), gl.M(7.0f), paint);
        int f4 = yn2.f(qm0Var.e, etb.w0(null, etb.o7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jp jpVar = this.c;
        jpVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) jpVar.c;
        if (porterDuffColorFilter == null || jpVar.b != f4 || ((PorterDuff.Mode) jpVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            jpVar.c = porterDuffColorFilter;
            jpVar.b = f4;
            jpVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        is3.e(this.d, f / 2.0f, f2 / 2.0f, gl.M(24.0f), gl.M(24.0f), 17);
        qm0 qm0Var2 = this.r;
        is3.b(canvas, drawable, 1.0f - qm0Var2.e);
        is3.b(canvas, fj2Var, qm0Var2.e);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        ol8 ol8Var = this.h;
        if (ol8Var != null) {
            ol8Var.invalidate();
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        ol8 ol8Var = this.h;
        if (ol8Var != null) {
            ol8Var.invalidate();
        }
    }

    @Override // y94
    public final void D(float f, int i) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
