// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pg7 implements bqd {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final fqa d = new fqa();
    public final /* synthetic */ kc8 e;

    public pg7(kc8 kc8Var) {
        this.e = kc8Var;
        for (int i : g09.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(an.M(Math.max(16, pwa.S0) - 2));
        this.b.setTextSize(an.M(Math.max(16, pwa.S0) - 2));
        this.c.setTextSize(an.M(15.0f));
        this.c.setTypeface(an.o());
    }

    @Override // bqd
    public final boolean a() {
        return this.e.G0;
    }

    @Override // bqd
    public final ColorFilter b() {
        return fqd.p3;
    }

    @Override // bqd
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
                return fqd.W0(str);
        }
    }

    @Override // bqd
    public final fqa d() {
        return this.d;
    }

    @Override // bqd
    public final boolean e() {
        return pwa.B0;
    }

    @Override // bqd
    public final int f(int i) {
        return h(i);
    }

    @Override // bqd
    public final boolean g() {
        return false;
    }

    @Override // bqd
    public final Drawable getDrawable(String str) {
        kc8 kc8Var = this.e;
        pg7 pg7Var = kc8Var.I0;
        if (str.equals("drawableMsgIn")) {
            hg7 hg7Var = kc8Var.J0;
            if (hg7Var != null) {
                return hg7Var;
            }
            hg7 hg7Var2 = new hg7(0, false, false, pg7Var);
            kc8Var.J0 = hg7Var2;
            return hg7Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            hg7 hg7Var3 = kc8Var.K0;
            if (hg7Var3 != null) {
                return hg7Var3;
            }
            hg7 hg7Var4 = new hg7(0, false, true, pg7Var);
            kc8Var.K0 = hg7Var4;
            return hg7Var4;
        }
        if (str.equals("drawableMsgOut")) {
            hg7 hg7Var5 = kc8Var.L0;
            if (hg7Var5 != null) {
                return hg7Var5;
            }
            hg7 hg7Var6 = new hg7(0, true, false, pg7Var);
            kc8Var.L0 = hg7Var6;
            return hg7Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            hg7 hg7Var7 = kc8Var.M0;
            if (hg7Var7 != null) {
                return hg7Var7;
            }
            hg7 hg7Var8 = new hg7(0, true, true, pg7Var);
            kc8Var.M0 = hg7Var8;
            return hg7Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            hg7 hg7Var9 = kc8Var.N0;
            if (hg7Var9 == null) {
                hg7Var9 = new hg7(1, false, false, pg7Var);
                kc8Var.N0 = hg7Var9;
            }
            hg7Var9.invalidateSelf();
            return kc8Var.N0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            hg7 hg7Var10 = kc8Var.O0;
            if (hg7Var10 != null) {
                return hg7Var10;
            }
            hg7 hg7Var11 = new hg7(1, false, true, pg7Var);
            kc8Var.O0 = hg7Var11;
            return hg7Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            hg7 hg7Var12 = kc8Var.P0;
            if (hg7Var12 != null) {
                return hg7Var12;
            }
            hg7 hg7Var13 = new hg7(1, true, false, pg7Var);
            kc8Var.P0 = hg7Var13;
            return hg7Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return fqd.R0(str);
        }
        hg7 hg7Var14 = kc8Var.Q0;
        if (hg7Var14 != null) {
            return hg7Var14;
        }
        hg7 hg7Var15 = new hg7(1, true, true, pg7Var);
        kc8Var.Q0 = hg7Var15;
        return hg7Var15;
    }

    @Override // bqd
    public final int h(int i) {
        return this.e.H0.get(i, fqd.v0(null, i, false));
    }

    @Override // bqd
    public final int j(int i) {
        return h(i);
    }

    @Override // bqd
    public final void i(int i, int i2) {
    }
}
