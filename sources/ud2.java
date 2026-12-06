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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ud2 {
    public final qd2 a;
    public int b;
    public dl2 c;
    public String d;
    public x5d e;
    public Drawable f;
    public int g = -1;

    public ud2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    public final void a(Canvas canvas) {
        qd2 qd2Var = this.a;
        am amVar = qd2Var.T0;
        f27 f27Var = qd2Var.hc;
        Drawable drawable = (Drawable) f27Var.d;
        if (drawable == null) {
            drawable = f10.e((Context) f27Var.b, R.drawable.map_pin);
            f27Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int y = (int) iq1.y(amVar.N0, intrinsicWidth, 2.0f, amVar.L0);
        int interpolation = (int) ((((amVar.O0 / 2.0f) - intrinsicHeight) + amVar.M0) - ((1.0f - n63.k.getInterpolation(amVar.i1)) * ul.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, amVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (amVar.i1 < 1.0f) {
            qd2Var.invalidate();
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
        qd2 qd2Var;
        ImageReceiver imageReceiver;
        xd2 xd2Var;
        float f6;
        qd2 qd2Var2 = this.a;
        int i = qd2Var2.c6;
        ImageReceiver imageReceiver2 = qd2Var2.H7;
        xd2 xd2Var2 = qd2Var2.xb;
        RectF rectF2 = qd2Var2.e4;
        am amVar = qd2Var2.T0;
        if (qd2Var2.g3 != null) {
            if (qd2Var2.S5.P3()) {
                svb.H2.setColor(svb.w0(svb.Wc, qd2Var2.fc));
                svb.I2.setColor(svb.w0(qd2Var2.y2() ? svb.Cc : svb.Bc, qd2Var2.fc));
            } else {
                svb.H2.setColor(svb.w0(svb.Vc, qd2Var2.fc));
                svb.I2.setColor(svb.w0(qd2Var2.y2() ? svb.Ae : svb.ze, qd2Var2.fc));
            }
            if (!(k97.o1(qd2Var2.S5.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                canvas.save();
                canvas.translate(amVar.L0 + ul.M(6.0f), amVar.x() + ul.M(8.0f));
                qd2Var2.g3.draw(canvas);
                if (qd2Var2.z3 != null) {
                    canvas.translate(0.0f, ul.M(21.0f));
                    qd2Var2.z3.draw(canvas);
                }
                canvas.restore();
                return;
            }
            int x = (int) (amVar.x() + ul.M(30.0f));
            if (!qd2Var2.j3 || xd2Var2.j) {
                qd2Var2.V9 = true;
                StaticLayout staticLayout = qd2Var2.g3;
                StaticLayout staticLayout2 = qd2Var2.z3;
                f = 1.0f;
                boolean z = false;
                if (xd2Var2.j) {
                    float f7 = xd2Var2.m;
                    String str = xd2Var2.l;
                    staticLayout = xd2Var2.n;
                    StaticLayout staticLayout3 = xd2Var2.o;
                    f2 = 255.0f;
                    abs = f7;
                    f4 = 1.0f - xd2Var2.L1;
                    C = str;
                    staticLayout2 = staticLayout3;
                    f3 = 2.0f;
                } else {
                    f2 = 255.0f;
                    if (k97.o1(qd2Var2.S5.k).period == Integer.MAX_VALUE) {
                        C = "";
                        f4 = 1.0f;
                        abs = 1.0f;
                        f3 = 2.0f;
                        z = true;
                    } else {
                        f3 = 2.0f;
                        C = fg6.C(Math.abs(k97.o1(qd2Var2.S5.k).period - (ConnectionsManager.getInstance(i).getCurrentTime() - qd2Var2.S5.k.date)));
                        abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i).getCurrentTime() - qd2Var2.S5.k.date) / k97.o1(qd2Var2.S5.k).period);
                        f4 = 1.0f;
                    }
                }
                float f8 = f4;
                rectF2.set(amVar.w() - ul.M(43.0f), x - ul.M(15.0f), amVar.w() - ul.M(13.0f), ul.M(15.0f) + x);
                if (qd2Var2.S5.P3()) {
                    Paint paint = svb.l2;
                    int i2 = svb.Mb;
                    paint.setColor(svb.w0(i2, qd2Var2.fc));
                    svb.F2.setColor(svb.w0(i2, qd2Var2.fc));
                } else {
                    Paint paint2 = svb.l2;
                    int i3 = svb.ud;
                    paint2.setColor(svb.w0(i3, qd2Var2.fc));
                    svb.F2.setColor(svb.w0(i3, qd2Var2.fc));
                }
                int alpha = svb.H2.getAlpha();
                int alpha2 = svb.I2.getAlpha();
                int alpha3 = svb.F2.getAlpha();
                if (f8 != 1.0f) {
                    f5 = 50.0f;
                    rectF = rectF2;
                    svb.H2.setAlpha((int) (alpha * f8));
                    svb.I2.setAlpha((int) (alpha2 * f8));
                    svb.F2.setAlpha((int) (alpha3 * f8));
                    canvas.save();
                    canvas.translate(0.0f, (-ul.M(50.0f)) * xd2Var2.L1);
                } else {
                    rectF = rectF2;
                    f5 = 50.0f;
                }
                svb.l2.setAlpha((int) (f8 * f5));
                StaticLayout staticLayout4 = staticLayout2;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), ul.M(15.0f), svb.l2);
                svb.l2.setAlpha((int) (f8 * f2));
                StaticLayout staticLayout5 = staticLayout;
                qd2Var = qd2Var2;
                imageReceiver = imageReceiver2;
                RectF rectF3 = rectF;
                canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, svb.l2);
                if (z) {
                    if (this.f == null) {
                        this.f = qd2Var.getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
                    }
                    if (svb.F2.getColor() != this.g) {
                        Drawable drawable = this.f;
                        int color = svb.F2.getColor();
                        this.g = color;
                        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                    }
                    xd2Var = xd2Var2;
                    f6 = abs;
                    this.f.setBounds(iq1.A(2, (int) rectF3.centerX(), this.f), iq1.z(2, (int) rectF3.centerY(), this.f), iq1.x(2, (int) rectF3.centerX(), this.f), iq1.k(2, (int) rectF3.centerY(), this.f));
                    this.f.draw(canvas);
                } else {
                    xd2Var = xd2Var2;
                    f6 = abs;
                    float measureText = svb.F2.measureText(C);
                    int length = C.length();
                    float f9 = length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f;
                    canvas.save();
                    canvas.scale(f9, f9, rectF3.centerX(), rectF3.centerY());
                    canvas.drawText(C, rectF3.centerX() - (measureText / f3), ul.M(4.0f) + x, svb.F2);
                    canvas.restore();
                }
                if (staticLayout5 != null && staticLayout4 != null) {
                    canvas.save();
                    canvas.translate(amVar.L0 + ul.M(10.0f), amVar.x() + ul.M(10.0f));
                    staticLayout5.draw(canvas);
                    canvas.translate(0.0f, ul.M(23.0f));
                    staticLayout4.draw(canvas);
                    canvas.restore();
                }
                if (f8 != 1.0f) {
                    svb.H2.setAlpha(alpha);
                    svb.I2.setAlpha(alpha2);
                    svb.F2.setAlpha(alpha3);
                    canvas.restore();
                }
                xd2 xd2Var3 = xd2Var;
                xd2Var3.m = f6;
                xd2Var3.l = C;
                xd2Var3.n = staticLayout5;
                xd2Var3.o = staticLayout4;
            } else {
                xd2Var2.l = null;
                xd2Var2.n = null;
                xd2Var2.o = null;
                qd2Var = qd2Var2;
                imageReceiver = imageReceiver2;
                f3 = 2.0f;
                f = 1.0f;
                f2 = 255.0f;
            }
            float f10 = amVar.G() ? f : amVar.i1;
            if (f10 > 0.0f) {
                if (amVar.E() || amVar.G()) {
                    int M = (int) (((amVar.N0 / f3) + amVar.L0) - ul.M(31.0f));
                    int M2 = (int) ((((amVar.O0 / f3) + amVar.M0) - ul.M(38.0f)) - ((f - n63.k.getInterpolation(f10)) * ul.M(16.0f)));
                    f27 f27Var = qd2Var.hc;
                    Drawable drawable2 = (Drawable) f27Var.c;
                    if (drawable2 == null) {
                        drawable2 = f10.e((Context) f27Var.b, R.drawable.livepin);
                        f27Var.c = drawable2;
                    }
                    mg0.s(M, M2, drawable2);
                    float f11 = f10 * 5.0f;
                    drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                    drawable2.draw(canvas);
                    ImageReceiver imageReceiver3 = imageReceiver;
                    imageReceiver3.i0(ul.M(5.0f) + M, ul.M(5.0f) + M2, ul.M(52.0f), ul.M(52.0f));
                    imageReceiver3.setAlpha(Math.min(1.0f, f11));
                    imageReceiver3.h(canvas, null);
                }
            }
        }
    }
}
