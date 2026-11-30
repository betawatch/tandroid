// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class s59 extends ImageView {
    public HashMap a;
    public p59 b;
    public q59 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.stop();
        }
        q59 q59Var = this.c;
        if (q59Var != null) {
            q59Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        p59 p59Var = this.b;
        return p59Var != null && p59Var.l0;
    }

    public final void d() {
        p59 p59Var = this.b;
        if (p59Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (p59Var != null) {
                p59Var.start();
            }
            q59 q59Var = this.c;
            if (q59Var != null) {
                q59Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new p59(i, hl.M(i2), hl.M(i3), false, iArr));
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
        mp5 mp5Var;
        String str;
        ?? r1;
        boolean z;
        q59 q59Var = this.c;
        if (q59Var != null) {
            q59Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        q59 q59Var2 = new q59(this);
        this.c = q59Var2;
        q59Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            mp5Var = mp5.g(str2);
            str = se4.n(i, i2, "_");
        } else {
            mp5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = zc4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(mp5.b(document), i + "_" + i2 + "_lastframe", mp5.c(x, document), se4.n(i, i2, "_"), mp5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                dkb d = yp3.d(document.thumbs, xrb.m6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(mp5.b(document), i + "_" + i2 + "", mp5.c(x, document), se4.n(i, i2, "_"), mp5Var, str, d, 0L, null, document, 1);
                q59 q59Var3 = this.c;
                q59Var3.S0 = true;
                q59Var3.p0(this);
                z = this.d;
                q59 q59Var4 = this.c;
                if (z) {
                    q59Var4.M(r1);
                } else {
                    q59Var4.M(1);
                    q59 q59Var5 = this.c;
                    q59Var5.v0 = true;
                    q59Var5.u0 = true;
                }
                q59 q59Var6 = this.c;
                Integer num = this.h;
                q59Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new r59(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            q59 q59Var7 = this.c;
            mp5 b = mp5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (mp5Var == null) {
                mp5Var = mp5.c(x, document);
            }
            q59Var7.Z(b, str3, mp5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        q59 q59Var32 = this.c;
        q59Var32.S0 = true;
        q59Var32.p0(this);
        z = this.d;
        q59 q59Var42 = this.c;
        if (z) {
        }
        q59 q59Var62 = this.c;
        Integer num2 = this.h;
        q59Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new r59(this, i, i2));
        if (this.e) {
        }
    }

    public p59 getAnimatedDrawable() {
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
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.L(i, str);
        }
    }

    public final void i() {
        p59 p59Var = this.b;
        if (p59Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (p59Var != null) {
                p59Var.stop();
            }
            q59 q59Var = this.c;
            if (q59Var != null) {
                q59Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        q59 q59Var = this.c;
        if (q59Var != null) {
            q59Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.stop();
        }
        q59 q59Var = this.c;
        if (q59Var != null) {
            q59Var.K();
        }
    }

    public void setAnimation(p59 p59Var) {
        if (this.b == p59Var) {
            return;
        }
        q59 q59Var = this.c;
        if (q59Var != null) {
            q59Var.K();
            this.c = null;
        }
        this.b = p59Var;
        p59Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                p59 p59Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                p59Var2.s.put(str, num);
                p59Var2.B();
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
        q59 q59Var = this.c;
        if (q59Var != null) {
            q59Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.O(true, f);
        }
    }

    public void c() {
    }
}
