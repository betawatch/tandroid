// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lb7 implements ule {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final via d = new via();
    public final /* synthetic */ i78 e;

    public lb7(i78 i78Var) {
        this.e = i78Var;
        for (int i : nu8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(nm.M(Math.max(16, apa.S0) - 2));
        this.b.setTextSize(nm.M(Math.max(16, apa.S0) - 2));
        this.c.setTextSize(nm.M(15.0f));
        this.c.setTypeface(nm.o());
    }

    @Override // ule
    public final boolean a() {
        return this.e.G0;
    }

    @Override // ule
    public final ColorFilter b() {
        return yle.p3;
    }

    @Override // ule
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
                return yle.W0(str);
        }
    }

    @Override // ule
    public final via d() {
        return this.d;
    }

    @Override // ule
    public final boolean e() {
        return apa.B0;
    }

    @Override // ule
    public final int f(int i) {
        return h(i);
    }

    @Override // ule
    public final boolean g() {
        return false;
    }

    @Override // ule
    public final Drawable getDrawable(String str) {
        i78 i78Var = this.e;
        lb7 lb7Var = i78Var.I0;
        if (str.equals("drawableMsgIn")) {
            db7 db7Var = i78Var.J0;
            if (db7Var != null) {
                return db7Var;
            }
            db7 db7Var2 = new db7(0, false, false, lb7Var);
            i78Var.J0 = db7Var2;
            return db7Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            db7 db7Var3 = i78Var.K0;
            if (db7Var3 != null) {
                return db7Var3;
            }
            db7 db7Var4 = new db7(0, false, true, lb7Var);
            i78Var.K0 = db7Var4;
            return db7Var4;
        }
        if (str.equals("drawableMsgOut")) {
            db7 db7Var5 = i78Var.L0;
            if (db7Var5 != null) {
                return db7Var5;
            }
            db7 db7Var6 = new db7(0, true, false, lb7Var);
            i78Var.L0 = db7Var6;
            return db7Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            db7 db7Var7 = i78Var.M0;
            if (db7Var7 != null) {
                return db7Var7;
            }
            db7 db7Var8 = new db7(0, true, true, lb7Var);
            i78Var.M0 = db7Var8;
            return db7Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            db7 db7Var9 = i78Var.N0;
            if (db7Var9 == null) {
                db7Var9 = new db7(1, false, false, lb7Var);
                i78Var.N0 = db7Var9;
            }
            db7Var9.invalidateSelf();
            return i78Var.N0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            db7 db7Var10 = i78Var.O0;
            if (db7Var10 != null) {
                return db7Var10;
            }
            db7 db7Var11 = new db7(1, false, true, lb7Var);
            i78Var.O0 = db7Var11;
            return db7Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            db7 db7Var12 = i78Var.P0;
            if (db7Var12 != null) {
                return db7Var12;
            }
            db7 db7Var13 = new db7(1, true, false, lb7Var);
            i78Var.P0 = db7Var13;
            return db7Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return yle.R0(str);
        }
        db7 db7Var14 = i78Var.Q0;
        if (db7Var14 != null) {
            return db7Var14;
        }
        db7 db7Var15 = new db7(1, true, true, lb7Var);
        i78Var.Q0 = db7Var15;
        return db7Var15;
    }

    @Override // ule
    public final int h(int i) {
        return this.e.H0.get(i, yle.v0(null, i, false));
    }

    @Override // ule
    public final int j(int i) {
        return h(i);
    }

    @Override // ule
    public final void i(int i, int i2) {
    }
}
