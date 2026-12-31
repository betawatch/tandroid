// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j77 implements wue {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final oca d = new oca();
    public final /* synthetic */ y28 e;

    public j77(y28 y28Var) {
        this.e = y28Var;
        for (int i : qp8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(pm.M(Math.max(16, oia.S0) - 2));
        this.b.setTextSize(pm.M(Math.max(16, oia.S0) - 2));
        this.c.setTextSize(pm.M(15.0f));
        this.c.setTypeface(pm.o());
    }

    @Override // wue
    public final boolean a() {
        return this.e.G0;
    }

    @Override // wue
    public final ColorFilter b() {
        return ave.p3;
    }

    @Override // wue
    public final Paint c(String str) {
        str.getClass();
        switch (str) {
            case "paintChatActionText2":
                return this.b;
            case "paintChatBotButton":
                return this.c;
            case "paintChatActionText":
                return this.a;
            default:
                return ave.W0(str);
        }
    }

    @Override // wue
    public final oca d() {
        return this.d;
    }

    @Override // wue
    public final boolean e() {
        return oia.B0;
    }

    @Override // wue
    public final int f(int i) {
        return h(i);
    }

    @Override // wue
    public final boolean g() {
        return false;
    }

    @Override // wue
    public final Drawable getDrawable(String str) {
        y28 y28Var = this.e;
        j77 j77Var = y28Var.I0;
        if (str.equals("drawableMsgIn")) {
            c77 c77Var = y28Var.J0;
            if (c77Var != null) {
                return c77Var;
            }
            c77 c77Var2 = new c77(0, false, false, j77Var);
            y28Var.J0 = c77Var2;
            return c77Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            c77 c77Var3 = y28Var.K0;
            if (c77Var3 != null) {
                return c77Var3;
            }
            c77 c77Var4 = new c77(0, false, true, j77Var);
            y28Var.K0 = c77Var4;
            return c77Var4;
        }
        if (str.equals("drawableMsgOut")) {
            c77 c77Var5 = y28Var.L0;
            if (c77Var5 != null) {
                return c77Var5;
            }
            c77 c77Var6 = new c77(0, true, false, j77Var);
            y28Var.L0 = c77Var6;
            return c77Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            c77 c77Var7 = y28Var.M0;
            if (c77Var7 != null) {
                return c77Var7;
            }
            c77 c77Var8 = new c77(0, true, true, j77Var);
            y28Var.M0 = c77Var8;
            return c77Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            c77 c77Var9 = y28Var.N0;
            if (c77Var9 == null) {
                c77Var9 = new c77(1, false, false, j77Var);
                y28Var.N0 = c77Var9;
            }
            c77Var9.invalidateSelf();
            return y28Var.N0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            c77 c77Var10 = y28Var.O0;
            if (c77Var10 != null) {
                return c77Var10;
            }
            c77 c77Var11 = new c77(1, false, true, j77Var);
            y28Var.O0 = c77Var11;
            return c77Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            c77 c77Var12 = y28Var.P0;
            if (c77Var12 != null) {
                return c77Var12;
            }
            c77 c77Var13 = new c77(1, true, false, j77Var);
            y28Var.P0 = c77Var13;
            return c77Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return ave.R0(str);
        }
        c77 c77Var14 = y28Var.Q0;
        if (c77Var14 != null) {
            return c77Var14;
        }
        c77 c77Var15 = new c77(1, true, true, j77Var);
        y28Var.Q0 = c77Var15;
        return c77Var15;
    }

    @Override // wue
    public final int h(int i) {
        return this.e.H0.get(i, ave.v0(null, i, false));
    }

    @Override // wue
    public final int j(int i) {
        return h(i);
    }

    @Override // wue
    public final void i(int i, int i2) {
    }
}
