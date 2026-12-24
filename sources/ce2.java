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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ce2 {
    public final yd2 a;
    public int b;
    public tl2 c;
    public String d;
    public vbd e;
    public Drawable f;
    public int g = -1;

    public ce2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final void a(Canvas canvas) {
        yd2 yd2Var = this.a;
        hm hmVar = yd2Var.U0;
        b57 b57Var = yd2Var.kc;
        Drawable drawable = (Drawable) b57Var.d;
        if (drawable == null) {
            drawable = o40.e((Context) b57Var.b, R.drawable.map_pin);
            b57Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int y = (int) xr1.y(hmVar.N0, intrinsicWidth, 2.0f, hmVar.L0);
        int interpolation = (int) ((((hmVar.O0 / 2.0f) - intrinsicHeight) + hmVar.M0) - ((1.0f - a73.k.getInterpolation(hmVar.i1)) * bm.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, hmVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (hmVar.i1 < 1.0f) {
            yd2Var.invalidate();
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
        yd2 yd2Var;
        ImageReceiver imageReceiver;
        fe2 fe2Var;
        float f6;
        yd2 yd2Var2 = this.a;
        int i = yd2Var2.d6;
        ImageReceiver imageReceiver2 = yd2Var2.K7;
        fe2 fe2Var2 = yd2Var2.Ab;
        RectF rectF2 = yd2Var2.f4;
        hm hmVar = yd2Var2.U0;
        if (yd2Var2.h3 != null) {
            if (yd2Var2.T5.Y3()) {
                p0c.B2.setColor(p0c.u0(p0c.Qc, yd2Var2.ic));
                p0c.C2.setColor(p0c.u0(yd2Var2.J2() ? p0c.wc : p0c.vc, yd2Var2.ic));
            } else {
                p0c.B2.setColor(p0c.u0(p0c.Pc, yd2Var2.ic));
                p0c.C2.setColor(p0c.u0(yd2Var2.J2() ? p0c.ue : p0c.te, yd2Var2.ic));
            }
            if (!(fc7.r1(yd2Var2.T5.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                canvas.save();
                canvas.translate(hmVar.L0 + bm.M(6.0f), hmVar.w() + bm.M(8.0f));
                yd2Var2.h3.draw(canvas);
                if (yd2Var2.A3 != null) {
                    canvas.translate(0.0f, bm.M(21.0f));
                    yd2Var2.A3.draw(canvas);
                }
                canvas.restore();
                return;
            }
            int w = (int) (hmVar.w() + bm.M(30.0f));
            if (!yd2Var2.k3 || fe2Var2.j) {
                yd2Var2.Y9 = true;
                StaticLayout staticLayout = yd2Var2.h3;
                StaticLayout staticLayout2 = yd2Var2.A3;
                boolean z = false;
                if (fe2Var2.j) {
                    float f7 = fe2Var2.m;
                    String str = fe2Var2.l;
                    staticLayout = fe2Var2.n;
                    staticLayout2 = fe2Var2.o;
                    f = 255.0f;
                    abs = f7;
                    f3 = 1.0f - fe2Var2.L1;
                    C = str;
                    f2 = 2.0f;
                } else {
                    f = 255.0f;
                    if (fc7.r1(yd2Var2.T5.k).period == Integer.MAX_VALUE) {
                        C = "";
                        f3 = 1.0f;
                        abs = 1.0f;
                        f2 = 2.0f;
                        z = true;
                    } else {
                        f2 = 2.0f;
                        C = wi6.C(Math.abs(fc7.r1(yd2Var2.T5.k).period - (ConnectionsManager.getInstance(i).getCurrentTime() - yd2Var2.T5.k.date)));
                        abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i).getCurrentTime() - yd2Var2.T5.k.date) / fc7.r1(yd2Var2.T5.k).period);
                        f3 = 1.0f;
                    }
                }
                f4 = 1.0f;
                float f8 = f3;
                rectF2.set(hmVar.v() - bm.M(43.0f), w - bm.M(15.0f), hmVar.v() - bm.M(13.0f), bm.M(15.0f) + w);
                if (yd2Var2.T5.Y3()) {
                    Paint paint = p0c.f2;
                    int i2 = p0c.Gb;
                    paint.setColor(p0c.u0(i2, yd2Var2.ic));
                    p0c.z2.setColor(p0c.u0(i2, yd2Var2.ic));
                } else {
                    Paint paint2 = p0c.f2;
                    int i3 = p0c.od;
                    paint2.setColor(p0c.u0(i3, yd2Var2.ic));
                    p0c.z2.setColor(p0c.u0(i3, yd2Var2.ic));
                }
                int alpha = p0c.B2.getAlpha();
                int alpha2 = p0c.C2.getAlpha();
                int alpha3 = p0c.z2.getAlpha();
                if (f8 != 1.0f) {
                    f5 = 50.0f;
                    rectF = rectF2;
                    p0c.B2.setAlpha((int) (alpha * f8));
                    p0c.C2.setAlpha((int) (alpha2 * f8));
                    p0c.z2.setAlpha((int) (alpha3 * f8));
                    canvas.save();
                    canvas.translate(0.0f, (-bm.M(50.0f)) * fe2Var2.L1);
                } else {
                    rectF = rectF2;
                    f5 = 50.0f;
                }
                p0c.f2.setAlpha((int) (f8 * f5));
                StaticLayout staticLayout3 = staticLayout;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), bm.M(15.0f), p0c.f2);
                p0c.f2.setAlpha((int) (f8 * f));
                StaticLayout staticLayout4 = staticLayout2;
                yd2Var = yd2Var2;
                imageReceiver = imageReceiver2;
                RectF rectF3 = rectF;
                canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, p0c.f2);
                if (z) {
                    if (this.f == null) {
                        this.f = yd2Var.getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
                    }
                    if (p0c.z2.getColor() != this.g) {
                        Drawable drawable = this.f;
                        int color = p0c.z2.getColor();
                        this.g = color;
                        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                    }
                    fe2Var = fe2Var2;
                    f6 = abs;
                    this.f.setBounds(xr1.A(2, (int) rectF3.centerX(), this.f), xr1.z(2, (int) rectF3.centerY(), this.f), xr1.x(2, (int) rectF3.centerX(), this.f), xr1.m(2, (int) rectF3.centerY(), this.f));
                    this.f.draw(canvas);
                } else {
                    fe2Var = fe2Var2;
                    f6 = abs;
                    float measureText = p0c.z2.measureText(C);
                    int length = C.length();
                    float f9 = length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f;
                    canvas.save();
                    canvas.scale(f9, f9, rectF3.centerX(), rectF3.centerY());
                    canvas.drawText(C, rectF3.centerX() - (measureText / f2), bm.M(4.0f) + w, p0c.z2);
                    canvas.restore();
                }
                if (staticLayout3 != null && staticLayout4 != null) {
                    canvas.save();
                    canvas.translate(hmVar.L0 + bm.M(10.0f), hmVar.w() + bm.M(10.0f));
                    staticLayout3.draw(canvas);
                    canvas.translate(0.0f, bm.M(23.0f));
                    staticLayout4.draw(canvas);
                    canvas.restore();
                }
                if (f8 != 1.0f) {
                    p0c.B2.setAlpha(alpha);
                    p0c.C2.setAlpha(alpha2);
                    p0c.z2.setAlpha(alpha3);
                    canvas.restore();
                }
                fe2 fe2Var3 = fe2Var;
                fe2Var3.m = f6;
                fe2Var3.l = C;
                fe2Var3.n = staticLayout3;
                fe2Var3.o = staticLayout4;
            } else {
                fe2Var2.l = null;
                fe2Var2.n = null;
                fe2Var2.o = null;
                yd2Var = yd2Var2;
                imageReceiver = imageReceiver2;
                f4 = 1.0f;
                f2 = 2.0f;
                f = 255.0f;
            }
            float f10 = hmVar.F() ? f4 : hmVar.i1;
            if (f10 > 0.0f) {
                if (hmVar.D() || hmVar.F()) {
                    int M = (int) (((hmVar.N0 / f2) + hmVar.L0) - bm.M(31.0f));
                    int M2 = (int) ((((hmVar.O0 / f2) + hmVar.M0) - bm.M(38.0f)) - ((f4 - a73.k.getInterpolation(f10)) * bm.M(16.0f)));
                    b57 b57Var = yd2Var.kc;
                    Drawable drawable2 = (Drawable) b57Var.c;
                    if (drawable2 == null) {
                        drawable2 = o40.e((Context) b57Var.b, R.drawable.livepin);
                        b57Var.c = drawable2;
                    }
                    rg0.r(M, M2, drawable2);
                    float f11 = f10 * 5.0f;
                    drawable2.setAlpha((int) (Math.min(f4, f11) * f));
                    drawable2.draw(canvas);
                    ImageReceiver imageReceiver3 = imageReceiver;
                    imageReceiver3.g0(bm.M(5.0f) + M, bm.M(5.0f) + M2, bm.M(52.0f), bm.M(52.0f));
                    imageReceiver3.setAlpha(Math.min(1.0f, f11));
                    imageReceiver3.g(canvas);
                }
            }
        }
    }
}
