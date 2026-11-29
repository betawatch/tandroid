// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class t49 extends ImageView {
    public HashMap a;
    public q49 b;
    public r49 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.stop();
        }
        r49 r49Var = this.c;
        if (r49Var != null) {
            r49Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        q49 q49Var = this.b;
        return q49Var != null && q49Var.l0;
    }

    public final void d() {
        q49 q49Var = this.b;
        if (q49Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (q49Var != null) {
                q49Var.start();
            }
            r49 r49Var = this.c;
            if (r49Var != null) {
                r49Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new q49(i, hm.L(i2), hm.L(i3), false, iArr));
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
        ep5 ep5Var;
        String str;
        ?? r1;
        boolean z;
        r49 r49Var = this.c;
        if (r49Var != null) {
            r49Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        r49 r49Var2 = new r49(this);
        this.c = r49Var2;
        r49Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            ep5Var = ep5.g(str2);
            str = te4.m(i, i2, "_");
        } else {
            ep5Var = null;
            str = null;
        }
        TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(ep5.b(document), i + "_" + i2 + "_lastframe", ep5.c(w, document), te4.m(i, i2, "_"), ep5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                gjb d = sq3.d(document.thumbs, brb.m6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(ep5.b(document), i + "_" + i2 + "", ep5.c(w, document), te4.m(i, i2, "_"), ep5Var, str, d, 0L, null, document, 1);
                r49 r49Var3 = this.c;
                r49Var3.S0 = true;
                r49Var3.p0(this);
                z = this.d;
                r49 r49Var4 = this.c;
                if (z) {
                    r49Var4.M(r1);
                } else {
                    r49Var4.M(1);
                    r49 r49Var5 = this.c;
                    r49Var5.v0 = true;
                    r49Var5.u0 = true;
                }
                r49 r49Var6 = this.c;
                Integer num = this.h;
                r49Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new s49(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            r49 r49Var7 = this.c;
            ep5 b = ep5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (ep5Var == null) {
                ep5Var = ep5.c(w, document);
            }
            r49Var7.Z(b, str3, ep5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        r49 r49Var32 = this.c;
        r49Var32.S0 = true;
        r49Var32.p0(this);
        z = this.d;
        r49 r49Var42 = this.c;
        if (z) {
        }
        r49 r49Var62 = this.c;
        Integer num2 = this.h;
        r49Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new s49(this, i, i2));
        if (this.e) {
        }
    }

    public q49 getAnimatedDrawable() {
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
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.L(i, str);
        }
    }

    public final void i() {
        q49 q49Var = this.b;
        if (q49Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (q49Var != null) {
                q49Var.stop();
            }
            r49 r49Var = this.c;
            if (r49Var != null) {
                r49Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        r49 r49Var = this.c;
        if (r49Var != null) {
            r49Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.stop();
        }
        r49 r49Var = this.c;
        if (r49Var != null) {
            r49Var.K();
        }
    }

    public void setAnimation(q49 q49Var) {
        if (this.b == q49Var) {
            return;
        }
        r49 r49Var = this.c;
        if (r49Var != null) {
            r49Var.K();
            this.c = null;
        }
        this.b = q49Var;
        q49Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                q49 q49Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                q49Var2.s.put(str, num);
                q49Var2.B();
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
        r49 r49Var = this.c;
        if (r49Var != null) {
            r49Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.O(true, f);
        }
    }

    public void c() {
    }
}
