// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class m49 extends ImageView {
    public HashMap a;
    public j49 b;
    public k49 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.stop();
        }
        k49 k49Var = this.c;
        if (k49Var != null) {
            k49Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        j49 j49Var = this.b;
        return j49Var != null && j49Var.l0;
    }

    public final void d() {
        j49 j49Var = this.b;
        if (j49Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (j49Var != null) {
                j49Var.start();
            }
            k49 k49Var = this.c;
            if (k49Var != null) {
                k49Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new j49(i, gl.M(i2), gl.M(i3), false, iArr));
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
        io5 io5Var;
        String str;
        ?? r1;
        boolean z;
        k49 k49Var = this.c;
        if (k49Var != null) {
            k49Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        k49 k49Var2 = new k49(this);
        this.c = k49Var2;
        k49Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            io5Var = io5.g(str2);
            str = me4.m(i, i2, "_");
        } else {
            io5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = tc4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(io5.b(document), i + "_" + i2 + "_lastframe", io5.c(x, document), me4.m(i, i2, "_"), io5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                wib d = vp3.d(document.thumbs, pqb.m6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(io5.b(document), i + "_" + i2 + "", io5.c(x, document), me4.m(i, i2, "_"), io5Var, str, d, 0L, null, document, 1);
                k49 k49Var3 = this.c;
                k49Var3.S0 = true;
                k49Var3.p0(this);
                z = this.d;
                k49 k49Var4 = this.c;
                if (z) {
                    k49Var4.M(r1);
                } else {
                    k49Var4.M(1);
                    k49 k49Var5 = this.c;
                    k49Var5.v0 = true;
                    k49Var5.u0 = true;
                }
                k49 k49Var6 = this.c;
                Integer num = this.h;
                k49Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new l49(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            k49 k49Var7 = this.c;
            io5 b = io5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (io5Var == null) {
                io5Var = io5.c(x, document);
            }
            k49Var7.Z(b, str3, io5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        k49 k49Var32 = this.c;
        k49Var32.S0 = true;
        k49Var32.p0(this);
        z = this.d;
        k49 k49Var42 = this.c;
        if (z) {
        }
        k49 k49Var62 = this.c;
        Integer num2 = this.h;
        k49Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new l49(this, i, i2));
        if (this.e) {
        }
    }

    public j49 getAnimatedDrawable() {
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
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.L(i, str);
        }
    }

    public final void i() {
        j49 j49Var = this.b;
        if (j49Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (j49Var != null) {
                j49Var.stop();
            }
            k49 k49Var = this.c;
            if (k49Var != null) {
                k49Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        k49 k49Var = this.c;
        if (k49Var != null) {
            k49Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.stop();
        }
        k49 k49Var = this.c;
        if (k49Var != null) {
            k49Var.K();
        }
    }

    public void setAnimation(j49 j49Var) {
        if (this.b == j49Var) {
            return;
        }
        k49 k49Var = this.c;
        if (k49Var != null) {
            k49Var.K();
            this.c = null;
        }
        this.b = j49Var;
        j49Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                j49 j49Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                j49Var2.s.put(str, num);
                j49Var2.B();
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
        k49 k49Var = this.c;
        if (k49Var != null) {
            k49Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.O(true, f);
        }
    }

    public void c() {
    }
}
