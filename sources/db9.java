// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class db9 extends ImageView {
    public HashMap a;
    public ab9 b;
    public bb9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.stop();
        }
        bb9 bb9Var = this.c;
        if (bb9Var != null) {
            bb9Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        ab9 ab9Var = this.b;
        return ab9Var != null && ab9Var.l0;
    }

    public final void d() {
        ab9 ab9Var = this.b;
        if (ab9Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (ab9Var != null) {
                ab9Var.start();
            }
            bb9 bb9Var = this.c;
            if (bb9Var != null) {
                bb9Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new ab9(i, bm.M(i2), bm.M(i3), false, iArr));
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
        qt5 qt5Var;
        String str;
        ?? r1;
        boolean z;
        bb9 bb9Var = this.c;
        if (bb9Var != null) {
            bb9Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        bb9 bb9Var2 = new bb9(this);
        this.c = bb9Var2;
        bb9Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            qt5Var = qt5.g(str2);
            str = go4.m(i, i2, "_");
        } else {
            qt5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = uf4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(qt5.b(document), i + "_" + i2 + "_lastframe", qt5.c(x, document), go4.m(i, i2, "_"), qt5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                aqb d = is3.d(document.thumbs, vxb.g6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(qt5.b(document), i + "_" + i2 + "", qt5.c(x, document), go4.m(i, i2, "_"), qt5Var, str, d, 0L, null, document, 1);
                bb9 bb9Var3 = this.c;
                bb9Var3.S0 = true;
                bb9Var3.p0(this);
                z = this.d;
                bb9 bb9Var4 = this.c;
                if (z) {
                    bb9Var4.M(r1);
                } else {
                    bb9Var4.M(1);
                    bb9 bb9Var5 = this.c;
                    bb9Var5.v0 = true;
                    bb9Var5.u0 = true;
                }
                bb9 bb9Var6 = this.c;
                Integer num = this.h;
                bb9Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new cb9(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            bb9 bb9Var7 = this.c;
            qt5 b = qt5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (qt5Var == null) {
                qt5Var = qt5.c(x, document);
            }
            bb9Var7.Z(b, str3, qt5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        bb9 bb9Var32 = this.c;
        bb9Var32.S0 = true;
        bb9Var32.p0(this);
        z = this.d;
        bb9 bb9Var42 = this.c;
        if (z) {
        }
        bb9 bb9Var62 = this.c;
        Integer num2 = this.h;
        bb9Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new cb9(this, i, i2));
        if (this.e) {
        }
    }

    public ab9 getAnimatedDrawable() {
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
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.M(i, str);
        }
    }

    public final void i() {
        ab9 ab9Var = this.b;
        if (ab9Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (ab9Var != null) {
                ab9Var.stop();
            }
            bb9 bb9Var = this.c;
            if (bb9Var != null) {
                bb9Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        bb9 bb9Var = this.c;
        if (bb9Var != null) {
            bb9Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.stop();
        }
        bb9 bb9Var = this.c;
        if (bb9Var != null) {
            bb9Var.K();
        }
    }

    public void setAnimation(ab9 ab9Var) {
        if (this.b == ab9Var) {
            return;
        }
        bb9 bb9Var = this.c;
        if (bb9Var != null) {
            bb9Var.K();
            this.c = null;
        }
        this.b = ab9Var;
        ab9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                ab9 ab9Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                ab9Var2.s.put(str, num);
                ab9Var2.C();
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
        bb9 bb9Var = this.c;
        if (bb9Var != null) {
            bb9Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.P(true, f);
        }
    }

    public void c() {
    }
}
