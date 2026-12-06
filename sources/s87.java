// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s87 implements nvb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final /* synthetic */ h38 f;

    public s87(h38 h38Var) {
        this.f = h38Var;
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.b = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.c = textPaint3;
        new Paint(3);
        this.d = new Paint(3);
        Paint paint = new Paint(3);
        this.e = paint;
        textPaint.setTextSize(ul.M(Math.max(16, fma.R0) - 2));
        textPaint2.setTextSize(ul.M(Math.max(16, fma.R0) - 2));
        textPaint3.setTextSize(ul.M(15.0f));
        textPaint3.setTypeface(ul.o());
        paint.setColor(352321536);
    }

    @Override // nvb
    public final boolean b() {
        return this.f.D0;
    }

    @Override // nvb
    public final void c(float f, float f2, int i, int i2) {
        svb.q(f, f2, i, i2);
    }

    @Override // nvb
    public final ColorFilter d() {
        return svb.v3;
    }

    @Override // nvb
    public final Paint e(String str) {
        str.getClass();
        switch (str) {
            case "paintChatActionText2":
                return this.b;
            case "paintChatBotButton":
                return this.c;
            case "paintChatActionBackgroundDarken":
                return this.e;
            case "paintChatActionBackgroundSelected":
                return this.d;
            case "paintChatActionText":
                return this.a;
            default:
                return svb.U0(str);
        }
    }

    @Override // nvb
    public final boolean f() {
        return fma.C0;
    }

    @Override // nvb
    public final int g(int i) {
        return j(i);
    }

    @Override // nvb
    public final Drawable getDrawable(String str) {
        h38 h38Var = this.f;
        s87 s87Var = h38Var.F0;
        if (str.equals("drawableMsgIn")) {
            j87 j87Var = h38Var.G0;
            if (j87Var != null) {
                return j87Var;
            }
            j87 j87Var2 = new j87(0, false, false, s87Var);
            h38Var.G0 = j87Var2;
            return j87Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            j87 j87Var3 = h38Var.H0;
            if (j87Var3 != null) {
                return j87Var3;
            }
            j87 j87Var4 = new j87(0, false, true, s87Var);
            h38Var.H0 = j87Var4;
            return j87Var4;
        }
        if (str.equals("drawableMsgOut")) {
            j87 j87Var5 = h38Var.I0;
            if (j87Var5 != null) {
                return j87Var5;
            }
            j87 j87Var6 = new j87(0, true, false, s87Var);
            h38Var.I0 = j87Var6;
            return j87Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            j87 j87Var7 = h38Var.J0;
            if (j87Var7 != null) {
                return j87Var7;
            }
            j87 j87Var8 = new j87(0, true, true, s87Var);
            h38Var.J0 = j87Var8;
            return j87Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            j87 j87Var9 = h38Var.K0;
            if (j87Var9 == null) {
                j87Var9 = new j87(1, false, false, s87Var);
                h38Var.K0 = j87Var9;
            }
            j87Var9.invalidateSelf();
            return h38Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            j87 j87Var10 = h38Var.L0;
            if (j87Var10 != null) {
                return j87Var10;
            }
            j87 j87Var11 = new j87(1, false, true, s87Var);
            h38Var.L0 = j87Var11;
            return j87Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            j87 j87Var12 = h38Var.M0;
            if (j87Var12 != null) {
                return j87Var12;
            }
            j87 j87Var13 = new j87(1, true, false, s87Var);
            h38Var.M0 = j87Var13;
            return j87Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return svb.Q0(str);
        }
        j87 j87Var14 = h38Var.N0;
        if (j87Var14 != null) {
            return j87Var14;
        }
        j87 j87Var15 = new j87(1, true, true, s87Var);
        h38Var.N0 = j87Var15;
        return j87Var15;
    }

    @Override // nvb
    public final boolean h() {
        return false;
    }

    @Override // nvb
    public final int j(int i) {
        return this.f.E0.get(i, svb.x0(null, i, false));
    }

    @Override // nvb
    public final int l(int i) {
        return j(i);
    }

    @Override // nvb
    public final nvb i() {
        return this;
    }

    @Override // nvb
    public final void k(int i, int i2) {
    }
}
