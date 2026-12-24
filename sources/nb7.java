// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nb7 implements k0c {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final uja d = new uja();
    public final /* synthetic */ c78 e;

    public nb7(c78 c78Var) {
        this.e = c78Var;
        for (int i : vu8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        this.b.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        this.c.setTextSize(bm.M(15.0f));
        this.c.setTypeface(bm.o());
    }

    @Override // k0c
    public final boolean a() {
        return this.e.D0;
    }

    @Override // k0c
    public final ColorFilter b() {
        return p0c.p3;
    }

    @Override // k0c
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
                return p0c.V0(str);
        }
    }

    @Override // k0c
    public final uja d() {
        return this.d;
    }

    @Override // k0c
    public final boolean e() {
        return hqa.B0;
    }

    @Override // k0c
    public final int f(int i) {
        return h(i);
    }

    @Override // k0c
    public final boolean g() {
        return false;
    }

    @Override // k0c
    public final Drawable getDrawable(String str) {
        c78 c78Var = this.e;
        nb7 nb7Var = c78Var.F0;
        if (str.equals("drawableMsgIn")) {
            eb7 eb7Var = c78Var.G0;
            if (eb7Var != null) {
                return eb7Var;
            }
            eb7 eb7Var2 = new eb7(0, false, false, nb7Var);
            c78Var.G0 = eb7Var2;
            return eb7Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            eb7 eb7Var3 = c78Var.H0;
            if (eb7Var3 != null) {
                return eb7Var3;
            }
            eb7 eb7Var4 = new eb7(0, false, true, nb7Var);
            c78Var.H0 = eb7Var4;
            return eb7Var4;
        }
        if (str.equals("drawableMsgOut")) {
            eb7 eb7Var5 = c78Var.I0;
            if (eb7Var5 != null) {
                return eb7Var5;
            }
            eb7 eb7Var6 = new eb7(0, true, false, nb7Var);
            c78Var.I0 = eb7Var6;
            return eb7Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            eb7 eb7Var7 = c78Var.J0;
            if (eb7Var7 != null) {
                return eb7Var7;
            }
            eb7 eb7Var8 = new eb7(0, true, true, nb7Var);
            c78Var.J0 = eb7Var8;
            return eb7Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            eb7 eb7Var9 = c78Var.K0;
            if (eb7Var9 == null) {
                eb7Var9 = new eb7(1, false, false, nb7Var);
                c78Var.K0 = eb7Var9;
            }
            eb7Var9.invalidateSelf();
            return c78Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            eb7 eb7Var10 = c78Var.L0;
            if (eb7Var10 != null) {
                return eb7Var10;
            }
            eb7 eb7Var11 = new eb7(1, false, true, nb7Var);
            c78Var.L0 = eb7Var11;
            return eb7Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            eb7 eb7Var12 = c78Var.M0;
            if (eb7Var12 != null) {
                return eb7Var12;
            }
            eb7 eb7Var13 = new eb7(1, true, false, nb7Var);
            c78Var.M0 = eb7Var13;
            return eb7Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return p0c.Q0(str);
        }
        eb7 eb7Var14 = c78Var.N0;
        if (eb7Var14 != null) {
            return eb7Var14;
        }
        eb7 eb7Var15 = new eb7(1, true, true, nb7Var);
        c78Var.N0 = eb7Var15;
        return eb7Var15;
    }

    @Override // k0c
    public final int h(int i) {
        return this.e.E0.get(i, p0c.v0(null, i, false));
    }

    @Override // k0c
    public final int j(int i) {
        return h(i);
    }

    @Override // k0c
    public final void i(int i, int i2) {
    }
}
