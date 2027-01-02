// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class p39 extends ImageView {
    public HashMap a;
    public n39 b;
    public vm c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        n39 n39Var = this.b;
        if (n39Var != null) {
            n39Var.stop();
        }
        vm vmVar = this.c;
        if (vmVar != null) {
            vmVar.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        n39 n39Var = this.b;
        return n39Var != null && n39Var.m0;
    }

    public final void d() {
        n39 n39Var = this.b;
        if (n39Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (n39Var != null) {
                n39Var.start();
            }
            vm vmVar = this.c;
            if (vmVar != null) {
                vmVar.u0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new n39(i, pm.M(i2), pm.M(i3), false, iArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0114  */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i, int i2, dsb dsbVar) {
        vo5 vo5Var;
        String str;
        ?? r1;
        boolean z;
        vm vmVar = this.c;
        if (vmVar != null) {
            vmVar.J();
            this.c = null;
        }
        if (dsbVar == null) {
            return;
        }
        vm vmVar2 = new vm(this, (byte) 6);
        this.c = vmVar2;
        vmVar2.C1 = true;
        String str2 = dsbVar.localThumbPath;
        if (str2 != null) {
            vo5Var = vo5.g(str2);
            str = vd4.p(i, i2, "_");
        } else {
            vo5Var = null;
            str = null;
        }
        qnc y = sc4.y(dsbVar.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.W(vo5.b(dsbVar), i + "_" + i2 + "_lastframe", vo5.c(y, dsbVar), vd4.p(i, i2, "_"), vo5Var, str, null, 0L, null, dsbVar, 1);
        } else {
            if (!"video/webm".equals(dsbVar.mime_type)) {
                aeb f = iuh.f(dsbVar.thumbs, eve.g6, 0.2f, false);
                if (f != null) {
                    f.d = 512;
                    f.e = 512;
                }
                r1 = 0;
                this.c.W(vo5.b(dsbVar), i + "_" + i2 + "", vo5.c(y, dsbVar), vd4.p(i, i2, "_"), vo5Var, str, f, 0L, null, dsbVar, 1);
                vm vmVar3 = this.c;
                vmVar3.V0 = true;
                vmVar3.n0(this);
                z = this.d;
                vm vmVar4 = this.c;
                if (z) {
                    vmVar4.L(r1);
                } else {
                    vmVar4.L(1);
                    vm vmVar5 = this.c;
                    vmVar5.y0 = true;
                    vmVar5.x0 = true;
                }
                vm vmVar6 = this.c;
                Integer num = this.h;
                vmVar6.k0(num == null ? num.intValue() : 7);
                this.c.E1 = r1;
                setImageDrawable(new o39(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.H();
                return;
            }
            vm vmVar7 = this.c;
            vo5 b = vo5.b(dsbVar);
            String str3 = i + "_" + i2 + "_g";
            if (vo5Var == null) {
                vo5Var = vo5.c(y, dsbVar);
            }
            vmVar7.X(b, str3, vo5Var, str, null, dsbVar.size, null, dsbVar, 1);
        }
        r1 = 0;
        vm vmVar32 = this.c;
        vmVar32.V0 = true;
        vmVar32.n0(this);
        z = this.d;
        vm vmVar42 = this.c;
        if (z) {
        }
        vm vmVar62 = this.c;
        Integer num2 = this.h;
        vmVar62.k0(num2 == null ? num2.intValue() : 7);
        this.c.E1 = r1;
        setImageDrawable(new o39(this, i, i2));
        if (this.e) {
        }
    }

    public n39 getAnimatedDrawable() {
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
        n39 n39Var = this.b;
        if (n39Var != null) {
            n39Var.M(i, str);
        }
    }

    public final void i() {
        n39 n39Var = this.b;
        if (n39Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (n39Var != null) {
                n39Var.stop();
            }
            vm vmVar = this.c;
            if (vmVar != null) {
                vmVar.v0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        vm vmVar = this.c;
        if (vmVar != null) {
            vmVar.H();
            if (this.f) {
                this.c.u0(false);
            }
        }
        n39 n39Var = this.b;
        if (n39Var != null) {
            n39Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        n39 n39Var = this.b;
        if (n39Var != null) {
            n39Var.stop();
        }
        vm vmVar = this.c;
        if (vmVar != null) {
            vmVar.J();
        }
    }

    public void setAnimation(n39 n39Var) {
        if (this.b == n39Var) {
            return;
        }
        vm vmVar = this.c;
        if (vmVar != null) {
            vmVar.J();
            this.c = null;
        }
        this.b = n39Var;
        n39Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                n39 n39Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                n39Var2.s.put(str, num);
                n39Var2.C();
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
        vm vmVar = this.c;
        if (vmVar != null) {
            vmVar.k0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        n39 n39Var = this.b;
        if (n39Var != null) {
            n39Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        n39 n39Var = this.b;
        if (n39Var != null) {
            n39Var.P(true, f);
        }
    }

    public void c() {
    }
}
