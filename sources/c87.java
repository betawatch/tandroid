// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class c87 implements stb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final /* synthetic */ t18 f;

    public c87(t18 t18Var) {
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
        textPaint.setTextSize(pl.M(Math.max(16, mka.R0) - 2));
        textPaint2.setTextSize(pl.M(Math.max(16, mka.R0) - 2));
        textPaint3.setTextSize(pl.M(15.0f));
        textPaint3.setTypeface(pl.o());
        paint.setColor(352321536);
    }

    @Override // stb
    public final boolean b() {
        return this.f.D0;
    }

    @Override // stb
    public final void c(float f, float f2, int i, int i2) {
        wtb.q(f, f2, i, i2);
    }

    @Override // stb
    public final ColorFilter d() {
        return wtb.v3;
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
                return wtb.T0(str);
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
        c87 c87Var = t18Var.F0;
        if (str.equals("drawableMsgIn")) {
            t77 t77Var = t18Var.G0;
            if (t77Var != null) {
                return t77Var;
            }
            t77 t77Var2 = new t77(0, false, false, c87Var);
            t18Var.G0 = t77Var2;
            return t77Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            t77 t77Var3 = t18Var.H0;
            if (t77Var3 != null) {
                return t77Var3;
            }
            t77 t77Var4 = new t77(0, false, true, c87Var);
            t18Var.H0 = t77Var4;
            return t77Var4;
        }
        if (str.equals("drawableMsgOut")) {
            t77 t77Var5 = t18Var.I0;
            if (t77Var5 != null) {
                return t77Var5;
            }
            t77 t77Var6 = new t77(0, true, false, c87Var);
            t18Var.I0 = t77Var6;
            return t77Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            t77 t77Var7 = t18Var.J0;
            if (t77Var7 != null) {
                return t77Var7;
            }
            t77 t77Var8 = new t77(0, true, true, c87Var);
            t18Var.J0 = t77Var8;
            return t77Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            t77 t77Var9 = t18Var.K0;
            if (t77Var9 == null) {
                t77Var9 = new t77(1, false, false, c87Var);
                t18Var.K0 = t77Var9;
            }
            t77Var9.invalidateSelf();
            return t18Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            t77 t77Var10 = t18Var.L0;
            if (t77Var10 != null) {
                return t77Var10;
            }
            t77 t77Var11 = new t77(1, false, true, c87Var);
            t18Var.L0 = t77Var11;
            return t77Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            t77 t77Var12 = t18Var.M0;
            if (t77Var12 != null) {
                return t77Var12;
            }
            t77 t77Var13 = new t77(1, true, false, c87Var);
            t18Var.M0 = t77Var13;
            return t77Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return wtb.P0(str);
        }
        t77 t77Var14 = t18Var.N0;
        if (t77Var14 != null) {
            return t77Var14;
        }
        t77 t77Var15 = new t77(1, true, true, c87Var);
        t18Var.N0 = t77Var15;
        return t77Var15;
    }

    @Override // stb
    public final boolean h() {
        return false;
    }

    @Override // stb
    public final int i(int i) {
        return this.f.E0.get(i, wtb.w0(null, i, false));
    }

    @Override // stb
    public final int k(int i) {
        return i(i);
    }

    @Override // stb
    public final void j(int i, int i2) {
    }
}
