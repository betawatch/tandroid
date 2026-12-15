// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ja7 implements ayb {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final wha d = new wha();
    public final /* synthetic */ j58 e;

    public ja7(j58 j58Var) {
        this.e = j58Var;
        for (int i : dt8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(bm.M(Math.max(16, hoa.S0) - 2));
        this.b.setTextSize(bm.M(Math.max(16, hoa.S0) - 2));
        this.c.setTextSize(bm.M(15.0f));
        this.c.setTypeface(bm.o());
    }

    @Override // ayb
    public final boolean a() {
        return this.e.D0;
    }

    @Override // ayb
    public final ColorFilter b() {
        return eyb.p3;
    }

    @Override // ayb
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
                return eyb.U0(str);
        }
    }

    @Override // ayb
    public final wha d() {
        return this.d;
    }

    @Override // ayb
    public final boolean e() {
        return hoa.C0;
    }

    @Override // ayb
    public final int f(int i) {
        return i(i);
    }

    @Override // ayb
    public final boolean g() {
        return false;
    }

    @Override // ayb
    public final Drawable getDrawable(String str) {
        j58 j58Var = this.e;
        ja7 ja7Var = j58Var.F0;
        if (str.equals("drawableMsgIn")) {
            aa7 aa7Var = j58Var.G0;
            if (aa7Var != null) {
                return aa7Var;
            }
            aa7 aa7Var2 = new aa7(0, false, false, ja7Var);
            j58Var.G0 = aa7Var2;
            return aa7Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            aa7 aa7Var3 = j58Var.H0;
            if (aa7Var3 != null) {
                return aa7Var3;
            }
            aa7 aa7Var4 = new aa7(0, false, true, ja7Var);
            j58Var.H0 = aa7Var4;
            return aa7Var4;
        }
        if (str.equals("drawableMsgOut")) {
            aa7 aa7Var5 = j58Var.I0;
            if (aa7Var5 != null) {
                return aa7Var5;
            }
            aa7 aa7Var6 = new aa7(0, true, false, ja7Var);
            j58Var.I0 = aa7Var6;
            return aa7Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            aa7 aa7Var7 = j58Var.J0;
            if (aa7Var7 != null) {
                return aa7Var7;
            }
            aa7 aa7Var8 = new aa7(0, true, true, ja7Var);
            j58Var.J0 = aa7Var8;
            return aa7Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            aa7 aa7Var9 = j58Var.K0;
            if (aa7Var9 == null) {
                aa7Var9 = new aa7(1, false, false, ja7Var);
                j58Var.K0 = aa7Var9;
            }
            aa7Var9.invalidateSelf();
            return j58Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            aa7 aa7Var10 = j58Var.L0;
            if (aa7Var10 != null) {
                return aa7Var10;
            }
            aa7 aa7Var11 = new aa7(1, false, true, ja7Var);
            j58Var.L0 = aa7Var11;
            return aa7Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            aa7 aa7Var12 = j58Var.M0;
            if (aa7Var12 != null) {
                return aa7Var12;
            }
            aa7 aa7Var13 = new aa7(1, true, false, ja7Var);
            j58Var.M0 = aa7Var13;
            return aa7Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return eyb.P0(str);
        }
        aa7 aa7Var14 = j58Var.N0;
        if (aa7Var14 != null) {
            return aa7Var14;
        }
        aa7 aa7Var15 = new aa7(1, true, true, ja7Var);
        j58Var.N0 = aa7Var15;
        return aa7Var15;
    }

    @Override // ayb
    public final int i(int i) {
        return this.e.E0.get(i, eyb.v0(null, i, false));
    }

    @Override // ayb
    public final int k(int i) {
        return i(i);
    }

    @Override // ayb
    public final ayb h() {
        return this;
    }

    @Override // ayb
    public final void j(int i, int i2) {
    }
}
