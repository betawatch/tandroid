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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lc2 {
    public String a;
    public int b;
    public int c = -1;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public lc2(hc2 hc2Var) {
        this.d = hc2Var;
    }

    public final void a(Canvas canvas) {
        hc2 hc2Var = (hc2) this.d;
        vb2 vb2Var = hc2Var.X0;
        f17 f17Var = hc2Var.Fc;
        Drawable drawable = (Drawable) f17Var.d;
        if (drawable == null) {
            drawable = c50.e((Context) f17Var.b, R.drawable.map_pin);
            f17Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int x = (int) vp1.x(vb2Var.Q0, intrinsicWidth, 2.0f, vb2Var.O0);
        int interpolation = (int) ((((vb2Var.R0 / 2.0f) - intrinsicHeight) + vb2Var.P0) - ((1.0f - t43.k.getInterpolation(vb2Var.l1)) * pm.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, vb2Var.l1 * 5.0f) * 255.0f));
        drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (vb2Var.l1 < 1.0f) {
            hc2Var.invalidate();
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
        hc2 hc2Var;
        ImageReceiver imageReceiver;
        nc2 nc2Var;
        float f6;
        hc2 hc2Var2 = (hc2) this.d;
        int i = hc2Var2.g6;
        ImageReceiver imageReceiver2 = hc2Var2.N7;
        nc2 nc2Var2 = hc2Var2.Vb;
        RectF rectF2 = hc2Var2.i4;
        vb2 vb2Var = hc2Var2.X0;
        if (hc2Var2.k3 != null) {
            if (hc2Var2.W5.c4()) {
                ave.B2.setColor(ave.u0(ave.Qc, hc2Var2.Dc));
                ave.C2.setColor(ave.u0(hc2Var2.M2() ? ave.wc : ave.vc, hc2Var2.Dc));
            } else {
                ave.B2.setColor(ave.u0(ave.Pc, hc2Var2.Dc));
                ave.C2.setColor(ave.u0(hc2Var2.M2() ? ave.ue : ave.te, hc2Var2.Dc));
            }
            if (!(z77.s1(hc2Var2.W5.k) instanceof yfc)) {
                canvas.save();
                canvas.translate(vb2Var.O0 + pm.M(6.0f), vb2Var.w() + pm.M(8.0f));
                hc2Var2.k3.draw(canvas);
                if (hc2Var2.D3 != null) {
                    canvas.translate(0.0f, pm.M(21.0f));
                    hc2Var2.D3.draw(canvas);
                }
                canvas.restore();
                return;
            }
            int w = (int) (vb2Var.w() + pm.M(30.0f));
            if (!hc2Var2.n3 || nc2Var2.j) {
                hc2Var2.oa = true;
                StaticLayout staticLayout = hc2Var2.k3;
                StaticLayout staticLayout2 = hc2Var2.D3;
                boolean z = false;
                if (nc2Var2.j) {
                    float f7 = nc2Var2.m;
                    String str = nc2Var2.l;
                    staticLayout = nc2Var2.n;
                    staticLayout2 = nc2Var2.o;
                    f = 255.0f;
                    abs = f7;
                    f3 = 1.0f - nc2Var2.N1;
                    C = str;
                    f2 = 2.0f;
                } else {
                    f = 255.0f;
                    if (z77.s1(hc2Var2.W5.k).period == Integer.MAX_VALUE) {
                        C = "";
                        f3 = 1.0f;
                        abs = 1.0f;
                        f2 = 2.0f;
                        z = true;
                    } else {
                        f2 = 2.0f;
                        C = rf6.C(Math.abs(z77.s1(hc2Var2.W5.k).period - (ConnectionsManager.getInstance(i).getCurrentTime() - hc2Var2.W5.k.date)));
                        abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i).getCurrentTime() - hc2Var2.W5.k.date) / z77.s1(hc2Var2.W5.k).period);
                        f3 = 1.0f;
                    }
                }
                f4 = 1.0f;
                float f8 = f3;
                rectF2.set(vb2Var.v() - pm.M(43.0f), w - pm.M(15.0f), vb2Var.v() - pm.M(13.0f), pm.M(15.0f) + w);
                if (hc2Var2.W5.c4()) {
                    Paint paint = ave.f2;
                    int i2 = ave.Gb;
                    paint.setColor(ave.u0(i2, hc2Var2.Dc));
                    ave.z2.setColor(ave.u0(i2, hc2Var2.Dc));
                } else {
                    Paint paint2 = ave.f2;
                    int i3 = ave.od;
                    paint2.setColor(ave.u0(i3, hc2Var2.Dc));
                    ave.z2.setColor(ave.u0(i3, hc2Var2.Dc));
                }
                int alpha = ave.B2.getAlpha();
                int alpha2 = ave.C2.getAlpha();
                int alpha3 = ave.z2.getAlpha();
                if (f8 != 1.0f) {
                    f5 = 50.0f;
                    rectF = rectF2;
                    ave.B2.setAlpha((int) (alpha * f8));
                    ave.C2.setAlpha((int) (alpha2 * f8));
                    ave.z2.setAlpha((int) (alpha3 * f8));
                    canvas.save();
                    canvas.translate(0.0f, (-pm.M(50.0f)) * nc2Var2.N1);
                } else {
                    rectF = rectF2;
                    f5 = 50.0f;
                }
                ave.f2.setAlpha((int) (f8 * f5));
                StaticLayout staticLayout3 = staticLayout;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), pm.M(15.0f), ave.f2);
                ave.f2.setAlpha((int) (f8 * f));
                StaticLayout staticLayout4 = staticLayout2;
                hc2Var = hc2Var2;
                imageReceiver = imageReceiver2;
                RectF rectF3 = rectF;
                canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, ave.f2);
                if (z) {
                    if (((Drawable) this.g) == null) {
                        this.g = hc2Var.getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
                    }
                    if (ave.z2.getColor() != this.c) {
                        Drawable drawable = (Drawable) this.g;
                        int color = ave.z2.getColor();
                        this.c = color;
                        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                    }
                    nc2Var = nc2Var2;
                    f6 = abs;
                    ((Drawable) this.g).setBounds(vp1.z(2, (int) rectF3.centerX(), (Drawable) this.g), vp1.y(2, (int) rectF3.centerY(), (Drawable) this.g), vp1.w(2, (int) rectF3.centerX(), (Drawable) this.g), vp1.j(2, (int) rectF3.centerY(), (Drawable) this.g));
                    ((Drawable) this.g).draw(canvas);
                } else {
                    nc2Var = nc2Var2;
                    f6 = abs;
                    float measureText = ave.z2.measureText(C);
                    int length = C.length();
                    float f9 = length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f;
                    canvas.save();
                    canvas.scale(f9, f9, rectF3.centerX(), rectF3.centerY());
                    canvas.drawText(C, rectF3.centerX() - (measureText / f2), pm.M(4.0f) + w, ave.z2);
                    canvas.restore();
                }
                if (staticLayout3 != null && staticLayout4 != null) {
                    canvas.save();
                    canvas.translate(vb2Var.O0 + pm.M(10.0f), vb2Var.w() + pm.M(10.0f));
                    staticLayout3.draw(canvas);
                    canvas.translate(0.0f, pm.M(23.0f));
                    staticLayout4.draw(canvas);
                    canvas.restore();
                }
                if (f8 != 1.0f) {
                    ave.B2.setAlpha(alpha);
                    ave.C2.setAlpha(alpha2);
                    ave.z2.setAlpha(alpha3);
                    canvas.restore();
                }
                nc2 nc2Var3 = nc2Var;
                nc2Var3.m = f6;
                nc2Var3.l = C;
                nc2Var3.n = staticLayout3;
                nc2Var3.o = staticLayout4;
            } else {
                nc2Var2.l = null;
                nc2Var2.n = null;
                nc2Var2.o = null;
                hc2Var = hc2Var2;
                imageReceiver = imageReceiver2;
                f4 = 1.0f;
                f2 = 2.0f;
                f = 255.0f;
            }
            float f10 = vb2Var.F() ? f4 : vb2Var.l1;
            if (f10 > 0.0f) {
                if (vb2Var.D() || vb2Var.F()) {
                    int M = (int) (((vb2Var.Q0 / f2) + vb2Var.O0) - pm.M(31.0f));
                    int M2 = (int) ((((vb2Var.R0 / f2) + vb2Var.P0) - pm.M(38.0f)) - ((f4 - t43.k.getInterpolation(f10)) * pm.M(16.0f)));
                    f17 f17Var = hc2Var.Fc;
                    Drawable drawable2 = (Drawable) f17Var.c;
                    if (drawable2 == null) {
                        drawable2 = c50.e((Context) f17Var.b, R.drawable.livepin);
                        f17Var.c = drawable2;
                    }
                    bh0.q(M, M2, drawable2);
                    float f11 = f10 * 5.0f;
                    drawable2.setAlpha((int) (Math.min(f4, f11) * f));
                    drawable2.draw(canvas);
                    ImageReceiver imageReceiver3 = imageReceiver;
                    imageReceiver3.g0(pm.M(5.0f) + M, pm.M(5.0f) + M2, pm.M(52.0f), pm.M(52.0f));
                    imageReceiver3.setAlpha(Math.min(1.0f, f11));
                    imageReceiver3.g(canvas);
                }
            }
        }
    }
}
