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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class qd2 {
    public final md2 a;
    public int b;
    public zk2 c;
    public String d;
    public b4d e;
    public Drawable f;
    public int g = -1;

    public qd2(md2 md2Var) {
        this.a = md2Var;
    }

    public final void a(Canvas canvas) {
        md2 md2Var = this.a;
        vl vlVar = md2Var.U0;
        p17 p17Var = md2Var.ic;
        Drawable drawable = (Drawable) p17Var.d;
        if (drawable == null) {
            drawable = a10.e((Context) p17Var.b, R.drawable.map_pin);
            p17Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int z = (int) dq1.z(vlVar.N0, intrinsicWidth, 2.0f, vlVar.L0);
        int interpolation = (int) ((((vlVar.O0 / 2.0f) - intrinsicHeight) + vlVar.M0) - ((1.0f - k63.k.getInterpolation(vlVar.i1)) * pl.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, vlVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(z, interpolation, intrinsicWidth + z, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (vlVar.i1 < 1.0f) {
            md2Var.invalidate();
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
        md2 md2Var;
        ImageReceiver imageReceiver;
        td2 td2Var;
        float f6;
        md2 md2Var2 = this.a;
        int i = md2Var2.d6;
        ImageReceiver imageReceiver2 = md2Var2.I7;
        td2 td2Var2 = md2Var2.yb;
        RectF rectF2 = md2Var2.f4;
        vl vlVar = md2Var2.U0;
        if (md2Var2.h3 != null) {
            if (md2Var2.T5.P3()) {
                wtb.H2.setColor(wtb.v0(wtb.Wc, md2Var2.gc));
                wtb.I2.setColor(wtb.v0(md2Var2.A2() ? wtb.Cc : wtb.Bc, md2Var2.gc));
            } else {
                wtb.H2.setColor(wtb.v0(wtb.Vc, md2Var2.gc));
                wtb.I2.setColor(wtb.v0(md2Var2.A2() ? wtb.Ae : wtb.ze, md2Var2.gc));
            }
            if (!(u87.o1(md2Var2.T5.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                canvas.save();
                canvas.translate(vlVar.L0 + pl.M(6.0f), vlVar.x() + pl.M(8.0f));
                md2Var2.h3.draw(canvas);
                if (md2Var2.A3 != null) {
                    canvas.translate(0.0f, pl.M(21.0f));
                    md2Var2.A3.draw(canvas);
                }
                canvas.restore();
                return;
            }
            int x = (int) (vlVar.x() + pl.M(30.0f));
            if (!md2Var2.k3 || td2Var2.j) {
                md2Var2.W9 = true;
                StaticLayout staticLayout = md2Var2.h3;
                StaticLayout staticLayout2 = md2Var2.A3;
                f = 1.0f;
                boolean z = false;
                if (td2Var2.j) {
                    float f7 = td2Var2.m;
                    String str = td2Var2.l;
                    staticLayout = td2Var2.n;
                    StaticLayout staticLayout3 = td2Var2.o;
                    f2 = 255.0f;
                    abs = f7;
                    f4 = 1.0f - td2Var2.L1;
                    C = str;
                    staticLayout2 = staticLayout3;
                    f3 = 2.0f;
                } else {
                    f2 = 255.0f;
                    if (u87.o1(md2Var2.T5.k).period == Integer.MAX_VALUE) {
                        C = "";
                        f4 = 1.0f;
                        abs = 1.0f;
                        f3 = 2.0f;
                        z = true;
                    } else {
                        f3 = 2.0f;
                        C = qf6.C(Math.abs(u87.o1(md2Var2.T5.k).period - (ConnectionsManager.getInstance(i).getCurrentTime() - md2Var2.T5.k.date)));
                        abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i).getCurrentTime() - md2Var2.T5.k.date) / u87.o1(md2Var2.T5.k).period);
                        f4 = 1.0f;
                    }
                }
                float f8 = f4;
                rectF2.set(vlVar.w() - pl.M(43.0f), x - pl.M(15.0f), vlVar.w() - pl.M(13.0f), pl.M(15.0f) + x);
                if (md2Var2.T5.P3()) {
                    Paint paint = wtb.l2;
                    int i2 = wtb.Mb;
                    paint.setColor(wtb.v0(i2, md2Var2.gc));
                    wtb.F2.setColor(wtb.v0(i2, md2Var2.gc));
                } else {
                    Paint paint2 = wtb.l2;
                    int i3 = wtb.ud;
                    paint2.setColor(wtb.v0(i3, md2Var2.gc));
                    wtb.F2.setColor(wtb.v0(i3, md2Var2.gc));
                }
                int alpha = wtb.H2.getAlpha();
                int alpha2 = wtb.I2.getAlpha();
                int alpha3 = wtb.F2.getAlpha();
                if (f8 != 1.0f) {
                    f5 = 50.0f;
                    rectF = rectF2;
                    wtb.H2.setAlpha((int) (alpha * f8));
                    wtb.I2.setAlpha((int) (alpha2 * f8));
                    wtb.F2.setAlpha((int) (alpha3 * f8));
                    canvas.save();
                    canvas.translate(0.0f, (-pl.M(50.0f)) * td2Var2.L1);
                } else {
                    rectF = rectF2;
                    f5 = 50.0f;
                }
                wtb.l2.setAlpha((int) (f8 * f5));
                StaticLayout staticLayout4 = staticLayout2;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), pl.M(15.0f), wtb.l2);
                wtb.l2.setAlpha((int) (f8 * f2));
                StaticLayout staticLayout5 = staticLayout;
                md2Var = md2Var2;
                imageReceiver = imageReceiver2;
                RectF rectF3 = rectF;
                canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, wtb.l2);
                if (z) {
                    if (this.f == null) {
                        this.f = md2Var.getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
                    }
                    if (wtb.F2.getColor() != this.g) {
                        Drawable drawable = this.f;
                        int color = wtb.F2.getColor();
                        this.g = color;
                        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                    }
                    td2Var = td2Var2;
                    f6 = abs;
                    this.f.setBounds(dq1.A(2, (int) rectF3.centerX(), this.f), dq1.y(2, (int) rectF3.centerY(), this.f), dq1.w(2, (int) rectF3.centerX(), this.f), dq1.j(2, (int) rectF3.centerY(), this.f));
                    this.f.draw(canvas);
                } else {
                    td2Var = td2Var2;
                    f6 = abs;
                    float measureText = wtb.F2.measureText(C);
                    int length = C.length();
                    float f9 = length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f;
                    canvas.save();
                    canvas.scale(f9, f9, rectF3.centerX(), rectF3.centerY());
                    canvas.drawText(C, rectF3.centerX() - (measureText / f3), pl.M(4.0f) + x, wtb.F2);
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
                    wtb.H2.setAlpha(alpha);
                    wtb.I2.setAlpha(alpha2);
                    wtb.F2.setAlpha(alpha3);
                    canvas.restore();
                }
                td2 td2Var3 = td2Var;
                td2Var3.m = f6;
                td2Var3.l = C;
                td2Var3.n = staticLayout5;
                td2Var3.o = staticLayout4;
            } else {
                td2Var2.l = null;
                td2Var2.n = null;
                td2Var2.o = null;
                md2Var = md2Var2;
                imageReceiver = imageReceiver2;
                f3 = 2.0f;
                f = 1.0f;
                f2 = 255.0f;
            }
            float f10 = vlVar.G() ? f : vlVar.i1;
            if (f10 > 0.0f) {
                if (vlVar.E() || vlVar.G()) {
                    int M = (int) (((vlVar.N0 / f3) + vlVar.L0) - pl.M(31.0f));
                    int M2 = (int) ((((vlVar.O0 / f3) + vlVar.M0) - pl.M(38.0f)) - ((f - k63.k.getInterpolation(f10)) * pl.M(16.0f)));
                    p17 p17Var = md2Var.ic;
                    Drawable drawable2 = (Drawable) p17Var.c;
                    if (drawable2 == null) {
                        drawable2 = a10.e((Context) p17Var.b, R.drawable.livepin);
                        p17Var.c = drawable2;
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
