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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rb2 implements mc6 {
    public String a;
    public int b;
    public int c = -1;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public rb2(nb2 nb2Var) {
        this.d = nb2Var;
    }

    @Override // mc6
    public final void a(String str) {
        int i = this.c;
        i5b i5bVar = (i5b) this.d;
        String str2 = this.a;
        int i2 = this.b;
        j5b j5bVar = (j5b) this.h;
        if (i2 != j5bVar.P || j5bVar.i) {
            return;
        }
        j5bVar.Q = false;
        j5bVar.O = null;
        String str3 = str == null ? str2 : d3i.g(str, false, null).text;
        if (str3 != null) {
            str2 = str3;
        }
        i5bVar.a.put((String) this.e, str2.replace('\n', ' ').trim());
        z4b z4bVar = (z4b) j5bVar.t.get(Integer.valueOf(i));
        if (z4bVar != null) {
            j5bVar.b(i, z4bVar, i5bVar);
        }
        if (((String) this.f).equals(j5bVar.L)) {
            j5bVar.s();
        }
        j5bVar.q();
    }

    public final void c(Canvas canvas) {
        nb2 nb2Var = (nb2) this.d;
        bb2 bb2Var = nb2Var.X0;
        yy6 yy6Var = nb2Var.Fc;
        Drawable drawable = (Drawable) yy6Var.d;
        if (drawable == null) {
            drawable = b50.e((Context) yy6Var.b, R.drawable.map_pin);
            yy6Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int x = (int) op1.x(bb2Var.Q0, intrinsicWidth, 2.0f, bb2Var.O0);
        int interpolation = (int) ((((bb2Var.R0 / 2.0f) - intrinsicHeight) + bb2Var.P0) - ((1.0f - q33.k.getInterpolation(bb2Var.l1)) * pm.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, bb2Var.l1 * 5.0f) * 255.0f));
        drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (bb2Var.l1 < 1.0f) {
            nb2Var.invalidate();
        }
    }

    public final void d(Canvas canvas) {
        float f;
        float f2;
        String C;
        float abs;
        float f3;
        float f4;
        RectF rectF;
        float f5;
        nb2 nb2Var;
        ImageReceiver imageReceiver;
        tb2 tb2Var;
        float f6;
        nb2 nb2Var2 = (nb2) this.d;
        int i = nb2Var2.g6;
        ImageReceiver imageReceiver2 = nb2Var2.N7;
        tb2 tb2Var2 = nb2Var2.Vb;
        RectF rectF2 = nb2Var2.i4;
        bb2 bb2Var = nb2Var2.X0;
        if (nb2Var2.k3 != null) {
            if (nb2Var2.W5.c4()) {
                eve.B2.setColor(eve.u0(eve.Qc, nb2Var2.Dc));
                eve.C2.setColor(eve.u0(nb2Var2.M2() ? eve.wc : eve.vc, nb2Var2.Dc));
            } else {
                eve.B2.setColor(eve.u0(eve.Pc, nb2Var2.Dc));
                eve.C2.setColor(eve.u0(nb2Var2.M2() ? eve.ue : eve.te, nb2Var2.Dc));
            }
            if (!(n57.s1(nb2Var2.W5.k) instanceof qec)) {
                canvas.save();
                canvas.translate(bb2Var.O0 + pm.M(6.0f), bb2Var.w() + pm.M(8.0f));
                nb2Var2.k3.draw(canvas);
                if (nb2Var2.D3 != null) {
                    canvas.translate(0.0f, pm.M(21.0f));
                    nb2Var2.D3.draw(canvas);
                }
                canvas.restore();
                return;
            }
            int w = (int) (bb2Var.w() + pm.M(30.0f));
            if (!nb2Var2.n3 || tb2Var2.j) {
                nb2Var2.oa = true;
                StaticLayout staticLayout = nb2Var2.k3;
                StaticLayout staticLayout2 = nb2Var2.D3;
                boolean z = false;
                if (tb2Var2.j) {
                    float f7 = tb2Var2.m;
                    String str = tb2Var2.l;
                    staticLayout = tb2Var2.n;
                    staticLayout2 = tb2Var2.o;
                    f = 255.0f;
                    abs = f7;
                    f3 = 1.0f - tb2Var2.N1;
                    C = str;
                    f2 = 2.0f;
                } else {
                    f = 255.0f;
                    if (n57.s1(nb2Var2.W5.k).period == Integer.MAX_VALUE) {
                        C = "";
                        f3 = 1.0f;
                        abs = 1.0f;
                        f2 = 2.0f;
                        z = true;
                    } else {
                        f2 = 2.0f;
                        C = md6.C(Math.abs(n57.s1(nb2Var2.W5.k).period - (ConnectionsManager.getInstance(i).getCurrentTime() - nb2Var2.W5.k.date)));
                        abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i).getCurrentTime() - nb2Var2.W5.k.date) / n57.s1(nb2Var2.W5.k).period);
                        f3 = 1.0f;
                    }
                }
                f4 = 1.0f;
                float f8 = f3;
                rectF2.set(bb2Var.v() - pm.M(43.0f), w - pm.M(15.0f), bb2Var.v() - pm.M(13.0f), pm.M(15.0f) + w);
                if (nb2Var2.W5.c4()) {
                    Paint paint = eve.f2;
                    int i2 = eve.Gb;
                    paint.setColor(eve.u0(i2, nb2Var2.Dc));
                    eve.z2.setColor(eve.u0(i2, nb2Var2.Dc));
                } else {
                    Paint paint2 = eve.f2;
                    int i3 = eve.od;
                    paint2.setColor(eve.u0(i3, nb2Var2.Dc));
                    eve.z2.setColor(eve.u0(i3, nb2Var2.Dc));
                }
                int alpha = eve.B2.getAlpha();
                int alpha2 = eve.C2.getAlpha();
                int alpha3 = eve.z2.getAlpha();
                if (f8 != 1.0f) {
                    f5 = 50.0f;
                    rectF = rectF2;
                    eve.B2.setAlpha((int) (alpha * f8));
                    eve.C2.setAlpha((int) (alpha2 * f8));
                    eve.z2.setAlpha((int) (alpha3 * f8));
                    canvas.save();
                    canvas.translate(0.0f, (-pm.M(50.0f)) * tb2Var2.N1);
                } else {
                    rectF = rectF2;
                    f5 = 50.0f;
                }
                eve.f2.setAlpha((int) (f8 * f5));
                StaticLayout staticLayout3 = staticLayout;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), pm.M(15.0f), eve.f2);
                eve.f2.setAlpha((int) (f8 * f));
                StaticLayout staticLayout4 = staticLayout2;
                nb2Var = nb2Var2;
                imageReceiver = imageReceiver2;
                RectF rectF3 = rectF;
                canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, eve.f2);
                if (z) {
                    if (((Drawable) this.h) == null) {
                        this.h = nb2Var.getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
                    }
                    if (eve.z2.getColor() != this.c) {
                        Drawable drawable = (Drawable) this.h;
                        int color = eve.z2.getColor();
                        this.c = color;
                        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                    }
                    tb2Var = tb2Var2;
                    f6 = abs;
                    ((Drawable) this.h).setBounds(op1.z(2, (int) rectF3.centerX(), (Drawable) this.h), op1.y(2, (int) rectF3.centerY(), (Drawable) this.h), op1.w(2, (int) rectF3.centerX(), (Drawable) this.h), op1.j(2, (int) rectF3.centerY(), (Drawable) this.h));
                    ((Drawable) this.h).draw(canvas);
                } else {
                    tb2Var = tb2Var2;
                    f6 = abs;
                    float measureText = eve.z2.measureText(C);
                    int length = C.length();
                    float f9 = length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f;
                    canvas.save();
                    canvas.scale(f9, f9, rectF3.centerX(), rectF3.centerY());
                    canvas.drawText(C, rectF3.centerX() - (measureText / f2), pm.M(4.0f) + w, eve.z2);
                    canvas.restore();
                }
                if (staticLayout3 != null && staticLayout4 != null) {
                    canvas.save();
                    canvas.translate(bb2Var.O0 + pm.M(10.0f), bb2Var.w() + pm.M(10.0f));
                    staticLayout3.draw(canvas);
                    canvas.translate(0.0f, pm.M(23.0f));
                    staticLayout4.draw(canvas);
                    canvas.restore();
                }
                if (f8 != 1.0f) {
                    eve.B2.setAlpha(alpha);
                    eve.C2.setAlpha(alpha2);
                    eve.z2.setAlpha(alpha3);
                    canvas.restore();
                }
                tb2 tb2Var3 = tb2Var;
                tb2Var3.m = f6;
                tb2Var3.l = C;
                tb2Var3.n = staticLayout3;
                tb2Var3.o = staticLayout4;
            } else {
                tb2Var2.l = null;
                tb2Var2.n = null;
                tb2Var2.o = null;
                nb2Var = nb2Var2;
                imageReceiver = imageReceiver2;
                f4 = 1.0f;
                f2 = 2.0f;
                f = 255.0f;
            }
            float f10 = bb2Var.F() ? f4 : bb2Var.l1;
            if (f10 > 0.0f) {
                if (bb2Var.D() || bb2Var.F()) {
                    int M = (int) (((bb2Var.Q0 / f2) + bb2Var.O0) - pm.M(31.0f));
                    int M2 = (int) ((((bb2Var.R0 / f2) + bb2Var.P0) - pm.M(38.0f)) - ((f4 - q33.k.getInterpolation(f10)) * pm.M(16.0f)));
                    yy6 yy6Var = nb2Var.Fc;
                    Drawable drawable2 = (Drawable) yy6Var.c;
                    if (drawable2 == null) {
                        drawable2 = b50.e((Context) yy6Var.b, R.drawable.livepin);
                        yy6Var.c = drawable2;
                    }
                    ah0.q(M, M2, drawable2);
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

    @Override // mc6
    public final void b(String str) {
    }
}
