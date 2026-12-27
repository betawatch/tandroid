// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ag2 {
    public final wf2 a;
    public int b;
    public rn2 c;
    public String d;
    public r4f e;
    public Drawable f;
    public int g = -1;

    public ag2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    public final void a(Canvas canvas) {
        wf2 wf2Var = this.a;
        kf2 kf2Var = wf2Var.X0;
        ta7 ta7Var = wf2Var.rc;
        Drawable drawable = (Drawable) ta7Var.d;
        if (drawable == null) {
            drawable = w50.e((Context) ta7Var.b, R.drawable.map_pin);
            ta7Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int x = (int) xr1.x(kf2Var.Q0, intrinsicWidth, 2.0f, kf2Var.O0);
        int interpolation = (int) ((((kf2Var.R0 / 2.0f) - intrinsicHeight) + kf2Var.P0) - ((1.0f - d93.k.getInterpolation(kf2Var.l1)) * an.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, kf2Var.l1 * 5.0f) * 255.0f));
        drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (kf2Var.l1 < 1.0f) {
            wf2Var.invalidate();
        }
    }

    public final void b(Canvas canvas) {
        float f;
        float f2;
        String C;
        float abs;
        float f3;
        float f4;
        RectF rectF;
        float f5;
        wf2 wf2Var;
        ImageReceiver imageReceiver;
        dg2 dg2Var;
        float f6;
        wf2 wf2Var2 = this.a;
        int i = wf2Var2.g6;
        ImageReceiver imageReceiver2 = wf2Var2.N7;
        dg2 dg2Var2 = wf2Var2.Hb;
        RectF rectF2 = wf2Var2.i4;
        kf2 kf2Var = wf2Var2.X0;
        if (wf2Var2.k3 != null) {
            if (wf2Var2.W5.a4()) {
                ord.B2.setColor(ord.u0(ord.Qc, wf2Var2.pc));
                ord.C2.setColor(ord.u0(wf2Var2.K2() ? ord.wc : ord.vc, wf2Var2.pc));
            } else {
                ord.B2.setColor(ord.u0(ord.Pc, wf2Var2.pc));
                ord.C2.setColor(ord.u0(wf2Var2.K2() ? ord.ue : ord.te, wf2Var2.pc));
            }
            if (!(vh7.r1(wf2Var2.W5.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                canvas.save();
                canvas.translate(kf2Var.O0 + an.M(6.0f), kf2Var.w() + an.M(8.0f));
                wf2Var2.k3.draw(canvas);
                if (wf2Var2.D3 != null) {
                    canvas.translate(0.0f, an.M(21.0f));
                    wf2Var2.D3.draw(canvas);
                }
                canvas.restore();
                return;
            }
            int w = (int) (kf2Var.w() + an.M(30.0f));
            if (!wf2Var2.n3 || dg2Var2.j) {
                wf2Var2.ba = true;
                StaticLayout staticLayout = wf2Var2.k3;
                StaticLayout staticLayout2 = wf2Var2.D3;
                boolean z = false;
                if (dg2Var2.j) {
                    float f7 = dg2Var2.m;
                    String str = dg2Var2.l;
                    staticLayout = dg2Var2.n;
                    staticLayout2 = dg2Var2.o;
                    f = 255.0f;
                    abs = f7;
                    f3 = 1.0f - dg2Var2.N1;
                    C = str;
                    f2 = 2.0f;
                } else {
                    f = 255.0f;
                    if (vh7.r1(wf2Var2.W5.k).period == Integer.MAX_VALUE) {
                        C = "";
                        f3 = 1.0f;
                        abs = 1.0f;
                        f2 = 2.0f;
                        z = true;
                    } else {
                        f2 = 2.0f;
                        C = qo6.C(Math.abs(vh7.r1(wf2Var2.W5.k).period - (ConnectionsManager.getInstance(i).getCurrentTime() - wf2Var2.W5.k.date)));
                        abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i).getCurrentTime() - wf2Var2.W5.k.date) / vh7.r1(wf2Var2.W5.k).period);
                        f3 = 1.0f;
                    }
                }
                f4 = 1.0f;
                float f8 = f3;
                rectF2.set(kf2Var.v() - an.M(43.0f), w - an.M(15.0f), kf2Var.v() - an.M(13.0f), an.M(15.0f) + w);
                if (wf2Var2.W5.a4()) {
                    Paint paint = ord.f2;
                    int i2 = ord.Gb;
                    paint.setColor(ord.u0(i2, wf2Var2.pc));
                    ord.z2.setColor(ord.u0(i2, wf2Var2.pc));
                } else {
                    Paint paint2 = ord.f2;
                    int i3 = ord.od;
                    paint2.setColor(ord.u0(i3, wf2Var2.pc));
                    ord.z2.setColor(ord.u0(i3, wf2Var2.pc));
                }
                int alpha = ord.B2.getAlpha();
                int alpha2 = ord.C2.getAlpha();
                int alpha3 = ord.z2.getAlpha();
                if (f8 != 1.0f) {
                    f5 = 50.0f;
                    rectF = rectF2;
                    ord.B2.setAlpha((int) (alpha * f8));
                    ord.C2.setAlpha((int) (alpha2 * f8));
                    ord.z2.setAlpha((int) (alpha3 * f8));
                    canvas.save();
                    canvas.translate(0.0f, (-an.M(50.0f)) * dg2Var2.N1);
                } else {
                    rectF = rectF2;
                    f5 = 50.0f;
                }
                ord.f2.setAlpha((int) (f8 * f5));
                StaticLayout staticLayout3 = staticLayout;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), an.M(15.0f), ord.f2);
                ord.f2.setAlpha((int) (f8 * f));
                StaticLayout staticLayout4 = staticLayout2;
                wf2Var = wf2Var2;
                imageReceiver = imageReceiver2;
                RectF rectF3 = rectF;
                canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, ord.f2);
                if (z) {
                    if (this.f == null) {
                        this.f = wf2Var.getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
                    }
                    if (ord.z2.getColor() != this.g) {
                        Drawable drawable = this.f;
                        int color = ord.z2.getColor();
                        this.g = color;
                        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                    }
                    dg2Var = dg2Var2;
                    f6 = abs;
                    this.f.setBounds(xr1.z(2, (int) rectF3.centerX(), this.f), xr1.y(2, (int) rectF3.centerY(), this.f), xr1.w(2, (int) rectF3.centerX(), this.f), xr1.j(2, (int) rectF3.centerY(), this.f));
                    this.f.draw(canvas);
                } else {
                    dg2Var = dg2Var2;
                    f6 = abs;
                    float measureText = ord.z2.measureText(C);
                    int length = C.length();
                    float f9 = length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f;
                    canvas.save();
                    canvas.scale(f9, f9, rectF3.centerX(), rectF3.centerY());
                    canvas.drawText(C, rectF3.centerX() - (measureText / f2), an.M(4.0f) + w, ord.z2);
                    canvas.restore();
                }
                if (staticLayout3 != null && staticLayout4 != null) {
                    canvas.save();
                    canvas.translate(kf2Var.O0 + an.M(10.0f), kf2Var.w() + an.M(10.0f));
                    staticLayout3.draw(canvas);
                    canvas.translate(0.0f, an.M(23.0f));
                    staticLayout4.draw(canvas);
                    canvas.restore();
                }
                if (f8 != 1.0f) {
                    ord.B2.setAlpha(alpha);
                    ord.C2.setAlpha(alpha2);
                    ord.z2.setAlpha(alpha3);
                    canvas.restore();
                }
                dg2 dg2Var3 = dg2Var;
                dg2Var3.m = f6;
                dg2Var3.l = C;
                dg2Var3.n = staticLayout3;
                dg2Var3.o = staticLayout4;
            } else {
                dg2Var2.l = null;
                dg2Var2.n = null;
                dg2Var2.o = null;
                wf2Var = wf2Var2;
                imageReceiver = imageReceiver2;
                f4 = 1.0f;
                f2 = 2.0f;
                f = 255.0f;
            }
            float f10 = kf2Var.F() ? f4 : kf2Var.l1;
            if (f10 > 0.0f) {
                if (kf2Var.D() || kf2Var.F()) {
                    int M = (int) (((kf2Var.Q0 / f2) + kf2Var.O0) - an.M(31.0f));
                    int M2 = (int) ((((kf2Var.R0 / f2) + kf2Var.P0) - an.M(38.0f)) - ((f4 - d93.k.getInterpolation(f10)) * an.M(16.0f)));
                    ta7 ta7Var = wf2Var.rc;
                    Drawable drawable2 = (Drawable) ta7Var.c;
                    if (drawable2 == null) {
                        drawable2 = w50.e((Context) ta7Var.b, R.drawable.livepin);
                        ta7Var.c = drawable2;
                    }
                    ai0.o(M, M2, drawable2);
                    float f11 = f10 * 5.0f;
                    drawable2.setAlpha((int) (Math.min(f4, f11) * f));
                    drawable2.draw(canvas);
                    ImageReceiver imageReceiver3 = imageReceiver;
                    imageReceiver3.h0(an.M(5.0f) + M, an.M(5.0f) + M2, an.M(52.0f), an.M(52.0f));
                    imageReceiver3.setAlpha(Math.min(1.0f, f11));
                    imageReceiver3.g(canvas);
                }
            }
        }
    }
}
