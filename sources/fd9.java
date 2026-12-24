// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class fd9 extends ImageView {
    public HashMap a;
    public cd9 b;
    public dd9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.stop();
        }
        dd9 dd9Var = this.c;
        if (dd9Var != null) {
            dd9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        cd9 cd9Var = this.b;
        return cd9Var != null && cd9Var.j0;
    }

    public final void d() {
        cd9 cd9Var = this.b;
        if (cd9Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (cd9Var != null) {
                cd9Var.start();
            }
            dd9 dd9Var = this.c;
            if (dd9Var != null) {
                dd9Var.u0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new cd9(i, bm.M(i2), bm.M(i3), false, iArr));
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
        gu5 gu5Var;
        String str;
        ?? r1;
        boolean z;
        dd9 dd9Var = this.c;
        if (dd9Var != null) {
            dd9Var.J();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        dd9 dd9Var2 = new dd9(this);
        this.c = dd9Var2;
        dd9Var2.z1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            gu5Var = gu5.g(str2);
            str = ho4.m(i, i2, "_");
        } else {
            gu5Var = null;
            str = null;
        }
        TLRPC.PhotoSize y = uf4.y(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.W(gu5.b(document), i + "_" + i2 + "_lastframe", gu5.c(y, document), ho4.m(i, i2, "_"), gu5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                tsb d = os3.d(document.thumbs, p0c.g6, 0.2f, false);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                r1 = 0;
                this.c.W(gu5.b(document), i + "_" + i2 + "", gu5.c(y, document), ho4.m(i, i2, "_"), gu5Var, str, d, 0L, null, document, 1);
                dd9 dd9Var3 = this.c;
                dd9Var3.S0 = true;
                dd9Var3.n0(this);
                z = this.d;
                dd9 dd9Var4 = this.c;
                if (z) {
                    dd9Var4.L(r1);
                } else {
                    dd9Var4.L(1);
                    dd9 dd9Var5 = this.c;
                    dd9Var5.v0 = true;
                    dd9Var5.u0 = true;
                }
                dd9 dd9Var6 = this.c;
                Integer num = this.h;
                dd9Var6.k0(num == null ? num.intValue() : 7);
                this.c.B1 = r1;
                setImageDrawable(new ed9(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.H();
                return;
            }
            dd9 dd9Var7 = this.c;
            gu5 b = gu5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (gu5Var == null) {
                gu5Var = gu5.c(y, document);
            }
            dd9Var7.X(b, str3, gu5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        dd9 dd9Var32 = this.c;
        dd9Var32.S0 = true;
        dd9Var32.n0(this);
        z = this.d;
        dd9 dd9Var42 = this.c;
        if (z) {
        }
        dd9 dd9Var62 = this.c;
        Integer num2 = this.h;
        dd9Var62.k0(num2 == null ? num2.intValue() : 7);
        this.c.B1 = r1;
        setImageDrawable(new ed9(this, i, i2));
        if (this.e) {
        }
    }

    public cd9 getAnimatedDrawable() {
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
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.M(i, str);
        }
    }

    public final void i() {
        cd9 cd9Var = this.b;
        if (cd9Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (cd9Var != null) {
                cd9Var.stop();
            }
            dd9 dd9Var = this.c;
            if (dd9Var != null) {
                dd9Var.v0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        dd9 dd9Var = this.c;
        if (dd9Var != null) {
            dd9Var.H();
            if (this.f) {
                this.c.u0(false);
            }
        }
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.stop();
        }
        dd9 dd9Var = this.c;
        if (dd9Var != null) {
            dd9Var.J();
        }
    }

    public void setAnimation(cd9 cd9Var) {
        if (this.b == cd9Var) {
            return;
        }
        dd9 dd9Var = this.c;
        if (dd9Var != null) {
            dd9Var.J();
            this.c = null;
        }
        this.b = cd9Var;
        cd9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                cd9 cd9Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                cd9Var2.s.put(str, num);
                cd9Var2.C();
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
        dd9 dd9Var = this.c;
        if (dd9Var != null) {
            dd9Var.k0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.s0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.P(true, f);
        }
    }

    public void c() {
    }
}
