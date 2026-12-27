// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class tj9 extends ImageView {
    public HashMap a;
    public qj9 b;
    public rj9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.stop();
        }
        rj9 rj9Var = this.c;
        if (rj9Var != null) {
            rj9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        qj9 qj9Var = this.b;
        return qj9Var != null && qj9Var.m0;
    }

    public final void d() {
        qj9 qj9Var = this.b;
        if (qj9Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (qj9Var != null) {
                qj9Var.start();
            }
            rj9 rj9Var = this.c;
            if (rj9Var != null) {
                rj9Var.v0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new qj9(i, an.M(i2), an.M(i3), false, iArr));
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
        oz5 oz5Var;
        String str;
        ?? r1;
        boolean z;
        rj9 rj9Var = this.c;
        if (rj9Var != null) {
            rj9Var.J();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        rj9 rj9Var2 = new rj9(this);
        this.c = rj9Var2;
        rj9Var2.C1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            oz5Var = oz5.g(str2);
            str = kl4.o(i, i2, "_");
        } else {
            oz5Var = null;
            str = null;
        }
        TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.X(oz5.b(document), i + "_" + i2 + "_lastframe", oz5.c(y, document), kl4.o(i, i2, "_"), oz5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                j0c d = bw3.d(document.thumbs, ord.g6, 0.2f, false);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                r1 = 0;
                this.c.X(oz5.b(document), i + "_" + i2 + "", oz5.c(y, document), kl4.o(i, i2, "_"), oz5Var, str, d, 0L, null, document, 1);
                rj9 rj9Var3 = this.c;
                rj9Var3.V0 = true;
                rj9Var3.o0(this);
                z = this.d;
                rj9 rj9Var4 = this.c;
                if (z) {
                    rj9Var4.L(r1);
                } else {
                    rj9Var4.L(1);
                    rj9 rj9Var5 = this.c;
                    rj9Var5.y0 = true;
                    rj9Var5.x0 = true;
                }
                rj9 rj9Var6 = this.c;
                Integer num = this.h;
                rj9Var6.l0(num == null ? num.intValue() : 7);
                this.c.E1 = r1;
                setImageDrawable(new sj9(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.H();
                return;
            }
            rj9 rj9Var7 = this.c;
            oz5 b = oz5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (oz5Var == null) {
                oz5Var = oz5.c(y, document);
            }
            rj9Var7.Y(b, str3, oz5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        rj9 rj9Var32 = this.c;
        rj9Var32.V0 = true;
        rj9Var32.o0(this);
        z = this.d;
        rj9 rj9Var42 = this.c;
        if (z) {
        }
        rj9 rj9Var62 = this.c;
        Integer num2 = this.h;
        rj9Var62.l0(num2 == null ? num2.intValue() : 7);
        this.c.E1 = r1;
        setImageDrawable(new sj9(this, i, i2));
        if (this.e) {
        }
    }

    public qj9 getAnimatedDrawable() {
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
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.M(i, str);
        }
    }

    public final void i() {
        qj9 qj9Var = this.b;
        if (qj9Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (qj9Var != null) {
                qj9Var.stop();
            }
            rj9 rj9Var = this.c;
            if (rj9Var != null) {
                rj9Var.w0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        rj9 rj9Var = this.c;
        if (rj9Var != null) {
            rj9Var.H();
            if (this.f) {
                this.c.v0(false);
            }
        }
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.stop();
        }
        rj9 rj9Var = this.c;
        if (rj9Var != null) {
            rj9Var.J();
        }
    }

    public void setAnimation(qj9 qj9Var) {
        if (this.b == qj9Var) {
            return;
        }
        rj9 rj9Var = this.c;
        if (rj9Var != null) {
            rj9Var.J();
            this.c = null;
        }
        this.b = qj9Var;
        qj9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                qj9 qj9Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                qj9Var2.s.put(str, num);
                qj9Var2.C();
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
        rj9 rj9Var = this.c;
        if (rj9Var != null) {
            rj9Var.l0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.P(true, f);
        }
    }

    public void c() {
    }
}
