// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fa7 implements wie {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final bha d = new bha();
    public final /* synthetic */ q58 e;

    public fa7(q58 q58Var) {
        this.e = q58Var;
        for (int i : vs8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
        this.b.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
        this.c.setTextSize(nm.M(15.0f));
        this.c.setTypeface(nm.o());
    }

    @Override // wie
    public final boolean a() {
        return this.e.G0;
    }

    @Override // wie
    public final ColorFilter b() {
        return aje.p3;
    }

    @Override // wie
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
                return aje.W0(str);
        }
    }

    @Override // wie
    public final bha d() {
        return this.d;
    }

    @Override // wie
    public final boolean e() {
        return fna.B0;
    }

    @Override // wie
    public final int f(int i) {
        return h(i);
    }

    @Override // wie
    public final boolean g() {
        return false;
    }

    @Override // wie
    public final Drawable getDrawable(String str) {
        q58 q58Var = this.e;
        fa7 fa7Var = q58Var.I0;
        if (str.equals("drawableMsgIn")) {
            x97 x97Var = q58Var.J0;
            if (x97Var != null) {
                return x97Var;
            }
            x97 x97Var2 = new x97(0, false, false, fa7Var);
            q58Var.J0 = x97Var2;
            return x97Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            x97 x97Var3 = q58Var.K0;
            if (x97Var3 != null) {
                return x97Var3;
            }
            x97 x97Var4 = new x97(0, false, true, fa7Var);
            q58Var.K0 = x97Var4;
            return x97Var4;
        }
        if (str.equals("drawableMsgOut")) {
            x97 x97Var5 = q58Var.L0;
            if (x97Var5 != null) {
                return x97Var5;
            }
            x97 x97Var6 = new x97(0, true, false, fa7Var);
            q58Var.L0 = x97Var6;
            return x97Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            x97 x97Var7 = q58Var.M0;
            if (x97Var7 != null) {
                return x97Var7;
            }
            x97 x97Var8 = new x97(0, true, true, fa7Var);
            q58Var.M0 = x97Var8;
            return x97Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            x97 x97Var9 = q58Var.N0;
            if (x97Var9 == null) {
                x97Var9 = new x97(1, false, false, fa7Var);
                q58Var.N0 = x97Var9;
            }
            x97Var9.invalidateSelf();
            return q58Var.N0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            x97 x97Var10 = q58Var.O0;
            if (x97Var10 != null) {
                return x97Var10;
            }
            x97 x97Var11 = new x97(1, false, true, fa7Var);
            q58Var.O0 = x97Var11;
            return x97Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            x97 x97Var12 = q58Var.P0;
            if (x97Var12 != null) {
                return x97Var12;
            }
            x97 x97Var13 = new x97(1, true, false, fa7Var);
            q58Var.P0 = x97Var13;
            return x97Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return aje.R0(str);
        }
        x97 x97Var14 = q58Var.Q0;
        if (x97Var14 != null) {
            return x97Var14;
        }
        x97 x97Var15 = new x97(1, true, true, fa7Var);
        q58Var.Q0 = x97Var15;
        return x97Var15;
    }

    @Override // wie
    public final int h(int i) {
        return this.e.H0.get(i, aje.v0(null, i, false));
    }

    @Override // wie
    public final int j(int i) {
        return h(i);
    }

    @Override // wie
    public final void i(int i, int i2) {
    }
}
