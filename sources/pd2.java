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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pd2 {
    public final ld2 a;
    public int b;
    public yk2 c;
    public String d;
    public q5d e;
    public Drawable f;
    public int g = -1;

    public pd2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    public final void a(Canvas canvas) {
        ld2 ld2Var = this.a;
        vl vlVar = ld2Var.U0;
        z17 z17Var = ld2Var.ic;
        Drawable drawable = (Drawable) z17Var.d;
        if (drawable == null) {
            drawable = a10.e((Context) z17Var.b, R.drawable.map_pin);
            z17Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int y = (int) cq1.y(vlVar.N0, intrinsicWidth, 2.0f, vlVar.L0);
        int interpolation = (int) ((((vlVar.O0 / 2.0f) - intrinsicHeight) + vlVar.M0) - ((1.0f - j63.k.getInterpolation(vlVar.i1)) * pl.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, vlVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (vlVar.i1 < 1.0f) {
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
        vl vlVar = ld2Var2.U0;
        if (ld2Var2.h3 != null) {
            if (ld2Var2.T5.P3()) {
                lvb.H2.setColor(lvb.v0(lvb.Wc, ld2Var2.gc));
                lvb.I2.setColor(lvb.v0(ld2Var2.A2() ? lvb.Cc : lvb.Bc, ld2Var2.gc));
            } else {
                lvb.H2.setColor(lvb.v0(lvb.Vc, ld2Var2.gc));
                lvb.I2.setColor(lvb.v0(ld2Var2.A2() ? lvb.Ae : lvb.ze, ld2Var2.gc));
            }
            if (!(e97.o1(ld2Var2.T5.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                canvas.save();
                canvas.translate(vlVar.L0 + pl.M(6.0f), vlVar.x() + pl.M(8.0f));
                ld2Var2.h3.draw(canvas);
                if (ld2Var2.A3 != null) {
                    canvas.translate(0.0f, pl.M(21.0f));
                    ld2Var2.A3.draw(canvas);
                }
                canvas.restore();
                return;
            }
            int x = (int) (vlVar.x() + pl.M(30.0f));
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
                    if (e97.o1(ld2Var2.T5.k).period == Integer.MAX_VALUE) {
                        C = "";
                        f4 = 1.0f;
                        abs = 1.0f;
                        f3 = 2.0f;
                        z = true;
                    } else {
                        f3 = 2.0f;
                        C = ag6.C(Math.abs(e97.o1(ld2Var2.T5.k).period - (ConnectionsManager.getInstance(i).getCurrentTime() - ld2Var2.T5.k.date)));
                        abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i).getCurrentTime() - ld2Var2.T5.k.date) / e97.o1(ld2Var2.T5.k).period);
                        f4 = 1.0f;
                    }
                }
                float f8 = f4;
                rectF2.set(vlVar.w() - pl.M(43.0f), x - pl.M(15.0f), vlVar.w() - pl.M(13.0f), pl.M(15.0f) + x);
                if (ld2Var2.T5.P3()) {
                    Paint paint = lvb.l2;
                    int i2 = lvb.Mb;
                    paint.setColor(lvb.v0(i2, ld2Var2.gc));
                    lvb.F2.setColor(lvb.v0(i2, ld2Var2.gc));
                } else {
                    Paint paint2 = lvb.l2;
                    int i3 = lvb.ud;
                    paint2.setColor(lvb.v0(i3, ld2Var2.gc));
                    lvb.F2.setColor(lvb.v0(i3, ld2Var2.gc));
                }
                int alpha = lvb.H2.getAlpha();
                int alpha2 = lvb.I2.getAlpha();
                int alpha3 = lvb.F2.getAlpha();
                if (f8 != 1.0f) {
                    f5 = 50.0f;
                    rectF = rectF2;
                    lvb.H2.setAlpha((int) (alpha * f8));
                    lvb.I2.setAlpha((int) (alpha2 * f8));
                    lvb.F2.setAlpha((int) (alpha3 * f8));
                    canvas.save();
                    canvas.translate(0.0f, (-pl.M(50.0f)) * sd2Var2.L1);
                } else {
                    rectF = rectF2;
                    f5 = 50.0f;
                }
                lvb.l2.setAlpha((int) (f8 * f5));
                StaticLayout staticLayout4 = staticLayout2;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), pl.M(15.0f), lvb.l2);
                lvb.l2.setAlpha((int) (f8 * f2));
                StaticLayout staticLayout5 = staticLayout;
                ld2Var = ld2Var2;
                imageReceiver = imageReceiver2;
                RectF rectF3 = rectF;
                canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, lvb.l2);
                if (z) {
                    if (this.f == null) {
                        this.f = ld2Var.getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
                    }
                    if (lvb.F2.getColor() != this.g) {
                        Drawable drawable = this.f;
                        int color = lvb.F2.getColor();
                        this.g = color;
                        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                    }
                    sd2Var = sd2Var2;
                    f6 = abs;
                    this.f.setBounds(cq1.A(2, (int) rectF3.centerX(), this.f), cq1.z(2, (int) rectF3.centerY(), this.f), cq1.x(2, (int) rectF3.centerX(), this.f), cq1.j(2, (int) rectF3.centerY(), this.f));
                    this.f.draw(canvas);
                } else {
                    sd2Var = sd2Var2;
                    f6 = abs;
                    float measureText = lvb.F2.measureText(C);
                    int length = C.length();
                    float f9 = length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f;
                    canvas.save();
                    canvas.scale(f9, f9, rectF3.centerX(), rectF3.centerY());
                    canvas.drawText(C, rectF3.centerX() - (measureText / f3), pl.M(4.0f) + x, lvb.F2);
                    canvas.restore();
                }
                if (staticLayout5 != null && staticLayout4 != null) {
                    canvas.save();
                    canvas.translate(vlVar.L0 + pl.M(10.0f), vlVar.x() + pl.M(10.0f));
                    staticLayout5.draw(canvas);
                    canvas.translate(0.0f, pl.M(23.0f));
                    staticLayout4.draw(canvas);
                    canvas.restore();
                }
                if (f8 != 1.0f) {
                    lvb.H2.setAlpha(alpha);
                    lvb.I2.setAlpha(alpha2);
                    lvb.F2.setAlpha(alpha3);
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
            float f10 = vlVar.G() ? f : vlVar.i1;
            if (f10 > 0.0f) {
                if (vlVar.E() || vlVar.G()) {
                    int M = (int) (((vlVar.N0 / f3) + vlVar.L0) - pl.M(31.0f));
                    int M2 = (int) ((((vlVar.O0 / f3) + vlVar.M0) - pl.M(38.0f)) - ((f - j63.k.getInterpolation(f10)) * pl.M(16.0f)));
                    z17 z17Var = ld2Var.ic;
                    Drawable drawable2 = (Drawable) z17Var.c;
                    if (drawable2 == null) {
                        drawable2 = a10.e((Context) z17Var.b, R.drawable.livepin);
                        z17Var.c = drawable2;
                    }
                    hg0.s(M, M2, drawable2);
                    float f11 = f10 * 5.0f;
                    drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                    drawable2.draw(canvas);
                    ImageReceiver imageReceiver3 = imageReceiver;
                    imageReceiver3.i0(pl.M(5.0f) + M, pl.M(5.0f) + M2, pl.M(52.0f), pl.M(52.0f));
                    imageReceiver3.setAlpha(Math.min(1.0f, f11));
                    imageReceiver3.h(canvas, null);
                }
            }
        }
    }
}
