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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class k40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public k40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = c10.f;
                break;
            default:
                this.d = m40.a;
                this.a = true;
                this.g = q40.H;
                this.b = context;
                break;
        }
    }

    public static void n(t64 t64Var) {
        k40 k40Var = new k40();
        k40Var.b = new ay2(k40Var, (byte) 0);
        k40Var.d = t64Var;
        int i = znc.t0;
        k40Var.g = new pe2(k40Var, (byte) 17);
        k40Var.f = yx2.r(i);
        k40Var.e = xw7.f(i);
        k40Var.c = new Handler(Looper.myLooper());
        if (k40Var.o(false)) {
            return;
        }
        ((xw7) k40Var.e).a((ay2) k40Var.b, xw7.N);
        ((Handler) k40Var.c).postDelayed((pe2) k40Var.g, 1000L);
    }

    public final k40 a(nja njaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        njaVar.getClass();
        q36 q36Var = (q36) this.c;
        yhd b = yhf.b(q36Var, njaVar);
        char c = b.a;
        t41 t41Var = (t41) this.b;
        t41Var.k(c);
        t41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = njaVar.a();
            }
            t41Var.j();
            t41Var.l(str);
            t41Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((yhd) this.d) == b ? this : (k40VarArr == null || (k40Var = k40VarArr[b.ordinal()]) == null) ? new k40(t41Var, q36Var, b, k40VarArr) : k40Var;
    }

    public final zc3 b() {
        Context context = (Context) this.b;
        uaf.p(!this.a);
        this.a = true;
        if (((b57) this.d) == null) {
            this.d = new b57(new w30[0]);
        }
        v50 v50Var = (v50) this.f;
        vc3 vc3Var = (vc3) this.g;
        if (v50Var == null) {
            if (vc3Var == null) {
                this.g = new vc3(context);
            }
            if (((mo7) this.e) == null) {
                this.e = mo7.b;
            }
            xcd xcdVar = new xcd();
            xcdVar.a = context != null ? context.getApplicationContext() : null;
            xcdVar.c = mo7.b;
            if (context == null) {
                xcdVar.d = c10.f;
            }
            c10 c10Var = context == null ? (c10) this.c : null;
            Context context2 = (Context) xcdVar.a;
            if (context2 == null) {
                xcdVar.d = c10Var;
            }
            vc3 vc3Var2 = (vc3) this.g;
            xcdVar.b = vc3Var2;
            xcdVar.c = (mo7) this.e;
            if (vc3Var2 == null) {
                xcdVar.b = new vc3(context2);
            }
            this.f = new v50(xcdVar);
        } else {
            uaf.p(vc3Var == null);
            uaf.p(((mo7) this.e) == null);
        }
        return new zc3(this);
    }

    public final void c(nja njaVar, int i) {
        t41 t41Var = (t41) this.b;
        njaVar.getClass();
        int ordinal = ((yhd) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!t41Var.b) {
                t41Var.k(',');
            }
            t41Var.j();
            return;
        }
        if (ordinal == 2) {
            if (t41Var.b) {
                this.a = true;
                t41Var.j();
                return;
            }
            if (i % 2 == 0) {
                t41Var.k(',');
                t41Var.j();
            } else {
                t41Var.k(':');
                t41Var.m();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!t41Var.b) {
                t41Var.k(',');
            }
            t41Var.j();
            qtd.a((q36) this.c, njaVar);
            k(njaVar.g(i));
            t41Var.k(':');
            t41Var.m();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            t41Var.k(',');
            t41Var.m();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((fl1) ((t41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((fl1) ((t41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(nja njaVar, int i, long j) {
        njaVar.getClass();
        c(njaVar, i);
        e(j);
    }

    public final void g() {
        ((fl1) ((t41) this.b).c).c("null");
    }

    public final void h(nja njaVar, int i, h46 h46Var, Object obj) {
        njaVar.getClass();
        h46Var.getClass();
        njaVar.getClass();
        h46Var.getClass();
        c(njaVar, i);
        if (h46Var.d().c()) {
            j(h46Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(h46Var, obj);
        }
    }

    public final void i(nja njaVar, int i, h46 h46Var, Object obj) {
        njaVar.getClass();
        h46Var.getClass();
        c(njaVar, i);
        j(h46Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(h46 h46Var, Object obj) {
        String str;
        h46Var.getClass();
        ue3 ue3Var = ((q36) this.c).a;
        int ordinal = ((tk2) ue3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                gdf e = h46Var.d().e();
                if (ry5.a(e, zpb.b) || ry5.a(e, zpb.e)) {
                    nja d = h46Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) ue3Var.c;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof r36) {
                            str = ((r36) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = h46Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    h46Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new is2();
            }
        }
        str = null;
        if (str != null) {
        }
        h46Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((t41) this.b).l(str);
    }

    public final void l(nja njaVar) {
        njaVar.getClass();
        yhd yhdVar = (yhd) this.d;
        t41 t41Var = (t41) this.b;
        t41Var.b = false;
        t41Var.k(yhdVar.b);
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
        if (!((yx2) this.f).h && !z) {
            return false;
        }
        xw7 xw7Var = (xw7) this.e;
        if (xw7Var != null) {
            xw7Var.n((ay2) this.b, xw7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((pe2) this.g);
        }
        this.a = true;
        t64 t64Var = (t64) this.d;
        LaunchActivity launchActivity = (LaunchActivity) t64Var.b;
        Intent intent = (Intent) t64Var.c;
        String str = LaunchActivity.G1;
        launchActivity.W(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(nja njaVar) {
        return false;
    }

    public k40(t41 t41Var, q36 q36Var, yhd yhdVar, k40[] k40VarArr) {
        this.b = t41Var;
        this.c = q36Var;
        this.d = yhdVar;
        this.e = k40VarArr;
        int ordinal = yhdVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
