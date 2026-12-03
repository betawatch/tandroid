// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class n79 extends ImageView {
    public HashMap a;
    public k79 b;
    public l79 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.stop();
        }
        l79 l79Var = this.c;
        if (l79Var != null) {
            l79Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        k79 k79Var = this.b;
        return k79Var != null && k79Var.l0;
    }

    public final void d() {
        k79 k79Var = this.b;
        if (k79Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (k79Var != null) {
                k79Var.start();
            }
            l79 l79Var = this.c;
            if (l79Var != null) {
                l79Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new k79(i, ol.M(i2), ol.M(i3), false, iArr));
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
        cr5 cr5Var;
        String str;
        ?? r1;
        boolean z;
        l79 l79Var = this.c;
        if (l79Var != null) {
            l79Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        l79 l79Var2 = new l79(this);
        this.c = l79Var2;
        l79Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            cr5Var = cr5.g(str2);
            str = ig4.m(i, i2, "_");
        } else {
            cr5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = pe4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(cr5.b(document), i + "_" + i2 + "_lastframe", cr5.c(x, document), ig4.m(i, i2, "_"), cr5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                bmb d = mr3.d(document.thumbs, wtb.m6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(cr5.b(document), i + "_" + i2 + "", cr5.c(x, document), ig4.m(i, i2, "_"), cr5Var, str, d, 0L, null, document, 1);
                l79 l79Var3 = this.c;
                l79Var3.S0 = true;
                l79Var3.p0(this);
                z = this.d;
                l79 l79Var4 = this.c;
                if (z) {
                    l79Var4.M(r1);
                } else {
                    l79Var4.M(1);
                    l79 l79Var5 = this.c;
                    l79Var5.v0 = true;
                    l79Var5.u0 = true;
                }
                l79 l79Var6 = this.c;
                Integer num = this.h;
                l79Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new m79(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            l79 l79Var7 = this.c;
            cr5 b = cr5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (cr5Var == null) {
                cr5Var = cr5.c(x, document);
            }
            l79Var7.Z(b, str3, cr5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        l79 l79Var32 = this.c;
        l79Var32.S0 = true;
        l79Var32.p0(this);
        z = this.d;
        l79 l79Var42 = this.c;
        if (z) {
        }
        l79 l79Var62 = this.c;
        Integer num2 = this.h;
        l79Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new m79(this, i, i2));
        if (this.e) {
        }
    }

    public k79 getAnimatedDrawable() {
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
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.M(i, str);
        }
    }

    public final void i() {
        k79 k79Var = this.b;
        if (k79Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (k79Var != null) {
                k79Var.stop();
            }
            l79 l79Var = this.c;
            if (l79Var != null) {
                l79Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        l79 l79Var = this.c;
        if (l79Var != null) {
            l79Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.stop();
        }
        l79 l79Var = this.c;
        if (l79Var != null) {
            l79Var.K();
        }
    }

    public void setAnimation(k79 k79Var) {
        if (this.b == k79Var) {
            return;
        }
        l79 l79Var = this.c;
        if (l79Var != null) {
            l79Var.K();
            this.c = null;
        }
        this.b = k79Var;
        k79Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                k79 k79Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                k79Var2.s.put(str, num);
                k79Var2.C();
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
        l79 l79Var = this.c;
        if (l79Var != null) {
            l79Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.P(true, f);
        }
    }

    public void c() {
    }
}
