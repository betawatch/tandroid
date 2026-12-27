// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dh7 implements krd {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final era d = new era();
    public final /* synthetic */ kd8 e;

    public dh7(kd8 kd8Var) {
        this.e = kd8Var;
        for (int i : g19.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(an.M(Math.max(16, pxa.S0) - 2));
        this.b.setTextSize(an.M(Math.max(16, pxa.S0) - 2));
        this.c.setTextSize(an.M(15.0f));
        this.c.setTypeface(an.o());
    }

    @Override // krd
    public final boolean a() {
        return this.e.G0;
    }

    @Override // krd
    public final ColorFilter b() {
        return ord.p3;
    }

    @Override // krd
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
                return ord.W0(str);
        }
    }

    @Override // krd
    public final era d() {
        return this.d;
    }

    @Override // krd
    public final boolean e() {
        return pxa.B0;
    }

    @Override // krd
    public final int f(int i) {
        return h(i);
    }

    @Override // krd
    public final boolean g() {
        return false;
    }

    @Override // krd
    public final Drawable getDrawable(String str) {
        kd8 kd8Var = this.e;
        dh7 dh7Var = kd8Var.I0;
        if (str.equals("drawableMsgIn")) {
            vg7 vg7Var = kd8Var.J0;
            if (vg7Var != null) {
                return vg7Var;
            }
            vg7 vg7Var2 = new vg7(0, false, false, dh7Var);
            kd8Var.J0 = vg7Var2;
            return vg7Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            vg7 vg7Var3 = kd8Var.K0;
            if (vg7Var3 != null) {
                return vg7Var3;
            }
            vg7 vg7Var4 = new vg7(0, false, true, dh7Var);
            kd8Var.K0 = vg7Var4;
            return vg7Var4;
        }
        if (str.equals("drawableMsgOut")) {
            vg7 vg7Var5 = kd8Var.L0;
            if (vg7Var5 != null) {
                return vg7Var5;
            }
            vg7 vg7Var6 = new vg7(0, true, false, dh7Var);
            kd8Var.L0 = vg7Var6;
            return vg7Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            vg7 vg7Var7 = kd8Var.M0;
            if (vg7Var7 != null) {
                return vg7Var7;
            }
            vg7 vg7Var8 = new vg7(0, true, true, dh7Var);
            kd8Var.M0 = vg7Var8;
            return vg7Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            vg7 vg7Var9 = kd8Var.N0;
            if (vg7Var9 == null) {
                vg7Var9 = new vg7(1, false, false, dh7Var);
                kd8Var.N0 = vg7Var9;
            }
            vg7Var9.invalidateSelf();
            return kd8Var.N0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            vg7 vg7Var10 = kd8Var.O0;
            if (vg7Var10 != null) {
                return vg7Var10;
            }
            vg7 vg7Var11 = new vg7(1, false, true, dh7Var);
            kd8Var.O0 = vg7Var11;
            return vg7Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            vg7 vg7Var12 = kd8Var.P0;
            if (vg7Var12 != null) {
                return vg7Var12;
            }
            vg7 vg7Var13 = new vg7(1, true, false, dh7Var);
            kd8Var.P0 = vg7Var13;
            return vg7Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return ord.R0(str);
        }
        vg7 vg7Var14 = kd8Var.Q0;
        if (vg7Var14 != null) {
            return vg7Var14;
        }
        vg7 vg7Var15 = new vg7(1, true, true, dh7Var);
        kd8Var.Q0 = vg7Var15;
        return vg7Var15;
    }

    @Override // krd
    public final int h(int i) {
        return this.e.H0.get(i, ord.v0(null, i, false));
    }

    @Override // krd
    public final int j(int i) {
        return h(i);
    }

    @Override // krd
    public final void i(int i, int i2) {
    }
}
