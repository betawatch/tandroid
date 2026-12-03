// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a87 implements rtb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final /* synthetic */ s18 f;

    public a87(s18 s18Var) {
        this.f = s18Var;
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
        textPaint.setTextSize(ol.M(Math.max(16, lka.R0) - 2));
        textPaint2.setTextSize(ol.M(Math.max(16, lka.R0) - 2));
        textPaint3.setTextSize(ol.M(15.0f));
        textPaint3.setTypeface(ol.o());
        paint.setColor(352321536);
    }

    @Override // rtb
    public final boolean b() {
        return this.f.D0;
    }

    @Override // rtb
    public final void c(float f, float f2, int i, int i2) {
        wtb.q(f, f2, i, i2);
    }

    @Override // rtb
    public final ColorFilter d() {
        return wtb.v3;
    }

    @Override // rtb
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
                return wtb.T0(str);
        }
    }

    @Override // rtb
    public final boolean f() {
        return lka.C0;
    }

    @Override // rtb
    public final int g(int i) {
        return i(i);
    }

    @Override // rtb
    public final Drawable getDrawable(String str) {
        s18 s18Var = this.f;
        a87 a87Var = s18Var.F0;
        if (str.equals("drawableMsgIn")) {
            r77 r77Var = s18Var.G0;
            if (r77Var != null) {
                return r77Var;
            }
            r77 r77Var2 = new r77(0, false, false, a87Var);
            s18Var.G0 = r77Var2;
            return r77Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            r77 r77Var3 = s18Var.H0;
            if (r77Var3 != null) {
                return r77Var3;
            }
            r77 r77Var4 = new r77(0, false, true, a87Var);
            s18Var.H0 = r77Var4;
            return r77Var4;
        }
        if (str.equals("drawableMsgOut")) {
            r77 r77Var5 = s18Var.I0;
            if (r77Var5 != null) {
                return r77Var5;
            }
            r77 r77Var6 = new r77(0, true, false, a87Var);
            s18Var.I0 = r77Var6;
            return r77Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            r77 r77Var7 = s18Var.J0;
            if (r77Var7 != null) {
                return r77Var7;
            }
            r77 r77Var8 = new r77(0, true, true, a87Var);
            s18Var.J0 = r77Var8;
            return r77Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            r77 r77Var9 = s18Var.K0;
            if (r77Var9 == null) {
                r77Var9 = new r77(1, false, false, a87Var);
                s18Var.K0 = r77Var9;
            }
            r77Var9.invalidateSelf();
            return s18Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            r77 r77Var10 = s18Var.L0;
            if (r77Var10 != null) {
                return r77Var10;
            }
            r77 r77Var11 = new r77(1, false, true, a87Var);
            s18Var.L0 = r77Var11;
            return r77Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            r77 r77Var12 = s18Var.M0;
            if (r77Var12 != null) {
                return r77Var12;
            }
            r77 r77Var13 = new r77(1, true, false, a87Var);
            s18Var.M0 = r77Var13;
            return r77Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return wtb.P0(str);
        }
        r77 r77Var14 = s18Var.N0;
        if (r77Var14 != null) {
            return r77Var14;
        }
        r77 r77Var15 = new r77(1, true, true, a87Var);
        s18Var.N0 = r77Var15;
        return r77Var15;
    }

    @Override // rtb
    public final boolean h() {
        return false;
    }

    @Override // rtb
    public final int i(int i) {
        return this.f.E0.get(i, wtb.w0(null, i, false));
    }

    @Override // rtb
    public final int k(int i) {
        return i(i);
    }

    @Override // rtb
    public final void j(int i, int i2) {
    }
}
