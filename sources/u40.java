// default package

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public u40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = h10.f;
                break;
            default:
                this.d = w40.a;
                this.a = true;
                this.g = a50.H;
                this.b = context;
                break;
        }
    }

    public static void n(p34 p34Var) {
        u40 u40Var = new u40();
        u40Var.b = new iz2(u40Var, (byte) 0);
        u40Var.d = p34Var;
        int i = ztc.w0;
        u40Var.g = new og2(u40Var, (byte) 16);
        u40Var.f = gz2.r(i);
        u40Var.e = v18.f(i);
        u40Var.c = new Handler(Looper.myLooper());
        if (u40Var.o(false)) {
            return;
        }
        ((v18) u40Var.e).a((iz2) u40Var.b, v18.N);
        ((Handler) u40Var.c).postDelayed((og2) u40Var.g, 1000L);
    }

    public final u40 a(opa opaVar) {
        u40 u40Var;
        u40[] u40VarArr = (u40[]) this.e;
        opaVar.getClass();
        j86 j86Var = (j86) this.c;
        zod b = ppf.b(j86Var, opaVar);
        char c = b.a;
        n51 n51Var = (n51) this.b;
        n51Var.l(c);
        n51Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = opaVar.a();
            }
            n51Var.k();
            n51Var.m(str);
            n51Var.l(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((zod) this.d) == b ? this : (u40VarArr == null || (u40Var = u40VarArr[b.ordinal()]) == null) ? new u40(n51Var, j86Var, b, u40VarArr) : u40Var;
    }

    public final te3 b() {
        Context context = (Context) this.b;
        nif.q(!this.a);
        this.a = true;
        if (((re3) this.d) == null) {
            this.d = new re3(new g40[0]);
        }
        g60 g60Var = (g60) this.f;
        oe3 oe3Var = (oe3) this.g;
        if (g60Var == null) {
            if (oe3Var == null) {
                this.g = new oe3(context);
            }
            if (((ewe) this.e) == null) {
                this.e = ewe.a;
            }
            zjd zjdVar = new zjd(context);
            h10 h10Var = context != null ? null : (h10) this.c;
            Context context2 = (Context) zjdVar.b;
            if (context2 == null) {
                zjdVar.e = h10Var;
            }
            oe3 oe3Var2 = (oe3) this.g;
            zjdVar.c = oe3Var2;
            zjdVar.d = (ewe) this.e;
            if (oe3Var2 == null) {
                zjdVar.c = new oe3(context2);
            }
            this.f = new g60(zjdVar);
        } else {
            nif.q(oe3Var == null);
            nif.q(((ewe) this.e) == null);
        }
        return new te3(this);
    }

    public final void c(opa opaVar, int i) {
        n51 n51Var = (n51) this.b;
        opaVar.getClass();
        int ordinal = ((zod) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!n51Var.b) {
                n51Var.l(',');
            }
            n51Var.k();
            return;
        }
        if (ordinal == 2) {
            if (n51Var.b) {
                this.a = true;
                n51Var.k();
                return;
            }
            if (i % 2 == 0) {
                n51Var.l(',');
                n51Var.k();
            } else {
                n51Var.l(':');
                n51Var.n();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!n51Var.b) {
                n51Var.l(',');
            }
            n51Var.k();
            r0e.a((j86) this.c, opaVar);
            k(opaVar.g(i));
            n51Var.l(':');
            n51Var.n();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            n51Var.l(',');
            n51Var.n();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((em1) ((n51) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((em1) ((n51) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(opa opaVar, int i, long j) {
        opaVar.getClass();
        c(opaVar, i);
        e(j);
    }

    public final void g() {
        ((em1) ((n51) this.b).c).c("null");
    }

    public final void h(opa opaVar, int i, a96 a96Var, Object obj) {
        opaVar.getClass();
        a96Var.getClass();
        opaVar.getClass();
        a96Var.getClass();
        c(opaVar, i);
        if (a96Var.d().c()) {
            j(a96Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(a96Var, obj);
        }
    }

    public final void i(opa opaVar, int i, a96 a96Var, Object obj) {
        opaVar.getClass();
        a96Var.getClass();
        c(opaVar, i);
        j(a96Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(a96 a96Var, Object obj) {
        String str;
        a96Var.getClass();
        re3 re3Var = ((j86) this.c).a;
        int ordinal = ((wl2) re3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                skf e = a96Var.d().e();
                if (j36.a(e, svb.b) || j36.a(e, svb.e)) {
                    opa d = a96Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) re3Var.c;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof k86) {
                            str = ((k86) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = a96Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    a96Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new pt2();
            }
        }
        str = null;
        if (str != null) {
        }
        a96Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((n51) this.b).m(str);
    }

    public final void l(opa opaVar) {
        opaVar.getClass();
        zod zodVar = (zod) this.d;
        n51 n51Var = (n51) this.b;
        n51Var.b = false;
        n51Var.l(zodVar.b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (this.a) {
            return false;
        }
        if (!((gz2) this.f).h && !z) {
            return false;
        }
        v18 v18Var = (v18) this.e;
        if (v18Var != null) {
            v18Var.n((iz2) this.b, v18.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((og2) this.g);
        }
        this.a = true;
        p34 p34Var = (p34) this.d;
        LaunchActivity launchActivity = (LaunchActivity) p34Var.b;
        Intent intent = (Intent) p34Var.c;
        String str = LaunchActivity.G1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(opa opaVar) {
        return false;
    }

    public u40(n51 n51Var, j86 j86Var, zod zodVar, u40[] u40VarArr) {
        this.b = n51Var;
        this.c = j86Var;
        this.d = zodVar;
        this.e = u40VarArr;
        int ordinal = zodVar.ordinal();
        if (u40VarArr != null) {
            u40 u40Var = u40VarArr[ordinal];
            if (u40Var == null && u40Var == this) {
                return;
            }
            u40VarArr[ordinal] = this;
        }
    }
}
