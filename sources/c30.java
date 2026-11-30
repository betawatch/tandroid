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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class c30 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public c30(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = rz.f;
                break;
            default:
                this.d = e30.a;
                this.a = true;
                this.g = h30.H;
                this.b = context;
                break;
        }
    }

    public static void n(g44 g44Var) {
        c30 c30Var = new c30();
        c30Var.b = new yv2(c30Var, (byte) 0);
        c30Var.d = g44Var;
        int i = wec.t0;
        c30Var.g = new fe2(c30Var, (byte) 15);
        c30Var.f = wv2.r(i);
        c30Var.e = lq7.f(i);
        c30Var.c = new Handler(Looper.myLooper());
        if (c30Var.o(false)) {
            return;
        }
        ((lq7) c30Var.e).a((yv2) c30Var.b, lq7.N);
        ((Handler) c30Var.c).postDelayed((fe2) c30Var.g, 1000L);
    }

    public final c30 a(hca hcaVar) {
        c30 c30Var;
        c30[] c30VarArr = (c30[]) this.e;
        hcaVar.getClass();
        uy5 uy5Var = (uy5) this.c;
        a8d b = w7f.b(uy5Var, hcaVar);
        char c = b.a;
        o31 o31Var = (o31) this.b;
        o31Var.l(c);
        o31Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = hcaVar.a();
            }
            o31Var.k();
            o31Var.m(str);
            o31Var.l(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((a8d) this.d) == b ? this : (c30VarArr == null || (c30Var = c30VarArr[b.ordinal()]) == null) ? new c30(o31Var, uy5Var, b, c30VarArr) : c30Var;
    }

    public final va3 b() {
        Context context = (Context) this.b;
        u0f.p(!this.a);
        this.a = true;
        if (((wz6) this.d) == null) {
            this.d = new wz6(new p20[0]);
        }
        m40 m40Var = (m40) this.f;
        ra3 ra3Var = (ra3) this.g;
        if (m40Var == null) {
            if (ra3Var == null) {
                this.g = new ra3(context);
            }
            if (((cj7) this.e) == null) {
                this.e = cj7.b;
            }
            a3d a3dVar = new a3d(context);
            rz rzVar = context != null ? null : (rz) this.c;
            Context context2 = (Context) a3dVar.b;
            if (context2 == null) {
                a3dVar.e = rzVar;
            }
            ra3 ra3Var2 = (ra3) this.g;
            a3dVar.c = ra3Var2;
            a3dVar.d = (cj7) this.e;
            if (ra3Var2 == null) {
                a3dVar.c = new ra3(context2);
            }
            this.f = new m40(a3dVar);
        } else {
            u0f.p(ra3Var == null);
            u0f.p(((cj7) this.e) == null);
        }
        return new va3(this);
    }

    public final void c(hca hcaVar, int i) {
        o31 o31Var = (o31) this.b;
        hcaVar.getClass();
        int ordinal = ((a8d) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!o31Var.b) {
                o31Var.l(',');
            }
            o31Var.k();
            return;
        }
        if (ordinal == 2) {
            if (o31Var.b) {
                this.a = true;
                o31Var.k();
                return;
            }
            if (i % 2 == 0) {
                o31Var.l(',');
                o31Var.k();
            } else {
                o31Var.l(':');
                o31Var.n();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!o31Var.b) {
                o31Var.l(',');
            }
            o31Var.k();
            tjd.a((uy5) this.c, hcaVar);
            k(hcaVar.g(i));
            o31Var.l(':');
            o31Var.n();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            o31Var.l(',');
            o31Var.n();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((yj1) ((o31) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((yj1) ((o31) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(hca hcaVar, int i, long j) {
        hcaVar.getClass();
        c(hcaVar, i);
        e(j);
    }

    public final void g() {
        ((yj1) ((o31) this.b).c).c("null");
    }

    public final void h(hca hcaVar, int i, lz5 lz5Var, Object obj) {
        hcaVar.getClass();
        lz5Var.getClass();
        hcaVar.getClass();
        lz5Var.getClass();
        c(hcaVar, i);
        if (lz5Var.d().c()) {
            j(lz5Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(lz5Var, obj);
        }
    }

    public final void i(hca hcaVar, int i, lz5 lz5Var, Object obj) {
        hcaVar.getClass();
        lz5Var.getClass();
        c(hcaVar, i);
        j(lz5Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(lz5 lz5Var, Object obj) {
        String str;
        lz5Var.getClass();
        cn3 cn3Var = ((uy5) this.c).a;
        int ordinal = ((si2) cn3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                g3f e = lz5Var.d().e();
                if (xt5.a(e, rhb.b) || xt5.a(e, rhb.e)) {
                    hca d = lz5Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) cn3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof vy5) {
                            str = ((vy5) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = lz5Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    lz5Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new jq2();
            }
        }
        str = null;
        if (str != null) {
        }
        lz5Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((o31) this.b).m(str);
    }

    public final void l(hca hcaVar) {
        hcaVar.getClass();
        a8d a8dVar = (a8d) this.d;
        o31 o31Var = (o31) this.b;
        o31Var.b = false;
        o31Var.l(a8dVar.b);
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
        if (!((wv2) this.f).h && !z) {
            return false;
        }
        lq7 lq7Var = (lq7) this.e;
        if (lq7Var != null) {
            lq7Var.n((yv2) this.b, lq7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((fe2) this.g);
        }
        this.a = true;
        g44 g44Var = (g44) this.d;
        LaunchActivity launchActivity = (LaunchActivity) g44Var.b;
        Intent intent = (Intent) g44Var.c;
        String str = LaunchActivity.C1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(hca hcaVar) {
        return false;
    }

    public c30(o31 o31Var, uy5 uy5Var, a8d a8dVar, c30[] c30VarArr) {
        this.b = o31Var;
        this.c = uy5Var;
        this.d = a8dVar;
        this.e = c30VarArr;
        int ordinal = a8dVar.ordinal();
        if (c30VarArr != null) {
            c30 c30Var = c30VarArr[ordinal];
            if (c30Var == null && c30Var == this) {
                return;
            }
            c30VarArr[ordinal] = this;
        }
    }
}
