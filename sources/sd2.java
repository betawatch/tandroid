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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sd2 {
    public final od2 a;
    public int b;
    public cl2 c;
    public String d;
    public zuf e;
    public Drawable f;
    public int g = -1;

    public sd2(od2 od2Var) {
        this.a = od2Var;
    }

    public final void a(Canvas canvas) {
        od2 od2Var = this.a;
        cd2 cd2Var = od2Var.X0;
        w37 w37Var = od2Var.rc;
        Drawable drawable = (Drawable) w37Var.d;
        if (drawable == null) {
            drawable = h50.e((Context) w37Var.b, R.drawable.map_pin);
            w37Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int x = (int) mq1.x(cd2Var.Q0, intrinsicWidth, 2.0f, cd2Var.O0);
        int interpolation = (int) ((((cd2Var.R0 / 2.0f) - intrinsicHeight) + cd2Var.P0) - ((1.0f - h63.k.getInterpolation(cd2Var.l1)) * nm.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, cd2Var.l1 * 5.0f) * 255.0f));
        drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (cd2Var.l1 < 1.0f) {
            od2Var.invalidate();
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
        od2 od2Var;
        ImageReceiver imageReceiver;
        vd2 vd2Var;
        float f6;
        od2 od2Var2 = this.a;
        int i = od2Var2.g6;
        ImageReceiver imageReceiver2 = od2Var2.N7;
        vd2 vd2Var2 = od2Var2.Hb;
        RectF rectF2 = od2Var2.i4;
        cd2 cd2Var = od2Var2.X0;
        if (od2Var2.k3 != null) {
            if (od2Var2.W5.b4()) {
                aje.B2.setColor(aje.u0(aje.Qc, od2Var2.pc));
                aje.C2.setColor(aje.u0(od2Var2.K2() ? aje.wc : aje.vc, od2Var2.pc));
            } else {
                aje.B2.setColor(aje.u0(aje.Pc, od2Var2.pc));
                aje.C2.setColor(aje.u0(od2Var2.K2() ? aje.ue : aje.te, od2Var2.pc));
            }
            if (!(xa7.s1(od2Var2.W5.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                canvas.save();
                canvas.translate(cd2Var.O0 + nm.M(6.0f), cd2Var.w() + nm.M(8.0f));
                od2Var2.k3.draw(canvas);
                if (od2Var2.D3 != null) {
                    canvas.translate(0.0f, nm.M(21.0f));
                    od2Var2.D3.draw(canvas);
                }
                canvas.restore();
                return;
            }
            int w = (int) (cd2Var.w() + nm.M(30.0f));
            if (!od2Var2.n3 || vd2Var2.j) {
                od2Var2.ba = true;
                StaticLayout staticLayout = od2Var2.k3;
                StaticLayout staticLayout2 = od2Var2.D3;
                boolean z = false;
                if (vd2Var2.j) {
                    float f7 = vd2Var2.m;
                    String str = vd2Var2.l;
                    staticLayout = vd2Var2.n;
                    staticLayout2 = vd2Var2.o;
                    f = 255.0f;
                    abs = f7;
                    f3 = 1.0f - vd2Var2.N1;
                    C = str;
                    f2 = 2.0f;
                } else {
                    f = 255.0f;
                    if (xa7.s1(od2Var2.W5.k).period == Integer.MAX_VALUE) {
                        C = "";
                        f3 = 1.0f;
                        abs = 1.0f;
                        f2 = 2.0f;
                        z = true;
                    } else {
                        f2 = 2.0f;
                        C = ki6.C(Math.abs(xa7.s1(od2Var2.W5.k).period - (ConnectionsManager.getInstance(i).getCurrentTime() - od2Var2.W5.k.date)));
                        abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i).getCurrentTime() - od2Var2.W5.k.date) / xa7.s1(od2Var2.W5.k).period);
                        f3 = 1.0f;
                    }
                }
                f4 = 1.0f;
                float f8 = f3;
                rectF2.set(cd2Var.v() - nm.M(43.0f), w - nm.M(15.0f), cd2Var.v() - nm.M(13.0f), nm.M(15.0f) + w);
                if (od2Var2.W5.b4()) {
                    Paint paint = aje.f2;
                    int i2 = aje.Gb;
                    paint.setColor(aje.u0(i2, od2Var2.pc));
                    aje.z2.setColor(aje.u0(i2, od2Var2.pc));
                } else {
                    Paint paint2 = aje.f2;
                    int i3 = aje.od;
                    paint2.setColor(aje.u0(i3, od2Var2.pc));
                    aje.z2.setColor(aje.u0(i3, od2Var2.pc));
                }
                int alpha = aje.B2.getAlpha();
                int alpha2 = aje.C2.getAlpha();
                int alpha3 = aje.z2.getAlpha();
                if (f8 != 1.0f) {
                    f5 = 50.0f;
                    rectF = rectF2;
                    aje.B2.setAlpha((int) (alpha * f8));
                    aje.C2.setAlpha((int) (alpha2 * f8));
                    aje.z2.setAlpha((int) (alpha3 * f8));
                    canvas.save();
                    canvas.translate(0.0f, (-nm.M(50.0f)) * vd2Var2.N1);
                } else {
                    rectF = rectF2;
                    f5 = 50.0f;
                }
                aje.f2.setAlpha((int) (f8 * f5));
                StaticLayout staticLayout3 = staticLayout;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), nm.M(15.0f), aje.f2);
                aje.f2.setAlpha((int) (f8 * f));
                StaticLayout staticLayout4 = staticLayout2;
                od2Var = od2Var2;
                imageReceiver = imageReceiver2;
                RectF rectF3 = rectF;
                canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, aje.f2);
                if (z) {
                    if (this.f == null) {
                        this.f = od2Var.getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
                    }
                    if (aje.z2.getColor() != this.g) {
                        Drawable drawable = this.f;
                        int color = aje.z2.getColor();
                        this.g = color;
                        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                    }
                    vd2Var = vd2Var2;
                    f6 = abs;
                    this.f.setBounds(mq1.z(2, (int) rectF3.centerX(), this.f), mq1.y(2, (int) rectF3.centerY(), this.f), mq1.w(2, (int) rectF3.centerX(), this.f), mq1.j(2, (int) rectF3.centerY(), this.f));
                    this.f.draw(canvas);
                } else {
                    vd2Var = vd2Var2;
                    f6 = abs;
                    float measureText = aje.z2.measureText(C);
                    int length = C.length();
                    float f9 = length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f;
                    canvas.save();
                    canvas.scale(f9, f9, rectF3.centerX(), rectF3.centerY());
                    canvas.drawText(C, rectF3.centerX() - (measureText / f2), nm.M(4.0f) + w, aje.z2);
                    canvas.restore();
                }
                if (staticLayout3 != null && staticLayout4 != null) {
                    canvas.save();
                    canvas.translate(cd2Var.O0 + nm.M(10.0f), cd2Var.w() + nm.M(10.0f));
                    staticLayout3.draw(canvas);
                    canvas.translate(0.0f, nm.M(23.0f));
                    staticLayout4.draw(canvas);
                    canvas.restore();
                }
                if (f8 != 1.0f) {
                    aje.B2.setAlpha(alpha);
                    aje.C2.setAlpha(alpha2);
                    aje.z2.setAlpha(alpha3);
                    canvas.restore();
                }
                vd2 vd2Var3 = vd2Var;
                vd2Var3.m = f6;
                vd2Var3.l = C;
                vd2Var3.n = staticLayout3;
                vd2Var3.o = staticLayout4;
            } else {
                vd2Var2.l = null;
                vd2Var2.n = null;
                vd2Var2.o = null;
                od2Var = od2Var2;
                imageReceiver = imageReceiver2;
                f4 = 1.0f;
                f2 = 2.0f;
                f = 255.0f;
            }
            float f10 = cd2Var.F() ? f4 : cd2Var.l1;
            if (f10 > 0.0f) {
                if (cd2Var.D() || cd2Var.F()) {
                    int M = (int) (((cd2Var.Q0 / f2) + cd2Var.O0) - nm.M(31.0f));
                    int M2 = (int) ((((cd2Var.R0 / f2) + cd2Var.P0) - nm.M(38.0f)) - ((f4 - h63.k.getInterpolation(f10)) * nm.M(16.0f)));
                    w37 w37Var = od2Var.rc;
                    Drawable drawable2 = (Drawable) w37Var.c;
                    if (drawable2 == null) {
                        drawable2 = h50.e((Context) w37Var.b, R.drawable.livepin);
                        w37Var.c = drawable2;
                    }
                    hh0.r(M, M2, drawable2);
                    float f11 = f10 * 5.0f;
                    drawable2.setAlpha((int) (Math.min(f4, f11) * f));
                    drawable2.draw(canvas);
                    ImageReceiver imageReceiver3 = imageReceiver;
                    imageReceiver3.g0(nm.M(5.0f) + M, nm.M(5.0f) + M2, nm.M(52.0f), nm.M(52.0f));
                    imageReceiver3.setAlpha(Math.min(1.0f, f11));
                    imageReceiver3.g(canvas);
                }
            }
        }
    }
}
