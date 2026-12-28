// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class sa9 extends ImageView {
    public HashMap a;
    public pa9 b;
    public qa9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.stop();
        }
        qa9 qa9Var = this.c;
        if (qa9Var != null) {
            qa9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        pa9 pa9Var = this.b;
        return pa9Var != null && pa9Var.m0;
    }

    public final void d() {
        pa9 pa9Var = this.b;
        if (pa9Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (pa9Var != null) {
                pa9Var.start();
            }
            qa9 qa9Var = this.c;
            if (qa9Var != null) {
                qa9Var.u0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new pa9(i, nm.M(i2), nm.M(i3), false, iArr));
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
        yt5 yt5Var;
        String str;
        ?? r1;
        boolean z;
        qa9 qa9Var = this.c;
        if (qa9Var != null) {
            qa9Var.J();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        qa9 qa9Var2 = new qa9(this);
        this.c = qa9Var2;
        qa9Var2.C1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            yt5Var = yt5.g(str2);
            str = rh4.o(i, i2, "_");
        } else {
            yt5Var = null;
            str = null;
        }
        TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.W(yt5.b(document), i + "_" + i2 + "_lastframe", yt5.c(y, document), rh4.o(i, i2, "_"), yt5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                lob d = at3.d(document.thumbs, aje.g6, 0.2f, false);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                r1 = 0;
                this.c.W(yt5.b(document), i + "_" + i2 + "", yt5.c(y, document), rh4.o(i, i2, "_"), yt5Var, str, d, 0L, null, document, 1);
                qa9 qa9Var3 = this.c;
                qa9Var3.V0 = true;
                qa9Var3.n0(this);
                z = this.d;
                qa9 qa9Var4 = this.c;
                if (z) {
                    qa9Var4.L(r1);
                } else {
                    qa9Var4.L(1);
                    qa9 qa9Var5 = this.c;
                    qa9Var5.y0 = true;
                    qa9Var5.x0 = true;
                }
                qa9 qa9Var6 = this.c;
                Integer num = this.h;
                qa9Var6.k0(num == null ? num.intValue() : 7);
                this.c.E1 = r1;
                setImageDrawable(new ra9(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.H();
                return;
            }
            qa9 qa9Var7 = this.c;
            yt5 b = yt5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (yt5Var == null) {
                yt5Var = yt5.c(y, document);
            }
            qa9Var7.X(b, str3, yt5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        qa9 qa9Var32 = this.c;
        qa9Var32.V0 = true;
        qa9Var32.n0(this);
        z = this.d;
        qa9 qa9Var42 = this.c;
        if (z) {
        }
        qa9 qa9Var62 = this.c;
        Integer num2 = this.h;
        qa9Var62.k0(num2 == null ? num2.intValue() : 7);
        this.c.E1 = r1;
        setImageDrawable(new ra9(this, i, i2));
        if (this.e) {
        }
    }

    public pa9 getAnimatedDrawable() {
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
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.M(i, str);
        }
    }

    public final void i() {
        pa9 pa9Var = this.b;
        if (pa9Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (pa9Var != null) {
                pa9Var.stop();
            }
            qa9 qa9Var = this.c;
            if (qa9Var != null) {
                qa9Var.v0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        qa9 qa9Var = this.c;
        if (qa9Var != null) {
            qa9Var.H();
            if (this.f) {
                this.c.u0(false);
            }
        }
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.stop();
        }
        qa9 qa9Var = this.c;
        if (qa9Var != null) {
            qa9Var.J();
        }
    }

    public void setAnimation(pa9 pa9Var) {
        if (this.b == pa9Var) {
            return;
        }
        qa9 qa9Var = this.c;
        if (qa9Var != null) {
            qa9Var.J();
            this.c = null;
        }
        this.b = pa9Var;
        pa9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                pa9 pa9Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                pa9Var2.s.put(str, num);
                pa9Var2.C();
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
        qa9 qa9Var = this.c;
        if (qa9Var != null) {
            qa9Var.k0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.P(true, f);
        }
    }

    public void c() {
    }
}
