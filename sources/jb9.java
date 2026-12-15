// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class jb9 extends ImageView {
    public HashMap a;
    public gb9 b;
    public hb9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.stop();
        }
        hb9 hb9Var = this.c;
        if (hb9Var != null) {
            hb9Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        gb9 gb9Var = this.b;
        return gb9Var != null && gb9Var.l0;
    }

    public final void d() {
        gb9 gb9Var = this.b;
        if (gb9Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (gb9Var != null) {
                gb9Var.start();
            }
            hb9 hb9Var = this.c;
            if (hb9Var != null) {
                hb9Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new gb9(i, bm.M(i2), bm.M(i3), false, iArr));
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
        vt5 vt5Var;
        String str;
        ?? r1;
        boolean z;
        hb9 hb9Var = this.c;
        if (hb9Var != null) {
            hb9Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        hb9 hb9Var2 = new hb9(this);
        this.c = hb9Var2;
        hb9Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            vt5Var = vt5.g(str2);
            str = jo4.m(i, i2, "_");
        } else {
            vt5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = xf4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(vt5.b(document), i + "_" + i2 + "_lastframe", vt5.c(x, document), jo4.m(i, i2, "_"), vt5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                nqb d = ls3.d(document.thumbs, gyb.g6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(vt5.b(document), i + "_" + i2 + "", vt5.c(x, document), jo4.m(i, i2, "_"), vt5Var, str, d, 0L, null, document, 1);
                hb9 hb9Var3 = this.c;
                hb9Var3.S0 = true;
                hb9Var3.p0(this);
                z = this.d;
                hb9 hb9Var4 = this.c;
                if (z) {
                    hb9Var4.M(r1);
                } else {
                    hb9Var4.M(1);
                    hb9 hb9Var5 = this.c;
                    hb9Var5.v0 = true;
                    hb9Var5.u0 = true;
                }
                hb9 hb9Var6 = this.c;
                Integer num = this.h;
                hb9Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new ib9(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            hb9 hb9Var7 = this.c;
            vt5 b = vt5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (vt5Var == null) {
                vt5Var = vt5.c(x, document);
            }
            hb9Var7.Z(b, str3, vt5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        hb9 hb9Var32 = this.c;
        hb9Var32.S0 = true;
        hb9Var32.p0(this);
        z = this.d;
        hb9 hb9Var42 = this.c;
        if (z) {
        }
        hb9 hb9Var62 = this.c;
        Integer num2 = this.h;
        hb9Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new ib9(this, i, i2));
        if (this.e) {
        }
    }

    public gb9 getAnimatedDrawable() {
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
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.M(i, str);
        }
    }

    public final void i() {
        gb9 gb9Var = this.b;
        if (gb9Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (gb9Var != null) {
                gb9Var.stop();
            }
            hb9 hb9Var = this.c;
            if (hb9Var != null) {
                hb9Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        hb9 hb9Var = this.c;
        if (hb9Var != null) {
            hb9Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.stop();
        }
        hb9 hb9Var = this.c;
        if (hb9Var != null) {
            hb9Var.K();
        }
    }

    public void setAnimation(gb9 gb9Var) {
        if (this.b == gb9Var) {
            return;
        }
        hb9 hb9Var = this.c;
        if (hb9Var != null) {
            hb9Var.K();
            this.c = null;
        }
        this.b = gb9Var;
        gb9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                gb9 gb9Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                gb9Var2.s.put(str, num);
                gb9Var2.C();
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
        hb9 hb9Var = this.c;
        if (hb9Var != null) {
            hb9Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.P(true, f);
        }
    }

    public void c() {
    }
}
