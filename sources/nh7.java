// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nh7 implements h8c {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final mra d = new mra();
    public final /* synthetic */ pd8 e;

    public nh7(pd8 pd8Var) {
        this.e = pd8Var;
        for (int i : j19.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
        this.b.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
        this.c.setTextSize(cn.M(15.0f));
        this.c.setTypeface(cn.o());
    }

    @Override // h8c
    public final boolean a() {
        return this.e.G0;
    }

    @Override // h8c
    public final ColorFilter b() {
        return l8c.p3;
    }

    @Override // h8c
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
                return l8c.W0(str);
        }
    }

    @Override // h8c
    public final mra d() {
        return this.d;
    }

    @Override // h8c
    public final boolean e() {
        return yxa.B0;
    }

    @Override // h8c
    public final int f(int i) {
        return h(i);
    }

    @Override // h8c
    public final boolean g() {
        return false;
    }

    @Override // h8c
    public final Drawable getDrawable(String str) {
        pd8 pd8Var = this.e;
        nh7 nh7Var = pd8Var.I0;
        if (str.equals("drawableMsgIn")) {
            fh7 fh7Var = pd8Var.J0;
            if (fh7Var != null) {
                return fh7Var;
            }
            fh7 fh7Var2 = new fh7(0, false, false, nh7Var);
            pd8Var.J0 = fh7Var2;
            return fh7Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            fh7 fh7Var3 = pd8Var.K0;
            if (fh7Var3 != null) {
                return fh7Var3;
            }
            fh7 fh7Var4 = new fh7(0, false, true, nh7Var);
            pd8Var.K0 = fh7Var4;
            return fh7Var4;
        }
        if (str.equals("drawableMsgOut")) {
            fh7 fh7Var5 = pd8Var.L0;
            if (fh7Var5 != null) {
                return fh7Var5;
            }
            fh7 fh7Var6 = new fh7(0, true, false, nh7Var);
            pd8Var.L0 = fh7Var6;
            return fh7Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            fh7 fh7Var7 = pd8Var.M0;
            if (fh7Var7 != null) {
                return fh7Var7;
            }
            fh7 fh7Var8 = new fh7(0, true, true, nh7Var);
            pd8Var.M0 = fh7Var8;
            return fh7Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            fh7 fh7Var9 = pd8Var.N0;
            if (fh7Var9 == null) {
                fh7Var9 = new fh7(1, false, false, nh7Var);
                pd8Var.N0 = fh7Var9;
            }
            fh7Var9.invalidateSelf();
            return pd8Var.N0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            fh7 fh7Var10 = pd8Var.O0;
            if (fh7Var10 != null) {
                return fh7Var10;
            }
            fh7 fh7Var11 = new fh7(1, false, true, nh7Var);
            pd8Var.O0 = fh7Var11;
            return fh7Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            fh7 fh7Var12 = pd8Var.P0;
            if (fh7Var12 != null) {
                return fh7Var12;
            }
            fh7 fh7Var13 = new fh7(1, true, false, nh7Var);
            pd8Var.P0 = fh7Var13;
            return fh7Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return l8c.R0(str);
        }
        fh7 fh7Var14 = pd8Var.Q0;
        if (fh7Var14 != null) {
            return fh7Var14;
        }
        fh7 fh7Var15 = new fh7(1, true, true, nh7Var);
        pd8Var.Q0 = fh7Var15;
        return fh7Var15;
    }

    @Override // h8c
    public final int h(int i) {
        return this.e.H0.get(i, l8c.v0(null, i, false));
    }

    @Override // h8c
    public final int j(int i) {
        return h(i);
    }

    @Override // h8c
    public final void i(int i, int i2) {
    }
}
