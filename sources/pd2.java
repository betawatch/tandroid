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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pd2 {
    public final ld2 a;
    public int b;
    public yk2 c;
    public String d;
    public b4d e;
    public Drawable f;
    public int g = -1;

    public pd2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    public final void a(Canvas canvas) {
        ld2 ld2Var = this.a;
        ul ulVar = ld2Var.U0;
        o17 o17Var = ld2Var.ic;
        Drawable drawable = (Drawable) o17Var.d;
        if (drawable == null) {
            drawable = z00.e((Context) o17Var.b, R.drawable.map_pin);
            o17Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int z = (int) cq1.z(ulVar.N0, intrinsicWidth, 2.0f, ulVar.L0);
        int interpolation = (int) ((((ulVar.O0 / 2.0f) - intrinsicHeight) + ulVar.M0) - ((1.0f - j63.k.getInterpolation(ulVar.i1)) * ol.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, ulVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(z, interpolation, intrinsicWidth + z, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (ulVar.i1 < 1.0f) {
            ld2Var.invalidate();
        }
    }

    public final void b(Canvas canvas) {
        float f;
        float f2;
        float f3;
        String C;
        float abs;
        float f4;
        RectF rectF;
        float f5;
        ld2 ld2Var;
        ImageReceiver imageReceiver;
        sd2 sd2Var;
        float f6;
        ld2 ld2Var2 = this.a;
        int i = ld2Var2.d6;
        ImageReceiver imageReceiver2 = ld2Var2.I7;
        sd2 sd2Var2 = ld2Var2.yb;
        RectF rectF2 = ld2Var2.f4;
        ul ulVar = ld2Var2.U0;
        if (ld2Var2.h3 != null) {
            if (ld2Var2.T5.O3()) {
                xtb.H2.setColor(xtb.v0(xtb.Wc, ld2Var2.gc));
                xtb.I2.setColor(xtb.v0(ld2Var2.A2() ? xtb.Cc : xtb.Bc, ld2Var2.gc));
            } else {
                xtb.H2.setColor(xtb.v0(xtb.Vc, ld2Var2.gc));
                xtb.I2.setColor(xtb.v0(ld2Var2.A2() ? xtb.Ae : xtb.ze, ld2Var2.gc));
            }
            if (!(t87.n1(ld2Var2.T5.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                canvas.save();
                canvas.translate(ulVar.L0 + ol.M(6.0f), ulVar.x() + ol.M(8.0f));
                ld2Var2.h3.draw(canvas);
                if (ld2Var2.A3 != null) {
                    canvas.translate(0.0f, ol.M(21.0f));
                    ld2Var2.A3.draw(canvas);
                }
                canvas.restore();
                return;
            }
            int x = (int) (ulVar.x() + ol.M(30.0f));
            if (!ld2Var2.k3 || sd2Var2.j) {
                ld2Var2.W9 = true;
                StaticLayout staticLayout = ld2Var2.h3;
                StaticLayout staticLayout2 = ld2Var2.A3;
                f = 1.0f;
                boolean z = false;
                if (sd2Var2.j) {
                    float f7 = sd2Var2.m;
                    String str = sd2Var2.l;
                    staticLayout = sd2Var2.n;
                    StaticLayout staticLayout3 = sd2Var2.o;
                    f2 = 255.0f;
                    abs = f7;
                    f4 = 1.0f - sd2Var2.L1;
                    C = str;
                    staticLayout2 = staticLayout3;
                    f3 = 2.0f;
                } else {
                    f2 = 255.0f;
                    if (t87.n1(ld2Var2.T5.k).period == Integer.MAX_VALUE) {
                        C = "";
                        f4 = 1.0f;
                        abs = 1.0f;
                        f3 = 2.0f;
                        z = true;
                    } else {
                        f3 = 2.0f;
                        C = pf6.C(Math.abs(t87.n1(ld2Var2.T5.k).period - (ConnectionsManager.getInstance(i).getCurrentTime() - ld2Var2.T5.k.date)));
                        abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i).getCurrentTime() - ld2Var2.T5.k.date) / t87.n1(ld2Var2.T5.k).period);
                        f4 = 1.0f;
                    }
                }
                float f8 = f4;
                rectF2.set(ulVar.w() - ol.M(43.0f), x - ol.M(15.0f), ulVar.w() - ol.M(13.0f), ol.M(15.0f) + x);
                if (ld2Var2.T5.O3()) {
                    Paint paint = xtb.l2;
                    int i2 = xtb.Mb;
                    paint.setColor(xtb.v0(i2, ld2Var2.gc));
                    xtb.F2.setColor(xtb.v0(i2, ld2Var2.gc));
                } else {
                    Paint paint2 = xtb.l2;
                    int i3 = xtb.ud;
                    paint2.setColor(xtb.v0(i3, ld2Var2.gc));
                    xtb.F2.setColor(xtb.v0(i3, ld2Var2.gc));
                }
                int alpha = xtb.H2.getAlpha();
                int alpha2 = xtb.I2.getAlpha();
                int alpha3 = xtb.F2.getAlpha();
                if (f8 != 1.0f) {
                    f5 = 50.0f;
                    rectF = rectF2;
                    xtb.H2.setAlpha((int) (alpha * f8));
                    xtb.I2.setAlpha((int) (alpha2 * f8));
                    xtb.F2.setAlpha((int) (alpha3 * f8));
                    canvas.save();
                    canvas.translate(0.0f, (-ol.M(50.0f)) * sd2Var2.L1);
                } else {
                    rectF = rectF2;
                    f5 = 50.0f;
                }
                xtb.l2.setAlpha((int) (f8 * f5));
                StaticLayout staticLayout4 = staticLayout2;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), ol.M(15.0f), xtb.l2);
                xtb.l2.setAlpha((int) (f8 * f2));
                StaticLayout staticLayout5 = staticLayout;
                ld2Var = ld2Var2;
                imageReceiver = imageReceiver2;
                RectF rectF3 = rectF;
                canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, xtb.l2);
                if (z) {
                    if (this.f == null) {
                        this.f = ld2Var.getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
                    }
                    if (xtb.F2.getColor() != this.g) {
                        Drawable drawable = this.f;
                        int color = xtb.F2.getColor();
                        this.g = color;
                        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                    }
                    sd2Var = sd2Var2;
                    f6 = abs;
                    this.f.setBounds(cq1.A(2, (int) rectF3.centerX(), this.f), cq1.y(2, (int) rectF3.centerY(), this.f), cq1.w(2, (int) rectF3.centerX(), this.f), cq1.i(2, (int) rectF3.centerY(), this.f));
                    this.f.draw(canvas);
                } else {
                    sd2Var = sd2Var2;
                    f6 = abs;
                    float measureText = xtb.F2.measureText(C);
                    int length = C.length();
                    float f9 = length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f;
                    canvas.save();
                    canvas.scale(f9, f9, rectF3.centerX(), rectF3.centerY());
                    canvas.drawText(C, rectF3.centerX() - (measureText / f3), ol.M(4.0f) + x, xtb.F2);
                    canvas.restore();
                }
                if (staticLayout5 != null && staticLayout4 != null) {
                    canvas.save();
                    canvas.translate(ulVar.L0 + ol.M(10.0f), ulVar.x() + ol.M(10.0f));
                    staticLayout5.draw(canvas);
                    canvas.translate(0.0f, ol.M(23.0f));
                    staticLayout4.draw(canvas);
                    canvas.restore();
                }
                if (f8 != 1.0f) {
                    xtb.H2.setAlpha(alpha);
                    xtb.I2.setAlpha(alpha2);
                    xtb.F2.setAlpha(alpha3);
                    canvas.restore();
                }
                sd2 sd2Var3 = sd2Var;
                sd2Var3.m = f6;
                sd2Var3.l = C;
                sd2Var3.n = staticLayout5;
                sd2Var3.o = staticLayout4;
            } else {
                sd2Var2.l = null;
                sd2Var2.n = null;
                sd2Var2.o = null;
                ld2Var = ld2Var2;
                imageReceiver = imageReceiver2;
                f3 = 2.0f;
                f = 1.0f;
                f2 = 255.0f;
            }
            float f10 = ulVar.G() ? f : ulVar.i1;
            if (f10 > 0.0f) {
                if (ulVar.E() || ulVar.G()) {
                    int M = (int) (((ulVar.N0 / f3) + ulVar.L0) - ol.M(31.0f));
                    int M2 = (int) ((((ulVar.O0 / f3) + ulVar.M0) - ol.M(38.0f)) - ((f - j63.k.getInterpolation(f10)) * ol.M(16.0f)));
                    o17 o17Var = ld2Var.ic;
                    Drawable drawable2 = (Drawable) o17Var.c;
                    if (drawable2 == null) {
                        drawable2 = z00.e((Context) o17Var.b, R.drawable.livepin);
                        o17Var.c = drawable2;
                    }
                    gg0.s(M, M2, drawable2);
                    float f11 = f10 * 5.0f;
                    drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                    drawable2.draw(canvas);
                    ImageReceiver imageReceiver3 = imageReceiver;
                    imageReceiver3.i0(ol.M(5.0f) + M, ol.M(5.0f) + M2, ol.M(52.0f), ol.M(52.0f));
                    imageReceiver3.setAlpha(Math.min(1.0f, f11));
                    imageReceiver3.h(canvas, null);
                }
            }
        }
    }
}
