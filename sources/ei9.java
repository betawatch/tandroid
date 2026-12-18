// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ei9 extends ImageView {
    public HashMap a;
    public bi9 b;
    public ci9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.stop();
        }
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            ci9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        bi9 bi9Var = this.b;
        return bi9Var != null && bi9Var.m0;
    }

    public final void d() {
        bi9 bi9Var = this.b;
        if (bi9Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (bi9Var != null) {
                bi9Var.start();
            }
            ci9 ci9Var = this.c;
            if (ci9Var != null) {
                ci9Var.v0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new bi9(i, cm.M(i2), cm.M(i3), false, iArr));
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
        qy5 qy5Var;
        String str;
        ?? r1;
        boolean z;
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            ci9Var.J();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        ci9 ci9Var2 = new ci9(this);
        this.c = ci9Var2;
        ci9Var2.C1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            qy5Var = qy5.g(str2);
            str = nk4.o(i, i2, "_");
        } else {
            qy5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.X(qy5.b(document), i + "_" + i2 + "_lastframe", qy5.c(x, document), nk4.o(i, i2, "_"), qy5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                oyb d = av3.d(document.thumbs, j6c.g6, 0.2f, false);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                r1 = 0;
                this.c.X(qy5.b(document), i + "_" + i2 + "", qy5.c(x, document), nk4.o(i, i2, "_"), qy5Var, str, d, 0L, null, document, 1);
                ci9 ci9Var3 = this.c;
                ci9Var3.V0 = true;
                ci9Var3.o0(this);
                z = this.d;
                ci9 ci9Var4 = this.c;
                if (z) {
                    ci9Var4.L(r1);
                } else {
                    ci9Var4.L(1);
                    ci9 ci9Var5 = this.c;
                    ci9Var5.y0 = true;
                    ci9Var5.x0 = true;
                }
                ci9 ci9Var6 = this.c;
                Integer num = this.h;
                ci9Var6.l0(num == null ? num.intValue() : 7);
                this.c.E1 = r1;
                setImageDrawable(new di9(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.H();
                return;
            }
            ci9 ci9Var7 = this.c;
            qy5 b = qy5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (qy5Var == null) {
                qy5Var = qy5.c(x, document);
            }
            ci9Var7.Y(b, str3, qy5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        ci9 ci9Var32 = this.c;
        ci9Var32.V0 = true;
        ci9Var32.o0(this);
        z = this.d;
        ci9 ci9Var42 = this.c;
        if (z) {
        }
        ci9 ci9Var62 = this.c;
        Integer num2 = this.h;
        ci9Var62.l0(num2 == null ? num2.intValue() : 7);
        this.c.E1 = r1;
        setImageDrawable(new di9(this, i, i2));
        if (this.e) {
        }
    }

    public bi9 getAnimatedDrawable() {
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
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.M(i, str);
        }
    }

    public final void i() {
        bi9 bi9Var = this.b;
        if (bi9Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (bi9Var != null) {
                bi9Var.stop();
            }
            ci9 ci9Var = this.c;
            if (ci9Var != null) {
                ci9Var.w0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            ci9Var.H();
            if (this.f) {
                this.c.v0(false);
            }
        }
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.stop();
        }
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            ci9Var.J();
        }
    }

    public void setAnimation(bi9 bi9Var) {
        if (this.b == bi9Var) {
            return;
        }
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            ci9Var.J();
            this.c = null;
        }
        this.b = bi9Var;
        bi9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                bi9 bi9Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                bi9Var2.s.put(str, num);
                bi9Var2.C();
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
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            ci9Var.l0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.P(true, f);
        }
    }

    public void c() {
    }
}
