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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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

    public static void n(d44 d44Var) {
        c30 c30Var = new c30();
        c30Var.b = new wv2(c30Var, (byte) 0);
        c30Var.d = d44Var;
        int i = pdc.t0;
        c30Var.g = new ee2(c30Var, (byte) 15);
        c30Var.f = uv2.r(i);
        c30Var.e = ep7.f(i);
        c30Var.c = new Handler(Looper.myLooper());
        if (c30Var.o(false)) {
            return;
        }
        ((ep7) c30Var.e).a((wv2) c30Var.b, ep7.N);
        ((Handler) c30Var.c).postDelayed((ee2) c30Var.g, 1000L);
    }

    public final c30 a(bba bbaVar) {
        c30 c30Var;
        c30[] c30VarArr = (c30[]) this.e;
        bbaVar.getClass();
        rx5 rx5Var = (rx5) this.c;
        h6d b = c6f.b(rx5Var, bbaVar);
        char c = b.a;
        o31 o31Var = (o31) this.b;
        o31Var.k(c);
        o31Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = bbaVar.a();
            }
            o31Var.j();
            o31Var.l(str);
            o31Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((h6d) this.d) == b ? this : (c30VarArr == null || (c30Var = c30VarArr[b.ordinal()]) == null) ? new c30(o31Var, rx5Var, b, c30VarArr) : c30Var;
    }

    public final sa3 b() {
        Context context = (Context) this.b;
        yye.p(!this.a);
        this.a = true;
        if (((vy6) this.d) == null) {
            this.d = new vy6(new p20[0]);
        }
        m40 m40Var = (m40) this.f;
        oa3 oa3Var = (oa3) this.g;
        if (m40Var == null) {
            if (oa3Var == null) {
                this.g = new oa3(context);
            }
            if (((zh7) this.e) == null) {
                this.e = zh7.b;
            }
            i1d i1dVar = new i1d(context);
            rz rzVar = context != null ? null : (rz) this.c;
            Context context2 = (Context) i1dVar.b;
            if (context2 == null) {
                i1dVar.e = rzVar;
            }
            oa3 oa3Var2 = (oa3) this.g;
            i1dVar.c = oa3Var2;
            i1dVar.d = (zh7) this.e;
            if (oa3Var2 == null) {
                i1dVar.c = new oa3(context2);
            }
            this.f = new m40(i1dVar);
        } else {
            yye.p(oa3Var == null);
            yye.p(((zh7) this.e) == null);
        }
        return new sa3(this);
    }

    public final void c(bba bbaVar, int i) {
        o31 o31Var = (o31) this.b;
        bbaVar.getClass();
        int ordinal = ((h6d) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!o31Var.b) {
                o31Var.k(',');
            }
            o31Var.j();
            return;
        }
        if (ordinal == 2) {
            if (o31Var.b) {
                this.a = true;
                o31Var.j();
                return;
            }
            if (i % 2 == 0) {
                o31Var.k(',');
                o31Var.j();
            } else {
                o31Var.k(':');
                o31Var.m();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!o31Var.b) {
                o31Var.k(',');
            }
            o31Var.j();
            aid.a((rx5) this.c, bbaVar);
            k(bbaVar.g(i));
            o31Var.k(':');
            o31Var.m();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            o31Var.k(',');
            o31Var.m();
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

    public final void f(bba bbaVar, int i, long j) {
        bbaVar.getClass();
        c(bbaVar, i);
        e(j);
    }

    public final void g() {
        ((yj1) ((o31) this.b).c).c("null");
    }

    public final void h(bba bbaVar, int i, iy5 iy5Var, Object obj) {
        bbaVar.getClass();
        iy5Var.getClass();
        bbaVar.getClass();
        iy5Var.getClass();
        c(bbaVar, i);
        if (iy5Var.d().c()) {
            j(iy5Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(iy5Var, obj);
        }
    }

    public final void i(bba bbaVar, int i, iy5 iy5Var, Object obj) {
        bbaVar.getClass();
        iy5Var.getClass();
        c(bbaVar, i);
        j(iy5Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(iy5 iy5Var, Object obj) {
        String str;
        iy5Var.getClass();
        zm3 zm3Var = ((rx5) this.c).a;
        int ordinal = ((ri2) zm3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                m1f e = iy5Var.d().e();
                if (us5.a(e, kgb.b) || us5.a(e, kgb.e)) {
                    bba d = iy5Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) zm3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof sx5) {
                            str = ((sx5) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = iy5Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    iy5Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new iq2();
            }
        }
        str = null;
        if (str != null) {
        }
        iy5Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((o31) this.b).l(str);
    }

    public final void l(bba bbaVar) {
        bbaVar.getClass();
        h6d h6dVar = (h6d) this.d;
        o31 o31Var = (o31) this.b;
        o31Var.b = false;
        o31Var.k(h6dVar.b);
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
        if (!((uv2) this.f).h && !z) {
            return false;
        }
        ep7 ep7Var = (ep7) this.e;
        if (ep7Var != null) {
            ep7Var.n((wv2) this.b, ep7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((ee2) this.g);
        }
        this.a = true;
        d44 d44Var = (d44) this.d;
        LaunchActivity launchActivity = (LaunchActivity) d44Var.b;
        Intent intent = (Intent) d44Var.c;
        String str = LaunchActivity.C1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(bba bbaVar) {
        return false;
    }

    public c30(o31 o31Var, rx5 rx5Var, h6d h6dVar, c30[] c30VarArr) {
        this.b = o31Var;
        this.c = rx5Var;
        this.d = h6dVar;
        this.e = c30VarArr;
        int ordinal = h6dVar.ordinal();
        if (c30VarArr != null) {
            c30 c30Var = c30VarArr[ordinal];
            if (c30Var == null && c30Var == this) {
                return;
            }
            c30VarArr[ordinal] = this;
        }
    }
}
