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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tj8 extends pj8 implements Drawable.Callback, s84 {
    public final String b;
    public final Drawable d;
    public final qh2 f;
    public oj8 h;
    public xcd n;
    public final wn0 r;
    public final wn0 s;
    public final yq c = new yq((byte) 13, false);
    public final Paint e = new Paint(1);

    public tj8(String str) {
        qh2 qh2Var = new qh2(-1);
        this.f = qh2Var;
        q33 q33Var = q33.h;
        this.r = new wn0(0, this, q33Var, 320L, false);
        this.s = new wn0(0, this, q33Var, 320L, false);
        this.b = str;
        this.a.o0(pm.M(7.0f));
        this.d = b50.e(a.b, R.drawable.media_link_24);
        qh2Var.setCallback(this);
        qh2Var.b(eve.v0(null, eve.i7, false));
        qh2Var.a = pm.M(15.0f);
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        oj8 oj8Var = this.h;
        if (oj8Var != null) {
            oj8Var.invalidate();
        }
    }

    @Override // pj8
    public final void a(View view) {
        super.a(view);
        this.h = (oj8) view;
    }

    @Override // pj8
    public final void b() {
        super.b();
        this.h = null;
    }

    @Override // pj8
    public final void c(Canvas canvas, int i, int i2) {
        float f = i;
        float f2 = i2;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, f, f2);
        imageReceiver.g(canvas);
        qh2 qh2Var = this.f;
        qh2Var.setBounds(0, 0, i, i2);
        int v0 = eve.v0(null, eve.U6, false);
        wn0 wn0Var = this.s;
        int f3 = im2.f(wn0Var.e, v0, TLObject.FLAG_30);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, pm.M(7.0f), pm.M(7.0f), paint);
        int f4 = im2.f(wn0Var.e, eve.v0(null, eve.i7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        yq yqVar = this.c;
        yqVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) yqVar.c;
        if (porterDuffColorFilter == null || yqVar.b != f4 || ((PorterDuff.Mode) yqVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            yqVar.c = porterDuffColorFilter;
            yqVar.b = f4;
            yqVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        sr3.e(this.d, f / 2.0f, f2 / 2.0f, pm.M(24.0f), pm.M(24.0f), 17);
        wn0 wn0Var2 = this.r;
        sr3.b(canvas, drawable, 1.0f - wn0Var2.e);
        sr3.b(canvas, qh2Var, wn0Var2.e);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        oj8 oj8Var = this.h;
        if (oj8Var != null) {
            oj8Var.invalidate();
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
