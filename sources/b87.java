// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class b87 implements stb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final /* synthetic */ t18 f;

    public b87(t18 t18Var) {
        this.f = t18Var;
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.b = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.c = textPaint3;
        new Paint(3);
        this.d = new Paint(3);
        Paint paint = new Paint(3);
        this.e = paint;
        textPaint.setTextSize(ol.M(Math.max(16, mka.R0) - 2));
        textPaint2.setTextSize(ol.M(Math.max(16, mka.R0) - 2));
        textPaint3.setTextSize(ol.M(15.0f));
        textPaint3.setTypeface(ol.o());
        paint.setColor(352321536);
    }

    @Override // stb
    public final boolean b() {
        return this.f.D0;
    }

    @Override // stb
    public final void c(float f, float f2, int i, int i2) {
        xtb.q(f, f2, i, i2);
    }

    @Override // stb
    public final ColorFilter d() {
        return xtb.v3;
    }

    @Override // stb
    public final Paint e(String str) {
        str.getClass();
        switch (str) {
            case "paintChatActionText2":
                return this.b;
            case "paintChatBotButton":
                return this.c;
            case "paintChatActionBackgroundDarken":
                return this.e;
            case "paintChatActionBackgroundSelected":
                return this.d;
            case "paintChatActionText":
                return this.a;
            default:
                return xtb.T0(str);
        }
    }

    @Override // stb
    public final boolean f() {
        return mka.C0;
    }

    @Override // stb
    public final int g(int i) {
        return i(i);
    }

    @Override // stb
    public final Drawable getDrawable(String str) {
        t18 t18Var = this.f;
        b87 b87Var = t18Var.F0;
        if (str.equals("drawableMsgIn")) {
            s77 s77Var = t18Var.G0;
            if (s77Var != null) {
                return s77Var;
            }
            s77 s77Var2 = new s77(0, false, false, b87Var);
            t18Var.G0 = s77Var2;
            return s77Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            s77 s77Var3 = t18Var.H0;
            if (s77Var3 != null) {
                return s77Var3;
            }
            s77 s77Var4 = new s77(0, false, true, b87Var);
            t18Var.H0 = s77Var4;
            return s77Var4;
        }
        if (str.equals("drawableMsgOut")) {
            s77 s77Var5 = t18Var.I0;
            if (s77Var5 != null) {
                return s77Var5;
            }
            s77 s77Var6 = new s77(0, true, false, b87Var);
            t18Var.I0 = s77Var6;
            return s77Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            s77 s77Var7 = t18Var.J0;
            if (s77Var7 != null) {
                return s77Var7;
            }
            s77 s77Var8 = new s77(0, true, true, b87Var);
            t18Var.J0 = s77Var8;
            return s77Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            s77 s77Var9 = t18Var.K0;
            if (s77Var9 == null) {
                s77Var9 = new s77(1, false, false, b87Var);
                t18Var.K0 = s77Var9;
            }
            s77Var9.invalidateSelf();
            return t18Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            s77 s77Var10 = t18Var.L0;
            if (s77Var10 != null) {
                return s77Var10;
            }
            s77 s77Var11 = new s77(1, false, true, b87Var);
            t18Var.L0 = s77Var11;
            return s77Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            s77 s77Var12 = t18Var.M0;
            if (s77Var12 != null) {
                return s77Var12;
            }
            s77 s77Var13 = new s77(1, true, false, b87Var);
            t18Var.M0 = s77Var13;
            return s77Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return xtb.P0(str);
        }
        s77 s77Var14 = t18Var.N0;
        if (s77Var14 != null) {
            return s77Var14;
        }
        s77 s77Var15 = new s77(1, true, true, b87Var);
        t18Var.N0 = s77Var15;
        return s77Var15;
    }

    @Override // stb
    public final boolean h() {
        return false;
    }

    @Override // stb
    public final int i(int i) {
        return this.f.E0.get(i, xtb.w0(null, i, false));
    }

    @Override // stb
    public final int k(int i) {
        return i(i);
    }

    @Override // stb
    public final void j(int i, int i2) {
    }
}
