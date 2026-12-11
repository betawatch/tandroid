// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k97 implements ewb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final /* synthetic */ c48 f;

    public k97(c48 c48Var) {
        this.f = c48Var;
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
        textPaint.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        textPaint2.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        textPaint3.setTextSize(am.M(15.0f));
        textPaint3.setTypeface(am.o());
        paint.setColor(352321536);
    }

    @Override // ewb
    public final boolean b() {
        return this.f.D0;
    }

    @Override // ewb
    public final void c(float f, float f2, int i, int i2) {
        jwb.q(f, f2, i, i2);
    }

    @Override // ewb
    public final ColorFilter d() {
        return jwb.v3;
    }

    @Override // ewb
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
                return jwb.U0(str);
        }
    }

    @Override // ewb
    public final boolean f() {
        return uma.C0;
    }

    @Override // ewb
    public final int g(int i) {
        return j(i);
    }

    @Override // ewb
    public final Drawable getDrawable(String str) {
        c48 c48Var = this.f;
        k97 k97Var = c48Var.F0;
        if (str.equals("drawableMsgIn")) {
            b97 b97Var = c48Var.G0;
            if (b97Var != null) {
                return b97Var;
            }
            b97 b97Var2 = new b97(0, false, false, k97Var);
            c48Var.G0 = b97Var2;
            return b97Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            b97 b97Var3 = c48Var.H0;
            if (b97Var3 != null) {
                return b97Var3;
            }
            b97 b97Var4 = new b97(0, false, true, k97Var);
            c48Var.H0 = b97Var4;
            return b97Var4;
        }
        if (str.equals("drawableMsgOut")) {
            b97 b97Var5 = c48Var.I0;
            if (b97Var5 != null) {
                return b97Var5;
            }
            b97 b97Var6 = new b97(0, true, false, k97Var);
            c48Var.I0 = b97Var6;
            return b97Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            b97 b97Var7 = c48Var.J0;
            if (b97Var7 != null) {
                return b97Var7;
            }
            b97 b97Var8 = new b97(0, true, true, k97Var);
            c48Var.J0 = b97Var8;
            return b97Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            b97 b97Var9 = c48Var.K0;
            if (b97Var9 == null) {
                b97Var9 = new b97(1, false, false, k97Var);
                c48Var.K0 = b97Var9;
            }
            b97Var9.invalidateSelf();
            return c48Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            b97 b97Var10 = c48Var.L0;
            if (b97Var10 != null) {
                return b97Var10;
            }
            b97 b97Var11 = new b97(1, false, true, k97Var);
            c48Var.L0 = b97Var11;
            return b97Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            b97 b97Var12 = c48Var.M0;
            if (b97Var12 != null) {
                return b97Var12;
            }
            b97 b97Var13 = new b97(1, true, false, k97Var);
            c48Var.M0 = b97Var13;
            return b97Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return jwb.Q0(str);
        }
        b97 b97Var14 = c48Var.N0;
        if (b97Var14 != null) {
            return b97Var14;
        }
        b97 b97Var15 = new b97(1, true, true, k97Var);
        c48Var.N0 = b97Var15;
        return b97Var15;
    }

    @Override // ewb
    public final boolean h() {
        return false;
    }

    @Override // ewb
    public final int j(int i) {
        return this.f.E0.get(i, jwb.x0(null, i, false));
    }

    @Override // ewb
    public final int l(int i) {
        return j(i);
    }

    @Override // ewb
    public final ewb i() {
        return this;
    }

    @Override // ewb
    public final void k(int i, int i2) {
    }
}
