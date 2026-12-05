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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class a40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public a40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = r00.f;
                break;
            default:
                this.d = c40.a;
                this.a = true;
                this.g = f40.H;
                this.b = context;
                break;
        }
    }

    public static void n(y54 y54Var) {
        a40 a40Var = new a40();
        a40Var.b = new kx2(a40Var, (byte) 0);
        a40Var.d = y54Var;
        int i = nic.t0;
        a40Var.g = new be2(a40Var, (byte) 17);
        a40Var.f = ix2.r(i);
        a40Var.e = rt7.f(i);
        a40Var.c = new Handler(Looper.myLooper());
        if (a40Var.o(false)) {
            return;
        }
        ((rt7) a40Var.e).a((kx2) a40Var.b, rt7.N);
        ((Handler) a40Var.c).postDelayed((be2) a40Var.g, 1000L);
    }

    public final a40 a(ifa ifaVar) {
        a40 a40Var;
        a40[] a40VarArr = (a40[]) this.e;
        ifaVar.getClass();
        w06 w06Var = (w06) this.c;
        rbd b = tbf.b(w06Var, ifaVar);
        char c = b.a;
        m41 m41Var = (m41) this.b;
        m41Var.k(c);
        m41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ifaVar.a();
            }
            m41Var.j();
            m41Var.l(str);
            m41Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((rbd) this.d) == b ? this : (a40VarArr == null || (a40Var = a40VarArr[b.ordinal()]) == null) ? new a40(m41Var, w06Var, b, a40VarArr) : a40Var;
    }

    public final ic3 b() {
        Context context = (Context) this.b;
        q4f.p(!this.a);
        this.a = true;
        if (((z17) this.d) == null) {
            this.d = new z17(new n30[0]);
        }
        k50 k50Var = (k50) this.f;
        ec3 ec3Var = (ec3) this.g;
        if (k50Var == null) {
            if (ec3Var == null) {
                this.g = new ec3(context);
            }
            if (((il7) this.e) == null) {
                this.e = il7.b;
            }
            s6d s6dVar = new s6d(context);
            r00 r00Var = context != null ? null : (r00) this.c;
            Context context2 = (Context) s6dVar.b;
            if (context2 == null) {
                s6dVar.e = r00Var;
            }
            ec3 ec3Var2 = (ec3) this.g;
            s6dVar.c = ec3Var2;
            s6dVar.d = (il7) this.e;
            if (ec3Var2 == null) {
                s6dVar.c = new ec3(context2);
            }
            this.f = new k50(s6dVar);
        } else {
            q4f.p(ec3Var == null);
            q4f.p(((il7) this.e) == null);
        }
        return new ic3(this);
    }

    public final void c(ifa ifaVar, int i) {
        m41 m41Var = (m41) this.b;
        ifaVar.getClass();
        int ordinal = ((rbd) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!m41Var.b) {
                m41Var.k(',');
            }
            m41Var.j();
            return;
        }
        if (ordinal == 2) {
            if (m41Var.b) {
                this.a = true;
                m41Var.j();
                return;
            }
            if (i % 2 == 0) {
                m41Var.k(',');
                m41Var.j();
            } else {
                m41Var.k(':');
                m41Var.m();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!m41Var.b) {
                m41Var.k(',');
            }
            m41Var.j();
            mnd.a((w06) this.c, ifaVar);
            k(ifaVar.g(i));
            m41Var.k(':');
            m41Var.m();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            m41Var.k(',');
            m41Var.m();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((xk1) ((m41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((xk1) ((m41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(ifa ifaVar, int i, long j) {
        ifaVar.getClass();
        c(ifaVar, i);
        e(j);
    }

    public final void g() {
        ((xk1) ((m41) this.b).c).c("null");
    }

    public final void h(ifa ifaVar, int i, n16 n16Var, Object obj) {
        ifaVar.getClass();
        n16Var.getClass();
        ifaVar.getClass();
        n16Var.getClass();
        c(ifaVar, i);
        if (n16Var.d().c()) {
            j(n16Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(n16Var, obj);
        }
    }

    public final void i(ifa ifaVar, int i, n16 n16Var, Object obj) {
        ifaVar.getClass();
        n16Var.getClass();
        c(ifaVar, i);
        j(n16Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(n16 n16Var, Object obj) {
        String str;
        n16Var.getClass();
        oo3 oo3Var = ((w06) this.c).a;
        int ordinal = ((yj2) oo3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                c7f e = n16Var.d().e();
                if (yv5.a(e, dlb.b) || yv5.a(e, dlb.e)) {
                    ifa d = n16Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) oo3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof x06) {
                            str = ((x06) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = n16Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    n16Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new qr2();
            }
        }
        str = null;
        if (str != null) {
        }
        n16Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((m41) this.b).l(str);
    }

    public final void l(ifa ifaVar) {
        ifaVar.getClass();
        rbd rbdVar = (rbd) this.d;
        m41 m41Var = (m41) this.b;
        m41Var.b = false;
        m41Var.k(rbdVar.b);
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
        if (!((ix2) this.f).h && !z) {
            return false;
        }
        rt7 rt7Var = (rt7) this.e;
        if (rt7Var != null) {
            rt7Var.n((kx2) this.b, rt7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((be2) this.g);
        }
        this.a = true;
        y54 y54Var = (y54) this.d;
        LaunchActivity launchActivity = (LaunchActivity) y54Var.b;
        Intent intent = (Intent) y54Var.c;
        String str = LaunchActivity.C1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(ifa ifaVar) {
        return false;
    }

    public a40(m41 m41Var, w06 w06Var, rbd rbdVar, a40[] a40VarArr) {
        this.b = m41Var;
        this.c = w06Var;
        this.d = rbdVar;
        this.e = a40VarArr;
        int ordinal = rbdVar.ordinal();
        if (a40VarArr != null) {
            a40 a40Var = a40VarArr[ordinal];
            if (a40Var == null && a40Var == this) {
                return;
            }
            a40VarArr[ordinal] = this;
        }
    }
}
