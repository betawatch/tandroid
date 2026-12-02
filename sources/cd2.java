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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class cd2 {
    public final yc2 a;
    public int b;
    public lk2 c;
    public String d;
    public c3d e;
    public Drawable f;
    public int g = -1;

    public cd2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    public final void a(Canvas canvas) {
        yc2 yc2Var = this.a;
        ml mlVar = yc2Var.U0;
        u07 u07Var = yc2Var.fc;
        Drawable drawable = (Drawable) u07Var.d;
        if (drawable == null) {
            drawable = m00.e((Context) u07Var.b, R.drawable.map_pin);
            u07Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int z = (int) pp1.z(mlVar.N0, intrinsicWidth, 2.0f, mlVar.L0);
        int interpolation = (int) ((((mlVar.O0 / 2.0f) - intrinsicHeight) + mlVar.M0) - ((1.0f - q53.k.getInterpolation(mlVar.i1)) * gl.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, mlVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(z, interpolation, intrinsicWidth + z, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (mlVar.i1 < 1.0f) {
            yc2Var.invalidate();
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
        yc2 yc2Var;
        ImageReceiver imageReceiver;
        fd2 fd2Var;
        float f6;
        yc2 yc2Var2 = this.a;
        int i = yc2Var2.a6;
        ImageReceiver imageReceiver2 = yc2Var2.F7;
        fd2 fd2Var2 = yc2Var2.vb;
        RectF rectF2 = yc2Var2.c4;
        ml mlVar = yc2Var2.U0;
        if (yc2Var2.e3 != null) {
            if (yc2Var2.Q5.O3()) {
                etb.H2.setColor(etb.v0(etb.Wc, yc2Var2.dc));
                etb.I2.setColor(etb.v0(yc2Var2.A2() ? etb.Cc : etb.Bc, yc2Var2.dc));
            } else {
                etb.H2.setColor(etb.v0(etb.Vc, yc2Var2.dc));
                etb.I2.setColor(etb.v0(yc2Var2.A2() ? etb.Ae : etb.ze, yc2Var2.dc));
            }
            if (!(z77.n1(yc2Var2.Q5.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                canvas.save();
                canvas.translate(mlVar.L0 + gl.M(6.0f), mlVar.x() + gl.M(8.0f));
                yc2Var2.e3.draw(canvas);
                if (yc2Var2.x3 != null) {
                    canvas.translate(0.0f, gl.M(21.0f));
                    yc2Var2.x3.draw(canvas);
                }
                canvas.restore();
                return;
            }
            int x = (int) (mlVar.x() + gl.M(30.0f));
            if (!yc2Var2.h3 || fd2Var2.j) {
                yc2Var2.T9 = true;
                StaticLayout staticLayout = yc2Var2.e3;
                StaticLayout staticLayout2 = yc2Var2.x3;
                f = 1.0f;
                boolean z = false;
                if (fd2Var2.j) {
                    float f7 = fd2Var2.m;
                    String str = fd2Var2.l;
                    staticLayout = fd2Var2.n;
                    StaticLayout staticLayout3 = fd2Var2.o;
                    f2 = 255.0f;
                    abs = f7;
                    f4 = 1.0f - fd2Var2.L1;
                    C = str;
                    staticLayout2 = staticLayout3;
                    f3 = 2.0f;
                } else {
                    f2 = 255.0f;
                    if (z77.n1(yc2Var2.Q5.k).period == Integer.MAX_VALUE) {
                        C = "";
                        f4 = 1.0f;
                        abs = 1.0f;
                        f3 = 2.0f;
                        z = true;
                    } else {
                        f3 = 2.0f;
                        C = ue6.C(Math.abs(z77.n1(yc2Var2.Q5.k).period - (ConnectionsManager.getInstance(i).getCurrentTime() - yc2Var2.Q5.k.date)));
                        abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i).getCurrentTime() - yc2Var2.Q5.k.date) / z77.n1(yc2Var2.Q5.k).period);
                        f4 = 1.0f;
                    }
                }
                float f8 = f4;
                rectF2.set(mlVar.w() - gl.M(43.0f), x - gl.M(15.0f), mlVar.w() - gl.M(13.0f), gl.M(15.0f) + x);
                if (yc2Var2.Q5.O3()) {
                    Paint paint = etb.l2;
                    int i2 = etb.Mb;
                    paint.setColor(etb.v0(i2, yc2Var2.dc));
                    etb.F2.setColor(etb.v0(i2, yc2Var2.dc));
                } else {
                    Paint paint2 = etb.l2;
                    int i3 = etb.ud;
                    paint2.setColor(etb.v0(i3, yc2Var2.dc));
                    etb.F2.setColor(etb.v0(i3, yc2Var2.dc));
                }
                int alpha = etb.H2.getAlpha();
                int alpha2 = etb.I2.getAlpha();
                int alpha3 = etb.F2.getAlpha();
                if (f8 != 1.0f) {
                    f5 = 50.0f;
                    rectF = rectF2;
                    etb.H2.setAlpha((int) (alpha * f8));
                    etb.I2.setAlpha((int) (alpha2 * f8));
                    etb.F2.setAlpha((int) (alpha3 * f8));
                    canvas.save();
                    canvas.translate(0.0f, (-gl.M(50.0f)) * fd2Var2.L1);
                } else {
                    rectF = rectF2;
                    f5 = 50.0f;
                }
                etb.l2.setAlpha((int) (f8 * f5));
                StaticLayout staticLayout4 = staticLayout2;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), gl.M(15.0f), etb.l2);
                etb.l2.setAlpha((int) (f8 * f2));
                StaticLayout staticLayout5 = staticLayout;
                yc2Var = yc2Var2;
                imageReceiver = imageReceiver2;
                RectF rectF3 = rectF;
                canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, etb.l2);
                if (z) {
                    if (this.f == null) {
                        this.f = yc2Var.getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
                    }
                    if (etb.F2.getColor() != this.g) {
                        Drawable drawable = this.f;
                        int color = etb.F2.getColor();
                        this.g = color;
                        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                    }
                    fd2Var = fd2Var2;
                    f6 = abs;
                    this.f.setBounds(pp1.A(2, (int) rectF3.centerX(), this.f), pp1.y(2, (int) rectF3.centerY(), this.f), pp1.w(2, (int) rectF3.centerX(), this.f), pp1.i(2, (int) rectF3.centerY(), this.f));
                    this.f.draw(canvas);
                } else {
                    fd2Var = fd2Var2;
                    f6 = abs;
                    float measureText = etb.F2.measureText(C);
                    int length = C.length();
                    float f9 = length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f;
                    canvas.save();
                    canvas.scale(f9, f9, rectF3.centerX(), rectF3.centerY());
                    canvas.drawText(C, rectF3.centerX() - (measureText / f3), gl.M(4.0f) + x, etb.F2);
                    canvas.restore();
                }
                if (staticLayout5 != null && staticLayout4 != null) {
                    canvas.save();
                    canvas.translate(mlVar.L0 + gl.M(10.0f), mlVar.x() + gl.M(10.0f));
                    staticLayout5.draw(canvas);
                    canvas.translate(0.0f, gl.M(23.0f));
                    staticLayout4.draw(canvas);
                    canvas.restore();
                }
                if (f8 != 1.0f) {
                    etb.H2.setAlpha(alpha);
                    etb.I2.setAlpha(alpha2);
                    etb.F2.setAlpha(alpha3);
                    canvas.restore();
                }
                fd2 fd2Var3 = fd2Var;
                fd2Var3.m = f6;
                fd2Var3.l = C;
                fd2Var3.n = staticLayout5;
                fd2Var3.o = staticLayout4;
            } else {
                fd2Var2.l = null;
                fd2Var2.n = null;
                fd2Var2.o = null;
                yc2Var = yc2Var2;
                imageReceiver = imageReceiver2;
                f3 = 2.0f;
                f = 1.0f;
                f2 = 255.0f;
            }
            float f10 = mlVar.G() ? f : mlVar.i1;
            if (f10 > 0.0f) {
                if (mlVar.E() || mlVar.G()) {
                    int M = (int) (((mlVar.N0 / f3) + mlVar.L0) - gl.M(31.0f));
                    int M2 = (int) ((((mlVar.O0 / f3) + mlVar.M0) - gl.M(38.0f)) - ((f - q53.k.getInterpolation(f10)) * gl.M(16.0f)));
                    u07 u07Var = yc2Var.fc;
                    Drawable drawable2 = (Drawable) u07Var.c;
                    if (drawable2 == null) {
                        drawable2 = m00.e((Context) u07Var.b, R.drawable.livepin);
                        u07Var.c = drawable2;
                    }
                    tf0.s(M, M2, drawable2);
                    float f11 = f10 * 5.0f;
                    drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                    drawable2.draw(canvas);
                    ImageReceiver imageReceiver3 = imageReceiver;
                    imageReceiver3.i0(gl.M(5.0f) + M, gl.M(5.0f) + M2, gl.M(52.0f), gl.M(52.0f));
                    imageReceiver3.setAlpha(Math.min(1.0f, f11));
                    imageReceiver3.h(canvas, null);
                }
            }
        }
    }
}
