// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class hb9 extends ImageView {
    public HashMap a;
    public eb9 b;
    public fb9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        eb9 eb9Var = this.b;
        if (eb9Var != null) {
            eb9Var.stop();
        }
        fb9 fb9Var = this.c;
        if (fb9Var != null) {
            fb9Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        eb9 eb9Var = this.b;
        return eb9Var != null && eb9Var.l0;
    }

    public final void d() {
        eb9 eb9Var = this.b;
        if (eb9Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (eb9Var != null) {
                eb9Var.start();
            }
            fb9 fb9Var = this.c;
            if (fb9Var != null) {
                fb9Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new eb9(i, bm.M(i2), bm.M(i3), false, iArr));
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
        tt5 tt5Var;
        String str;
        ?? r1;
        boolean z;
        fb9 fb9Var = this.c;
        if (fb9Var != null) {
            fb9Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        fb9 fb9Var2 = new fb9(this);
        this.c = fb9Var2;
        fb9Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            tt5Var = tt5.g(str2);
            str = jo4.m(i, i2, "_");
        } else {
            tt5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = xf4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(tt5.b(document), i + "_" + i2 + "_lastframe", tt5.c(x, document), jo4.m(i, i2, "_"), tt5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                lqb d = ls3.d(document.thumbs, eyb.g6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(tt5.b(document), i + "_" + i2 + "", tt5.c(x, document), jo4.m(i, i2, "_"), tt5Var, str, d, 0L, null, document, 1);
                fb9 fb9Var3 = this.c;
                fb9Var3.S0 = true;
                fb9Var3.p0(this);
                z = this.d;
                fb9 fb9Var4 = this.c;
                if (z) {
                    fb9Var4.M(r1);
                } else {
                    fb9Var4.M(1);
                    fb9 fb9Var5 = this.c;
                    fb9Var5.v0 = true;
                    fb9Var5.u0 = true;
                }
                fb9 fb9Var6 = this.c;
                Integer num = this.h;
                fb9Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new gb9(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            fb9 fb9Var7 = this.c;
            tt5 b = tt5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (tt5Var == null) {
                tt5Var = tt5.c(x, document);
            }
            fb9Var7.Z(b, str3, tt5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        fb9 fb9Var32 = this.c;
        fb9Var32.S0 = true;
        fb9Var32.p0(this);
        z = this.d;
        fb9 fb9Var42 = this.c;
        if (z) {
        }
        fb9 fb9Var62 = this.c;
        Integer num2 = this.h;
        fb9Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new gb9(this, i, i2));
        if (this.e) {
        }
    }

    public eb9 getAnimatedDrawable() {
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
        eb9 eb9Var = this.b;
        if (eb9Var != null) {
            eb9Var.M(i, str);
        }
    }

    public final void i() {
        eb9 eb9Var = this.b;
        if (eb9Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (eb9Var != null) {
                eb9Var.stop();
            }
            fb9 fb9Var = this.c;
            if (fb9Var != null) {
                fb9Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        fb9 fb9Var = this.c;
        if (fb9Var != null) {
            fb9Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        eb9 eb9Var = this.b;
        if (eb9Var != null) {
            eb9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        eb9 eb9Var = this.b;
        if (eb9Var != null) {
            eb9Var.stop();
        }
        fb9 fb9Var = this.c;
        if (fb9Var != null) {
            fb9Var.K();
        }
    }

    public void setAnimation(eb9 eb9Var) {
        if (this.b == eb9Var) {
            return;
        }
        fb9 fb9Var = this.c;
        if (fb9Var != null) {
            fb9Var.K();
            this.c = null;
        }
        this.b = eb9Var;
        eb9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                eb9 eb9Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                eb9Var2.s.put(str, num);
                eb9Var2.C();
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
        fb9 fb9Var = this.c;
        if (fb9Var != null) {
            fb9Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        eb9 eb9Var = this.b;
        if (eb9Var != null) {
            eb9Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        eb9 eb9Var = this.b;
        if (eb9Var != null) {
            eb9Var.P(true, f);
        }
    }

    public void c() {
    }
}
