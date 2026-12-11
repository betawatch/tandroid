// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ca9 extends ImageView {
    public HashMap a;
    public z99 b;
    public aa9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.stop();
        }
        aa9 aa9Var = this.c;
        if (aa9Var != null) {
            aa9Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        z99 z99Var = this.b;
        return z99Var != null && z99Var.l0;
    }

    public final void d() {
        z99 z99Var = this.b;
        if (z99Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (z99Var != null) {
                z99Var.start();
            }
            aa9 aa9Var = this.c;
            if (aa9Var != null) {
                aa9Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new z99(i, am.M(i2), am.M(i3), false, iArr));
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
        vs5 vs5Var;
        String str;
        ?? r1;
        boolean z;
        aa9 aa9Var = this.c;
        if (aa9Var != null) {
            aa9Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        aa9 aa9Var2 = new aa9(this);
        this.c = aa9Var2;
        aa9Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            vs5Var = vs5.g(str2);
            str = ah4.m(i, i2, "_");
        } else {
            vs5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = gf4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(vs5.b(document), i + "_" + i2 + "_lastframe", vs5.c(x, document), ah4.m(i, i2, "_"), vs5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                pob d = ur3.d(document.thumbs, jwb.m6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(vs5.b(document), i + "_" + i2 + "", vs5.c(x, document), ah4.m(i, i2, "_"), vs5Var, str, d, 0L, null, document, 1);
                aa9 aa9Var3 = this.c;
                aa9Var3.S0 = true;
                aa9Var3.p0(this);
                z = this.d;
                aa9 aa9Var4 = this.c;
                if (z) {
                    aa9Var4.M(r1);
                } else {
                    aa9Var4.M(1);
                    aa9 aa9Var5 = this.c;
                    aa9Var5.v0 = true;
                    aa9Var5.u0 = true;
                }
                aa9 aa9Var6 = this.c;
                Integer num = this.h;
                aa9Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new ba9(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            aa9 aa9Var7 = this.c;
            vs5 b = vs5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (vs5Var == null) {
                vs5Var = vs5.c(x, document);
            }
            aa9Var7.Z(b, str3, vs5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        aa9 aa9Var32 = this.c;
        aa9Var32.S0 = true;
        aa9Var32.p0(this);
        z = this.d;
        aa9 aa9Var42 = this.c;
        if (z) {
        }
        aa9 aa9Var62 = this.c;
        Integer num2 = this.h;
        aa9Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new ba9(this, i, i2));
        if (this.e) {
        }
    }

    public z99 getAnimatedDrawable() {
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
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.M(i, str);
        }
    }

    public final void i() {
        z99 z99Var = this.b;
        if (z99Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (z99Var != null) {
                z99Var.stop();
            }
            aa9 aa9Var = this.c;
            if (aa9Var != null) {
                aa9Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        aa9 aa9Var = this.c;
        if (aa9Var != null) {
            aa9Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.stop();
        }
        aa9 aa9Var = this.c;
        if (aa9Var != null) {
            aa9Var.K();
        }
    }

    public void setAnimation(z99 z99Var) {
        if (this.b == z99Var) {
            return;
        }
        aa9 aa9Var = this.c;
        if (aa9Var != null) {
            aa9Var.K();
            this.c = null;
        }
        this.b = z99Var;
        z99Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                z99 z99Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                z99Var2.s.put(str, num);
                z99Var2.C();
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
        aa9 aa9Var = this.c;
        if (aa9Var != null) {
            aa9Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.P(true, f);
        }
    }

    public void c() {
    }
}
