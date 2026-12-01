// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class u69 extends ImageView {
    public HashMap a;
    public r69 b;
    public s69 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.stop();
        }
        s69 s69Var = this.c;
        if (s69Var != null) {
            s69Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        r69 r69Var = this.b;
        return r69Var != null && r69Var.l0;
    }

    public final void d() {
        r69 r69Var = this.b;
        if (r69Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (r69Var != null) {
                r69Var.start();
            }
            s69 s69Var = this.c;
            if (s69Var != null) {
                s69Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new r69(i, gl.M(i2), gl.M(i3), false, iArr));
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
        jq5 jq5Var;
        String str;
        ?? r1;
        boolean z;
        s69 s69Var = this.c;
        if (s69Var != null) {
            s69Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        s69 s69Var2 = new s69(this);
        this.c = s69Var2;
        s69Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            jq5Var = jq5.g(str2);
            str = of4.n(i, i2, "_");
        } else {
            jq5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = vd4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(jq5.b(document), i + "_" + i2 + "_lastframe", jq5.c(x, document), of4.n(i, i2, "_"), jq5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                ilb d = sq3.d(document.thumbs, ctb.m6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(jq5.b(document), i + "_" + i2 + "", jq5.c(x, document), of4.n(i, i2, "_"), jq5Var, str, d, 0L, null, document, 1);
                s69 s69Var3 = this.c;
                s69Var3.S0 = true;
                s69Var3.p0(this);
                z = this.d;
                s69 s69Var4 = this.c;
                if (z) {
                    s69Var4.M(r1);
                } else {
                    s69Var4.M(1);
                    s69 s69Var5 = this.c;
                    s69Var5.v0 = true;
                    s69Var5.u0 = true;
                }
                s69 s69Var6 = this.c;
                Integer num = this.h;
                s69Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new t69(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            s69 s69Var7 = this.c;
            jq5 b = jq5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (jq5Var == null) {
                jq5Var = jq5.c(x, document);
            }
            s69Var7.Z(b, str3, jq5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        s69 s69Var32 = this.c;
        s69Var32.S0 = true;
        s69Var32.p0(this);
        z = this.d;
        s69 s69Var42 = this.c;
        if (z) {
        }
        s69 s69Var62 = this.c;
        Integer num2 = this.h;
        s69Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new t69(this, i, i2));
        if (this.e) {
        }
    }

    public r69 getAnimatedDrawable() {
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
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.L(i, str);
        }
    }

    public final void i() {
        r69 r69Var = this.b;
        if (r69Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (r69Var != null) {
                r69Var.stop();
            }
            s69 s69Var = this.c;
            if (s69Var != null) {
                s69Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        s69 s69Var = this.c;
        if (s69Var != null) {
            s69Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.stop();
        }
        s69 s69Var = this.c;
        if (s69Var != null) {
            s69Var.K();
        }
    }

    public void setAnimation(r69 r69Var) {
        if (this.b == r69Var) {
            return;
        }
        s69 s69Var = this.c;
        if (s69Var != null) {
            s69Var.K();
            this.c = null;
        }
        this.b = r69Var;
        r69Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                r69 r69Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                r69Var2.s.put(str, num);
                r69Var2.B();
            }
            this.b.j();
        }
        this.b.E(true);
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
        s69 s69Var = this.c;
        if (s69Var != null) {
            s69Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.O(true, f);
        }
    }

    public void c() {
    }
}
