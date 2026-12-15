// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class gb9 extends ImageView {
    public HashMap a;
    public db9 b;
    public eb9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        db9 db9Var = this.b;
        if (db9Var != null) {
            db9Var.stop();
        }
        eb9 eb9Var = this.c;
        if (eb9Var != null) {
            eb9Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        db9 db9Var = this.b;
        return db9Var != null && db9Var.l0;
    }

    public final void d() {
        db9 db9Var = this.b;
        if (db9Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (db9Var != null) {
                db9Var.start();
            }
            eb9 eb9Var = this.c;
            if (eb9Var != null) {
                eb9Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new db9(i, bm.M(i2), bm.M(i3), false, iArr));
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
        st5 st5Var;
        String str;
        ?? r1;
        boolean z;
        eb9 eb9Var = this.c;
        if (eb9Var != null) {
            eb9Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        eb9 eb9Var2 = new eb9(this);
        this.c = eb9Var2;
        eb9Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            st5Var = st5.g(str2);
            str = io4.m(i, i2, "_");
        } else {
            st5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = wf4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(st5.b(document), i + "_" + i2 + "_lastframe", st5.c(x, document), io4.m(i, i2, "_"), st5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                hqb d = ks3.d(document.thumbs, cyb.g6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(st5.b(document), i + "_" + i2 + "", st5.c(x, document), io4.m(i, i2, "_"), st5Var, str, d, 0L, null, document, 1);
                eb9 eb9Var3 = this.c;
                eb9Var3.S0 = true;
                eb9Var3.p0(this);
                z = this.d;
                eb9 eb9Var4 = this.c;
                if (z) {
                    eb9Var4.M(r1);
                } else {
                    eb9Var4.M(1);
                    eb9 eb9Var5 = this.c;
                    eb9Var5.v0 = true;
                    eb9Var5.u0 = true;
                }
                eb9 eb9Var6 = this.c;
                Integer num = this.h;
                eb9Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new fb9(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            eb9 eb9Var7 = this.c;
            st5 b = st5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (st5Var == null) {
                st5Var = st5.c(x, document);
            }
            eb9Var7.Z(b, str3, st5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        eb9 eb9Var32 = this.c;
        eb9Var32.S0 = true;
        eb9Var32.p0(this);
        z = this.d;
        eb9 eb9Var42 = this.c;
        if (z) {
        }
        eb9 eb9Var62 = this.c;
        Integer num2 = this.h;
        eb9Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new fb9(this, i, i2));
        if (this.e) {
        }
    }

    public db9 getAnimatedDrawable() {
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
        db9 db9Var = this.b;
        if (db9Var != null) {
            db9Var.M(i, str);
        }
    }

    public final void i() {
        db9 db9Var = this.b;
        if (db9Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (db9Var != null) {
                db9Var.stop();
            }
            eb9 eb9Var = this.c;
            if (eb9Var != null) {
                eb9Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        eb9 eb9Var = this.c;
        if (eb9Var != null) {
            eb9Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        db9 db9Var = this.b;
        if (db9Var != null) {
            db9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        db9 db9Var = this.b;
        if (db9Var != null) {
            db9Var.stop();
        }
        eb9 eb9Var = this.c;
        if (eb9Var != null) {
            eb9Var.K();
        }
    }

    public void setAnimation(db9 db9Var) {
        if (this.b == db9Var) {
            return;
        }
        eb9 eb9Var = this.c;
        if (eb9Var != null) {
            eb9Var.K();
            this.c = null;
        }
        this.b = db9Var;
        db9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                db9 db9Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                db9Var2.s.put(str, num);
                db9Var2.C();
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
        eb9 eb9Var = this.c;
        if (eb9Var != null) {
            eb9Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        db9 db9Var = this.b;
        if (db9Var != null) {
            db9Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        db9 db9Var = this.b;
        if (db9Var != null) {
            db9Var.P(true, f);
        }
    }

    public void c() {
    }
}
