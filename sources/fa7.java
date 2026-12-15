// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fa7 implements rxb {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final sha d = new sha();
    public final /* synthetic */ f58 e;

    public fa7(f58 f58Var) {
        this.e = f58Var;
        for (int i : zs8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(bm.M(Math.max(16, doa.S0) - 2));
        this.b.setTextSize(bm.M(Math.max(16, doa.S0) - 2));
        this.c.setTextSize(bm.M(15.0f));
        this.c.setTypeface(bm.o());
    }

    @Override // rxb
    public final boolean a() {
        return this.e.D0;
    }

    @Override // rxb
    public final ColorFilter b() {
        return vxb.p3;
    }

    @Override // rxb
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
                return vxb.U0(str);
        }
    }

    @Override // rxb
    public final sha d() {
        return this.d;
    }

    @Override // rxb
    public final boolean e() {
        return doa.C0;
    }

    @Override // rxb
    public final int f(int i) {
        return i(i);
    }

    @Override // rxb
    public final boolean g() {
        return false;
    }

    @Override // rxb
    public final Drawable getDrawable(String str) {
        f58 f58Var = this.e;
        fa7 fa7Var = f58Var.F0;
        if (str.equals("drawableMsgIn")) {
            w97 w97Var = f58Var.G0;
            if (w97Var != null) {
                return w97Var;
            }
            w97 w97Var2 = new w97(0, false, false, fa7Var);
            f58Var.G0 = w97Var2;
            return w97Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            w97 w97Var3 = f58Var.H0;
            if (w97Var3 != null) {
                return w97Var3;
            }
            w97 w97Var4 = new w97(0, false, true, fa7Var);
            f58Var.H0 = w97Var4;
            return w97Var4;
        }
        if (str.equals("drawableMsgOut")) {
            w97 w97Var5 = f58Var.I0;
            if (w97Var5 != null) {
                return w97Var5;
            }
            w97 w97Var6 = new w97(0, true, false, fa7Var);
            f58Var.I0 = w97Var6;
            return w97Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            w97 w97Var7 = f58Var.J0;
            if (w97Var7 != null) {
                return w97Var7;
            }
            w97 w97Var8 = new w97(0, true, true, fa7Var);
            f58Var.J0 = w97Var8;
            return w97Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            w97 w97Var9 = f58Var.K0;
            if (w97Var9 == null) {
                w97Var9 = new w97(1, false, false, fa7Var);
                f58Var.K0 = w97Var9;
            }
            w97Var9.invalidateSelf();
            return f58Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            w97 w97Var10 = f58Var.L0;
            if (w97Var10 != null) {
                return w97Var10;
            }
            w97 w97Var11 = new w97(1, false, true, fa7Var);
            f58Var.L0 = w97Var11;
            return w97Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            w97 w97Var12 = f58Var.M0;
            if (w97Var12 != null) {
                return w97Var12;
            }
            w97 w97Var13 = new w97(1, true, false, fa7Var);
            f58Var.M0 = w97Var13;
            return w97Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return vxb.P0(str);
        }
        w97 w97Var14 = f58Var.N0;
        if (w97Var14 != null) {
            return w97Var14;
        }
        w97 w97Var15 = new w97(1, true, true, fa7Var);
        f58Var.N0 = w97Var15;
        return w97Var15;
    }

    @Override // rxb
    public final int i(int i) {
        return this.e.E0.get(i, vxb.v0(null, i, false));
    }

    @Override // rxb
    public final int k(int i) {
        return i(i);
    }

    @Override // rxb
    public final rxb h() {
        return this;
    }

    @Override // rxb
    public final void j(int i, int i2) {
    }
}
