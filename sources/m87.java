// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class m87 implements hvb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final /* synthetic */ a38 f;

    public m87(a38 a38Var) {
        this.f = a38Var;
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
        textPaint.setTextSize(pl.M(Math.max(16, tla.R0) - 2));
        textPaint2.setTextSize(pl.M(Math.max(16, tla.R0) - 2));
        textPaint3.setTextSize(pl.M(15.0f));
        textPaint3.setTypeface(pl.o());
        paint.setColor(352321536);
    }

    @Override // hvb
    public final boolean b() {
        return this.f.D0;
    }

    @Override // hvb
    public final void c(float f, float f2, int i, int i2) {
        lvb.q(f, f2, i, i2);
    }

    @Override // hvb
    public final ColorFilter d() {
        return lvb.v3;
    }

    @Override // hvb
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
                return lvb.T0(str);
        }
    }

    @Override // hvb
    public final boolean f() {
        return tla.C0;
    }

    @Override // hvb
    public final int g(int i) {
        return i(i);
    }

    @Override // hvb
    public final Drawable getDrawable(String str) {
        a38 a38Var = this.f;
        m87 m87Var = a38Var.F0;
        if (str.equals("drawableMsgIn")) {
            d87 d87Var = a38Var.G0;
            if (d87Var != null) {
                return d87Var;
            }
            d87 d87Var2 = new d87(0, false, false, m87Var);
            a38Var.G0 = d87Var2;
            return d87Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            d87 d87Var3 = a38Var.H0;
            if (d87Var3 != null) {
                return d87Var3;
            }
            d87 d87Var4 = new d87(0, false, true, m87Var);
            a38Var.H0 = d87Var4;
            return d87Var4;
        }
        if (str.equals("drawableMsgOut")) {
            d87 d87Var5 = a38Var.I0;
            if (d87Var5 != null) {
                return d87Var5;
            }
            d87 d87Var6 = new d87(0, true, false, m87Var);
            a38Var.I0 = d87Var6;
            return d87Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            d87 d87Var7 = a38Var.J0;
            if (d87Var7 != null) {
                return d87Var7;
            }
            d87 d87Var8 = new d87(0, true, true, m87Var);
            a38Var.J0 = d87Var8;
            return d87Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            d87 d87Var9 = a38Var.K0;
            if (d87Var9 == null) {
                d87Var9 = new d87(1, false, false, m87Var);
                a38Var.K0 = d87Var9;
            }
            d87Var9.invalidateSelf();
            return a38Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            d87 d87Var10 = a38Var.L0;
            if (d87Var10 != null) {
                return d87Var10;
            }
            d87 d87Var11 = new d87(1, false, true, m87Var);
            a38Var.L0 = d87Var11;
            return d87Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            d87 d87Var12 = a38Var.M0;
            if (d87Var12 != null) {
                return d87Var12;
            }
            d87 d87Var13 = new d87(1, true, false, m87Var);
            a38Var.M0 = d87Var13;
            return d87Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return lvb.P0(str);
        }
        d87 d87Var14 = a38Var.N0;
        if (d87Var14 != null) {
            return d87Var14;
        }
        d87 d87Var15 = new d87(1, true, true, m87Var);
        a38Var.N0 = d87Var15;
        return d87Var15;
    }

    @Override // hvb
    public final boolean h() {
        return false;
    }

    @Override // hvb
    public final int i(int i) {
        return this.f.E0.get(i, lvb.w0(null, i, false));
    }

    @Override // hvb
    public final int k(int i) {
        return i(i);
    }

    @Override // hvb
    public final void j(int i, int i2) {
    }
}
