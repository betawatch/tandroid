// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class lc9 extends ImageView {
    public HashMap a;
    public ic9 b;
    public jc9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.stop();
        }
        jc9 jc9Var = this.c;
        if (jc9Var != null) {
            jc9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        ic9 ic9Var = this.b;
        return ic9Var != null && ic9Var.m0;
    }

    public final void d() {
        ic9 ic9Var = this.b;
        if (ic9Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (ic9Var != null) {
                ic9Var.start();
            }
            jc9 jc9Var = this.c;
            if (jc9Var != null) {
                jc9Var.u0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new ic9(i, nm.M(i2), nm.M(i3), false, iArr));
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
        au5 au5Var;
        String str;
        ?? r1;
        boolean z;
        jc9 jc9Var = this.c;
        if (jc9Var != null) {
            jc9Var.J();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        jc9 jc9Var2 = new jc9(this);
        this.c = jc9Var2;
        jc9Var2.C1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            au5Var = au5.g(str2);
            str = sh4.o(i, i2, "_");
        } else {
            au5Var = null;
            str = null;
        }
        TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.W(au5.b(document), i + "_" + i2 + "_lastframe", au5.c(y, document), sh4.o(i, i2, "_"), au5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                tqb d = bt3.d(document.thumbs, yle.g6, 0.2f, false);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                r1 = 0;
                this.c.W(au5.b(document), i + "_" + i2 + "", au5.c(y, document), sh4.o(i, i2, "_"), au5Var, str, d, 0L, null, document, 1);
                jc9 jc9Var3 = this.c;
                jc9Var3.V0 = true;
                jc9Var3.n0(this);
                z = this.d;
                jc9 jc9Var4 = this.c;
                if (z) {
                    jc9Var4.L(r1);
                } else {
                    jc9Var4.L(1);
                    jc9 jc9Var5 = this.c;
                    jc9Var5.y0 = true;
                    jc9Var5.x0 = true;
                }
                jc9 jc9Var6 = this.c;
                Integer num = this.h;
                jc9Var6.k0(num == null ? num.intValue() : 7);
                this.c.E1 = r1;
                setImageDrawable(new kc9(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.H();
                return;
            }
            jc9 jc9Var7 = this.c;
            au5 b = au5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (au5Var == null) {
                au5Var = au5.c(y, document);
            }
            jc9Var7.X(b, str3, au5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        jc9 jc9Var32 = this.c;
        jc9Var32.V0 = true;
        jc9Var32.n0(this);
        z = this.d;
        jc9 jc9Var42 = this.c;
        if (z) {
        }
        jc9 jc9Var62 = this.c;
        Integer num2 = this.h;
        jc9Var62.k0(num2 == null ? num2.intValue() : 7);
        this.c.E1 = r1;
        setImageDrawable(new kc9(this, i, i2));
        if (this.e) {
        }
    }

    public ic9 getAnimatedDrawable() {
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
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.M(i, str);
        }
    }

    public final void i() {
        ic9 ic9Var = this.b;
        if (ic9Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (ic9Var != null) {
                ic9Var.stop();
            }
            jc9 jc9Var = this.c;
            if (jc9Var != null) {
                jc9Var.v0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        jc9 jc9Var = this.c;
        if (jc9Var != null) {
            jc9Var.H();
            if (this.f) {
                this.c.u0(false);
            }
        }
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.stop();
        }
        jc9 jc9Var = this.c;
        if (jc9Var != null) {
            jc9Var.J();
        }
    }

    public void setAnimation(ic9 ic9Var) {
        if (this.b == ic9Var) {
            return;
        }
        jc9 jc9Var = this.c;
        if (jc9Var != null) {
            jc9Var.J();
            this.c = null;
        }
        this.b = ic9Var;
        ic9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                ic9 ic9Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                ic9Var2.s.put(str, num);
                ic9Var2.C();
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
        jc9 jc9Var = this.c;
        if (jc9Var != null) {
            jc9Var.k0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.P(true, f);
        }
    }

    public void c() {
    }
}
