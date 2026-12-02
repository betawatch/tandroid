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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class km8 extends fm8 implements Drawable.Callback, ta4 {
    public final String b;
    public final Drawable d;
    public final sj2 f;
    public em8 h;
    public TLRPC.WebPage n;
    public final cn0 r;
    public final cn0 s;
    public final wp c = new wp((byte) 11, false);
    public final Paint e = new Paint(1);

    public km8(String str) {
        sj2 sj2Var = new sj2(-1);
        this.f = sj2Var;
        j63 j63Var = j63.h;
        this.r = new cn0(0, this, j63Var, 320L, false);
        this.s = new cn0(0, this, j63Var, 320L, false);
        this.b = str;
        this.a.q0(ol.M(7.0f));
        this.d = z00.e(a.b, R.drawable.media_link_24);
        sj2Var.setCallback(this);
        sj2Var.b(xtb.w0(null, xtb.o7, false));
        sj2Var.a = ol.M(15.0f);
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        em8 em8Var = this.h;
        if (em8Var != null) {
            em8Var.invalidate();
        }
    }

    @Override // fm8
    public final void a(View view) {
        super.a(view);
        this.h = (em8) view;
    }

    @Override // fm8
    public final void b() {
        super.b();
        this.h = null;
    }

    @Override // fm8
    public final void c(Canvas canvas, int i, int i2) {
        float f = i;
        float f2 = i2;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, f, f2);
        imageReceiver.h(canvas, null);
        sj2 sj2Var = this.f;
        sj2Var.setBounds(0, 0, i, i2);
        int w0 = xtb.w0(null, xtb.a7, false);
        cn0 cn0Var = this.s;
        int f3 = lo2.f(cn0Var.e, w0, TLObject.FLAG_30);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, ol.M(7.0f), ol.M(7.0f), paint);
        int f4 = lo2.f(cn0Var.e, xtb.w0(null, xtb.o7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        wp wpVar = this.c;
        wpVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) wpVar.c;
        if (porterDuffColorFilter == null || wpVar.b != f4 || ((PorterDuff.Mode) wpVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            wpVar.c = porterDuffColorFilter;
            wpVar.b = f4;
            wpVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        ct3.e(this.d, f / 2.0f, f2 / 2.0f, ol.M(24.0f), ol.M(24.0f), 17);
        cn0 cn0Var2 = this.r;
        ct3.b(canvas, drawable, 1.0f - cn0Var2.e);
        ct3.b(canvas, sj2Var, cn0Var2.e);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        em8 em8Var = this.h;
        if (em8Var != null) {
            em8Var.invalidate();
        }
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
