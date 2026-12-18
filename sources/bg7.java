// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bg7 implements f6c {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final vpa d = new vpa();
    public final /* synthetic */ zb8 e;

    public bg7(zb8 zb8Var) {
        this.e = zb8Var;
        for (int i : wz8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
        this.b.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
        this.c.setTextSize(cm.M(15.0f));
        this.c.setTypeface(cm.o());
    }

    @Override // f6c
    public final boolean a() {
        return this.e.G0;
    }

    @Override // f6c
    public final ColorFilter b() {
        return j6c.p3;
    }

    @Override // f6c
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
                return j6c.U0(str);
        }
    }

    @Override // f6c
    public final vpa d() {
        return this.d;
    }

    @Override // f6c
    public final boolean e() {
        return hwa.C0;
    }

    @Override // f6c
    public final int f(int i) {
        return i(i);
    }

    @Override // f6c
    public final boolean g() {
        return false;
    }

    @Override // f6c
    public final Drawable getDrawable(String str) {
        zb8 zb8Var = this.e;
        bg7 bg7Var = zb8Var.I0;
        if (str.equals("drawableMsgIn")) {
            sf7 sf7Var = zb8Var.J0;
            if (sf7Var != null) {
                return sf7Var;
            }
            sf7 sf7Var2 = new sf7(0, false, false, bg7Var);
            zb8Var.J0 = sf7Var2;
            return sf7Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            sf7 sf7Var3 = zb8Var.K0;
            if (sf7Var3 != null) {
                return sf7Var3;
            }
            sf7 sf7Var4 = new sf7(0, false, true, bg7Var);
            zb8Var.K0 = sf7Var4;
            return sf7Var4;
        }
        if (str.equals("drawableMsgOut")) {
            sf7 sf7Var5 = zb8Var.L0;
            if (sf7Var5 != null) {
                return sf7Var5;
            }
            sf7 sf7Var6 = new sf7(0, true, false, bg7Var);
            zb8Var.L0 = sf7Var6;
            return sf7Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            sf7 sf7Var7 = zb8Var.M0;
            if (sf7Var7 != null) {
                return sf7Var7;
            }
            sf7 sf7Var8 = new sf7(0, true, true, bg7Var);
            zb8Var.M0 = sf7Var8;
            return sf7Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            sf7 sf7Var9 = zb8Var.N0;
            if (sf7Var9 == null) {
                sf7Var9 = new sf7(1, false, false, bg7Var);
                zb8Var.N0 = sf7Var9;
            }
            sf7Var9.invalidateSelf();
            return zb8Var.N0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            sf7 sf7Var10 = zb8Var.O0;
            if (sf7Var10 != null) {
                return sf7Var10;
            }
            sf7 sf7Var11 = new sf7(1, false, true, bg7Var);
            zb8Var.O0 = sf7Var11;
            return sf7Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            sf7 sf7Var12 = zb8Var.P0;
            if (sf7Var12 != null) {
                return sf7Var12;
            }
            sf7 sf7Var13 = new sf7(1, true, false, bg7Var);
            zb8Var.P0 = sf7Var13;
            return sf7Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return j6c.P0(str);
        }
        sf7 sf7Var14 = zb8Var.Q0;
        if (sf7Var14 != null) {
            return sf7Var14;
        }
        sf7 sf7Var15 = new sf7(1, true, true, bg7Var);
        zb8Var.Q0 = sf7Var15;
        return sf7Var15;
    }

    @Override // f6c
    public final int i(int i) {
        return this.e.H0.get(i, j6c.v0(null, i, false));
    }

    @Override // f6c
    public final int k(int i) {
        return i(i);
    }

    @Override // f6c
    public final f6c h() {
        return this;
    }

    @Override // f6c
    public final void j(int i, int i2) {
    }
}
