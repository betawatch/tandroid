// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i77 implements ysb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final /* synthetic */ c18 f;

    public i77(c18 c18Var) {
        this.f = c18Var;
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
        textPaint.setTextSize(gl.M(Math.max(16, vja.S0) - 2));
        textPaint2.setTextSize(gl.M(Math.max(16, vja.S0) - 2));
        textPaint3.setTextSize(gl.M(15.0f));
        textPaint3.setTypeface(gl.o());
        paint.setColor(352321536);
    }

    @Override // ysb
    public final boolean b() {
        return this.f.D0;
    }

    @Override // ysb
    public final void c(float f, float f2, int i, int i2) {
        ctb.q(f, f2, i, i2);
    }

    @Override // ysb
    public final ColorFilter d() {
        return ctb.v3;
    }

    @Override // ysb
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
                return ctb.T0(str);
        }
    }

    @Override // ysb
    public final boolean f() {
        return vja.D0;
    }

    @Override // ysb
    public final int g(int i) {
        return i(i);
    }

    @Override // ysb
    public final Drawable getDrawable(String str) {
        c18 c18Var = this.f;
        i77 i77Var = c18Var.F0;
        if (str.equals("drawableMsgIn")) {
            z67 z67Var = c18Var.G0;
            if (z67Var != null) {
                return z67Var;
            }
            z67 z67Var2 = new z67(0, false, false, i77Var);
            c18Var.G0 = z67Var2;
            return z67Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            z67 z67Var3 = c18Var.H0;
            if (z67Var3 != null) {
                return z67Var3;
            }
            z67 z67Var4 = new z67(0, false, true, i77Var);
            c18Var.H0 = z67Var4;
            return z67Var4;
        }
        if (str.equals("drawableMsgOut")) {
            z67 z67Var5 = c18Var.I0;
            if (z67Var5 != null) {
                return z67Var5;
            }
            z67 z67Var6 = new z67(0, true, false, i77Var);
            c18Var.I0 = z67Var6;
            return z67Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            z67 z67Var7 = c18Var.J0;
            if (z67Var7 != null) {
                return z67Var7;
            }
            z67 z67Var8 = new z67(0, true, true, i77Var);
            c18Var.J0 = z67Var8;
            return z67Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            z67 z67Var9 = c18Var.K0;
            if (z67Var9 == null) {
                z67Var9 = new z67(1, false, false, i77Var);
                c18Var.K0 = z67Var9;
            }
            z67Var9.invalidateSelf();
            return c18Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            z67 z67Var10 = c18Var.L0;
            if (z67Var10 != null) {
                return z67Var10;
            }
            z67 z67Var11 = new z67(1, false, true, i77Var);
            c18Var.L0 = z67Var11;
            return z67Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            z67 z67Var12 = c18Var.M0;
            if (z67Var12 != null) {
                return z67Var12;
            }
            z67 z67Var13 = new z67(1, true, false, i77Var);
            c18Var.M0 = z67Var13;
            return z67Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return ctb.P0(str);
        }
        z67 z67Var14 = c18Var.N0;
        if (z67Var14 != null) {
            return z67Var14;
        }
        z67 z67Var15 = new z67(1, true, true, i77Var);
        c18Var.N0 = z67Var15;
        return z67Var15;
    }

    @Override // ysb
    public final boolean h() {
        return false;
    }

    @Override // ysb
    public final int i(int i) {
        return this.f.E0.get(i, ctb.w0(null, i, false));
    }

    @Override // ysb
    public final int k(int i) {
        return i(i);
    }

    @Override // ysb
    public final void j(int i, int i2) {
    }
}
