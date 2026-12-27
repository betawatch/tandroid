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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ax8 extends vw8 implements Drawable.Callback, zf4 {
    public final String b;
    public final Drawable d;
    public final km2 f;
    public uw8 h;
    public TLRPC.WebPage n;
    public final bp0 r;
    public final bp0 s;
    public final jr c = new jr((byte) 12, false);
    public final Paint e = new Paint(1);

    public ax8(String str) {
        km2 km2Var = new km2(-1);
        this.f = km2Var;
        c93 c93Var = c93.h;
        this.r = new bp0(0, this, c93Var, 320L, false);
        this.s = new bp0(0, this, c93Var, 320L, false);
        this.b = str;
        this.a.p0(an.M(7.0f));
        this.d = w50.e(a.b, R.drawable.media_link_24);
        km2Var.setCallback(this);
        km2Var.b(fqd.v0(null, fqd.i7, false));
        km2Var.a = an.M(15.0f);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        uw8 uw8Var = this.h;
        if (uw8Var != null) {
            uw8Var.invalidate();
        }
    }

    @Override // vw8
    public final void a(View view) {
        super.a(view);
        this.h = (uw8) view;
    }

    @Override // vw8
    public final void b() {
        super.b();
        this.h = null;
    }

    @Override // vw8
    public final void c(Canvas canvas, int i, int i2) {
        float f = i;
        float f2 = i2;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(0.0f, 0.0f, f, f2);
        imageReceiver.g(canvas);
        km2 km2Var = this.f;
        km2Var.setBounds(0, 0, i, i2);
        int v0 = fqd.v0(null, fqd.U6, false);
        bp0 bp0Var = this.s;
        int f3 = fr2.f(bp0Var.e, v0, TLObject.FLAG_30);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, an.M(7.0f), an.M(7.0f), paint);
        int f4 = fr2.f(bp0Var.e, fqd.v0(null, fqd.i7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jr jrVar = this.c;
        jrVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) jrVar.c;
        if (porterDuffColorFilter == null || jrVar.b != f4 || ((PorterDuff.Mode) jrVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            jrVar.c = porterDuffColorFilter;
            jrVar.b = f4;
            jrVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        rx3.e(this.d, f / 2.0f, f2 / 2.0f, an.M(24.0f), an.M(24.0f), 17);
        bp0 bp0Var2 = this.r;
        rx3.b(canvas, drawable, 1.0f - bp0Var2.e);
        rx3.b(canvas, km2Var, bp0Var2.e);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        uw8 uw8Var = this.h;
        if (uw8Var != null) {
            uw8Var.invalidate();
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
