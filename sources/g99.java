// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class g99 extends ImageView {
    public HashMap a;
    public d99 b;
    public e99 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.stop();
        }
        e99 e99Var = this.c;
        if (e99Var != null) {
            e99Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        d99 d99Var = this.b;
        return d99Var != null && d99Var.l0;
    }

    public final void d() {
        d99 d99Var = this.b;
        if (d99Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (d99Var != null) {
                d99Var.start();
            }
            e99 e99Var = this.c;
            if (e99Var != null) {
                e99Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new d99(i, ul.M(i2), ul.M(i3), false, iArr));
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
        sr5 sr5Var;
        String str;
        ?? r1;
        boolean z;
        e99 e99Var = this.c;
        if (e99Var != null) {
            e99Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        e99 e99Var2 = new e99(this);
        this.c = e99Var2;
        e99Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            sr5Var = sr5.g(str2);
            str = xg4.m(i, i2, "_");
        } else {
            sr5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = df4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(sr5.b(document), i + "_" + i2 + "_lastframe", sr5.c(x, document), xg4.m(i, i2, "_"), sr5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                xnb d = sr3.d(document.thumbs, svb.m6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(sr5.b(document), i + "_" + i2 + "", sr5.c(x, document), xg4.m(i, i2, "_"), sr5Var, str, d, 0L, null, document, 1);
                e99 e99Var3 = this.c;
                e99Var3.S0 = true;
                e99Var3.p0(this);
                z = this.d;
                e99 e99Var4 = this.c;
                if (z) {
                    e99Var4.M(r1);
                } else {
                    e99Var4.M(1);
                    e99 e99Var5 = this.c;
                    e99Var5.v0 = true;
                    e99Var5.u0 = true;
                }
                e99 e99Var6 = this.c;
                Integer num = this.h;
                e99Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new f99(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            e99 e99Var7 = this.c;
            sr5 b = sr5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (sr5Var == null) {
                sr5Var = sr5.c(x, document);
            }
            e99Var7.Z(b, str3, sr5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        e99 e99Var32 = this.c;
        e99Var32.S0 = true;
        e99Var32.p0(this);
        z = this.d;
        e99 e99Var42 = this.c;
        if (z) {
        }
        e99 e99Var62 = this.c;
        Integer num2 = this.h;
        e99Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new f99(this, i, i2));
        if (this.e) {
        }
    }

    public d99 getAnimatedDrawable() {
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
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.M(i, str);
        }
    }

    public final void i() {
        d99 d99Var = this.b;
        if (d99Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (d99Var != null) {
                d99Var.stop();
            }
            e99 e99Var = this.c;
            if (e99Var != null) {
                e99Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        e99 e99Var = this.c;
        if (e99Var != null) {
            e99Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.stop();
        }
        e99 e99Var = this.c;
        if (e99Var != null) {
            e99Var.K();
        }
    }

    public void setAnimation(d99 d99Var) {
        if (this.b == d99Var) {
            return;
        }
        e99 e99Var = this.c;
        if (e99Var != null) {
            e99Var.K();
            this.c = null;
        }
        this.b = d99Var;
        d99Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                d99 d99Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                d99Var2.s.put(str, num);
                d99Var2.C();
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
        e99 e99Var = this.c;
        if (e99Var != null) {
            e99Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.P(true, f);
        }
    }

    public void c() {
    }
}
