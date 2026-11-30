// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i67 implements trb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final /* synthetic */ yz7 f;

    public i67(yz7 yz7Var) {
        this.f = yz7Var;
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
        textPaint.setTextSize(hl.M(Math.max(16, qia.S0) - 2));
        textPaint2.setTextSize(hl.M(Math.max(16, qia.S0) - 2));
        textPaint3.setTextSize(hl.M(15.0f));
        textPaint3.setTypeface(hl.o());
        paint.setColor(352321536);
    }

    @Override // trb
    public final boolean a() {
        return this.f.D0;
    }

    @Override // trb
    public final void b(float f, float f2, int i, int i2) {
        xrb.q(f, f2, i, i2);
    }

    @Override // trb
    public final ColorFilter c() {
        return xrb.v3;
    }

    @Override // trb
    public final Paint d(String str) {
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
                return xrb.T0(str);
        }
    }

    @Override // trb
    public final boolean e() {
        return qia.D0;
    }

    @Override // trb
    public final int f(int i) {
        return h(i);
    }

    @Override // trb
    public final boolean g() {
        return false;
    }

    @Override // trb
    public final Drawable getDrawable(String str) {
        yz7 yz7Var = this.f;
        i67 i67Var = yz7Var.F0;
        if (str.equals("drawableMsgIn")) {
            a67 a67Var = yz7Var.G0;
            if (a67Var != null) {
                return a67Var;
            }
            a67 a67Var2 = new a67(0, false, false, i67Var);
            yz7Var.G0 = a67Var2;
            return a67Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            a67 a67Var3 = yz7Var.H0;
            if (a67Var3 != null) {
                return a67Var3;
            }
            a67 a67Var4 = new a67(0, false, true, i67Var);
            yz7Var.H0 = a67Var4;
            return a67Var4;
        }
        if (str.equals("drawableMsgOut")) {
            a67 a67Var5 = yz7Var.I0;
            if (a67Var5 != null) {
                return a67Var5;
            }
            a67 a67Var6 = new a67(0, true, false, i67Var);
            yz7Var.I0 = a67Var6;
            return a67Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            a67 a67Var7 = yz7Var.J0;
            if (a67Var7 != null) {
                return a67Var7;
            }
            a67 a67Var8 = new a67(0, true, true, i67Var);
            yz7Var.J0 = a67Var8;
            return a67Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            a67 a67Var9 = yz7Var.K0;
            if (a67Var9 == null) {
                a67Var9 = new a67(1, false, false, i67Var);
                yz7Var.K0 = a67Var9;
            }
            a67Var9.invalidateSelf();
            return yz7Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            a67 a67Var10 = yz7Var.L0;
            if (a67Var10 != null) {
                return a67Var10;
            }
            a67 a67Var11 = new a67(1, false, true, i67Var);
            yz7Var.L0 = a67Var11;
            return a67Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            a67 a67Var12 = yz7Var.M0;
            if (a67Var12 != null) {
                return a67Var12;
            }
            a67 a67Var13 = new a67(1, true, false, i67Var);
            yz7Var.M0 = a67Var13;
            return a67Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return xrb.P0(str);
        }
        a67 a67Var14 = yz7Var.N0;
        if (a67Var14 != null) {
            return a67Var14;
        }
        a67 a67Var15 = new a67(1, true, true, i67Var);
        yz7Var.N0 = a67Var15;
        return a67Var15;
    }

    @Override // trb
    public final int h(int i) {
        return this.f.E0.get(i, xrb.w0(null, i, false));
    }

    @Override // trb
    public final int j(int i) {
        return h(i);
    }

    @Override // trb
    public final void i(int i, int i2) {
    }
}
