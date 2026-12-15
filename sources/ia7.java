// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ia7 implements yxb {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final vha d = new vha();
    public final /* synthetic */ i58 e;

    public ia7(i58 i58Var) {
        this.e = i58Var;
        for (int i : ct8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(bm.M(Math.max(16, goa.S0) - 2));
        this.b.setTextSize(bm.M(Math.max(16, goa.S0) - 2));
        this.c.setTextSize(bm.M(15.0f));
        this.c.setTypeface(bm.o());
    }

    @Override // yxb
    public final boolean a() {
        return this.e.D0;
    }

    @Override // yxb
    public final ColorFilter b() {
        return cyb.p3;
    }

    @Override // yxb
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
                return cyb.U0(str);
        }
    }

    @Override // yxb
    public final vha d() {
        return this.d;
    }

    @Override // yxb
    public final boolean e() {
        return goa.C0;
    }

    @Override // yxb
    public final int f(int i) {
        return i(i);
    }

    @Override // yxb
    public final boolean g() {
        return false;
    }

    @Override // yxb
    public final Drawable getDrawable(String str) {
        i58 i58Var = this.e;
        ia7 ia7Var = i58Var.F0;
        if (str.equals("drawableMsgIn")) {
            z97 z97Var = i58Var.G0;
            if (z97Var != null) {
                return z97Var;
            }
            z97 z97Var2 = new z97(0, false, false, ia7Var);
            i58Var.G0 = z97Var2;
            return z97Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            z97 z97Var3 = i58Var.H0;
            if (z97Var3 != null) {
                return z97Var3;
            }
            z97 z97Var4 = new z97(0, false, true, ia7Var);
            i58Var.H0 = z97Var4;
            return z97Var4;
        }
        if (str.equals("drawableMsgOut")) {
            z97 z97Var5 = i58Var.I0;
            if (z97Var5 != null) {
                return z97Var5;
            }
            z97 z97Var6 = new z97(0, true, false, ia7Var);
            i58Var.I0 = z97Var6;
            return z97Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            z97 z97Var7 = i58Var.J0;
            if (z97Var7 != null) {
                return z97Var7;
            }
            z97 z97Var8 = new z97(0, true, true, ia7Var);
            i58Var.J0 = z97Var8;
            return z97Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            z97 z97Var9 = i58Var.K0;
            if (z97Var9 == null) {
                z97Var9 = new z97(1, false, false, ia7Var);
                i58Var.K0 = z97Var9;
            }
            z97Var9.invalidateSelf();
            return i58Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            z97 z97Var10 = i58Var.L0;
            if (z97Var10 != null) {
                return z97Var10;
            }
            z97 z97Var11 = new z97(1, false, true, ia7Var);
            i58Var.L0 = z97Var11;
            return z97Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            z97 z97Var12 = i58Var.M0;
            if (z97Var12 != null) {
                return z97Var12;
            }
            z97 z97Var13 = new z97(1, true, false, ia7Var);
            i58Var.M0 = z97Var13;
            return z97Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return cyb.P0(str);
        }
        z97 z97Var14 = i58Var.N0;
        if (z97Var14 != null) {
            return z97Var14;
        }
        z97 z97Var15 = new z97(1, true, true, ia7Var);
        i58Var.N0 = z97Var15;
        return z97Var15;
    }

    @Override // yxb
    public final int i(int i) {
        return this.e.E0.get(i, cyb.v0(null, i, false));
    }

    @Override // yxb
    public final int k(int i) {
        return i(i);
    }

    @Override // yxb
    public final yxb h() {
        return this;
    }

    @Override // yxb
    public final void j(int i, int i2) {
    }
}
