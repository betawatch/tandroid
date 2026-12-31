// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class d79 extends ImageView {
    public HashMap a;
    public a79 b;
    public b79 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.stop();
        }
        b79 b79Var = this.c;
        if (b79Var != null) {
            b79Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        a79 a79Var = this.b;
        return a79Var != null && a79Var.m0;
    }

    public final void d() {
        a79 a79Var = this.b;
        if (a79Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (a79Var != null) {
                a79Var.start();
            }
            b79 b79Var = this.c;
            if (b79Var != null) {
                b79Var.u0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new a79(i, pm.M(i2), pm.M(i3), false, iArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0113  */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i, int i2, TLRPC.Document document) {
        tq5 tq5Var;
        String str;
        ?? r1;
        boolean z;
        b79 b79Var = this.c;
        if (b79Var != null) {
            b79Var.J();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        b79 b79Var2 = new b79(this);
        this.c = b79Var2;
        b79Var2.C1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            tq5Var = tq5.g(str2);
            str = of4.p(i, i2, "_");
        } else {
            tq5Var = null;
            str = null;
        }
        TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.W(tq5.c(document), i + "_" + i2 + "_lastframe", tq5.d(y, document), of4.p(i, i2, "_"), tq5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                ijb d = lr3.d(document.thumbs, ave.g6, 0.2f, false);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                r1 = 0;
                this.c.W(tq5.c(document), i + "_" + i2 + "", tq5.d(y, document), of4.p(i, i2, "_"), tq5Var, str, d, 0L, null, document, 1);
                b79 b79Var3 = this.c;
                b79Var3.V0 = true;
                b79Var3.n0(this);
                z = this.d;
                b79 b79Var4 = this.c;
                if (z) {
                    b79Var4.L(r1);
                } else {
                    b79Var4.L(1);
                    b79 b79Var5 = this.c;
                    b79Var5.y0 = true;
                    b79Var5.x0 = true;
                }
                b79 b79Var6 = this.c;
                Integer num = this.h;
                b79Var6.k0(num == null ? num.intValue() : 7);
                this.c.E1 = r1;
                setImageDrawable(new c79(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.H();
                return;
            }
            b79 b79Var7 = this.c;
            tq5 c = tq5.c(document);
            String str3 = i + "_" + i2 + "_g";
            if (tq5Var == null) {
                tq5Var = tq5.d(y, document);
            }
            b79Var7.X(c, str3, tq5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        b79 b79Var32 = this.c;
        b79Var32.V0 = true;
        b79Var32.n0(this);
        z = this.d;
        b79 b79Var42 = this.c;
        if (z) {
        }
        b79 b79Var62 = this.c;
        Integer num2 = this.h;
        b79Var62.k0(num2 == null ? num2.intValue() : 7);
        this.c.E1 = r1;
        setImageDrawable(new c79(this, i, i2));
        if (this.e) {
        }
    }

    public a79 getAnimatedDrawable() {
        return this.b;
    }

    public ImageReceiver getImageReceiver() {
        return this.c;
    }

    public final void h(int i, String str) {
        HashMap hashMap = this.a;
        if (hashMap == null) {
            hashMap = new HashMap();
            this.a = hashMap;
        }
        hashMap.put(str, Integer.valueOf(i));
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.M(i, str);
        }
    }

    public final void i() {
        a79 a79Var = this.b;
        if (a79Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (a79Var != null) {
                a79Var.stop();
            }
            b79 b79Var = this.c;
            if (b79Var != null) {
                b79Var.v0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        b79 b79Var = this.c;
        if (b79Var != null) {
            b79Var.H();
            if (this.f) {
                this.c.u0(false);
            }
        }
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.stop();
        }
        b79 b79Var = this.c;
        if (b79Var != null) {
            b79Var.J();
        }
    }

    public void setAnimation(a79 a79Var) {
        if (this.b == a79Var) {
            return;
        }
        b79 b79Var = this.c;
        if (b79Var != null) {
            b79Var.J();
            this.c = null;
        }
        this.b = a79Var;
        a79Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                a79 a79Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                a79Var2.s.put(str, num);
                a79Var2.C();
            }
            this.b.j();
        }
        this.b.F(true);
        setImageDrawable(this.b);
    }

    public void setAutoRepeat(boolean z) {
        this.d = z;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        this.b = null;
    }

    public void setLayerNum(Integer num) {
        this.h = num;
        b79 b79Var = this.c;
        if (b79Var != null) {
            b79Var.k0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.P(true, f);
        }
    }

    public void c() {
    }
}
