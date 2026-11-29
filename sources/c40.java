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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public c40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = r00.f;
                break;
            default:
                this.d = e40.a;
                this.a = true;
                this.g = h40.H;
                this.b = context;
                break;
        }
    }

    public static void n(z44 z44Var) {
        c40 c40Var = new c40();
        c40Var.b = new tw2(c40Var, (byte) 0);
        c40Var.d = z44Var;
        int i = aec.t0;
        c40Var.g = new rd2(c40Var, (byte) 17);
        c40Var.f = rw2.r(i);
        c40Var.e = op7.f(i);
        c40Var.c = new Handler(Looper.myLooper());
        if (c40Var.o(false)) {
            return;
        }
        ((op7) c40Var.e).a((tw2) c40Var.b, op7.N);
        ((Handler) c40Var.c).postDelayed((rd2) c40Var.g, 1000L);
    }

    public final c40 a(hba hbaVar) {
        c40 c40Var;
        c40[] c40VarArr = (c40[]) this.e;
        hbaVar.getClass();
        my5 my5Var = (my5) this.c;
        u6d b = o6f.b(my5Var, hbaVar);
        char c = b.a;
        n41 n41Var = (n41) this.b;
        n41Var.l(c);
        n41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = hbaVar.a();
            }
            n41Var.k();
            n41Var.m(str);
            n41Var.l(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((u6d) this.d) == b ? this : (c40VarArr == null || (c40Var = c40VarArr[b.ordinal()]) == null) ? new c40(n41Var, my5Var, b, c40VarArr) : c40Var;
    }

    public final rb3 b() {
        Context context = (Context) this.b;
        kze.p(!this.a);
        this.a = true;
        if (((oz6) this.d) == null) {
            this.d = new oz6(new p30[0]);
        }
        m50 m50Var = (m50) this.f;
        nb3 nb3Var = (nb3) this.g;
        if (m50Var == null) {
            if (nb3Var == null) {
                this.g = new nb3(context);
            }
            if (((vi7) this.e) == null) {
                this.e = vi7.b;
            }
            t1d t1dVar = new t1d(context);
            r00 r00Var = context != null ? null : (r00) this.c;
            Context context2 = (Context) t1dVar.b;
            if (context2 == null) {
                t1dVar.e = r00Var;
            }
            nb3 nb3Var2 = (nb3) this.g;
            t1dVar.c = nb3Var2;
            t1dVar.d = (vi7) this.e;
            if (nb3Var2 == null) {
                t1dVar.c = new nb3(context2);
            }
            this.f = new m50(t1dVar);
        } else {
            kze.p(nb3Var == null);
            kze.p(((vi7) this.e) == null);
        }
        return new rb3(this);
    }

    public final void c(hba hbaVar, int i) {
        n41 n41Var = (n41) this.b;
        hbaVar.getClass();
        int ordinal = ((u6d) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!n41Var.b) {
                n41Var.l(',');
            }
            n41Var.k();
            return;
        }
        if (ordinal == 2) {
            if (n41Var.b) {
                this.a = true;
                n41Var.k();
                return;
            }
            if (i % 2 == 0) {
                n41Var.l(',');
                n41Var.k();
            } else {
                n41Var.l(':');
                n41Var.n();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!n41Var.b) {
                n41Var.l(',');
            }
            n41Var.k();
            nid.a((my5) this.c, hbaVar);
            k(hbaVar.g(i));
            n41Var.l(':');
            n41Var.n();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            n41Var.l(',');
            n41Var.n();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((wk1) ((n41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((wk1) ((n41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(hba hbaVar, int i, long j) {
        hbaVar.getClass();
        c(hbaVar, i);
        e(j);
    }

    public final void g() {
        ((wk1) ((n41) this.b).c).c("null");
    }

    public final void h(hba hbaVar, int i, dz5 dz5Var, Object obj) {
        hbaVar.getClass();
        dz5Var.getClass();
        hbaVar.getClass();
        dz5Var.getClass();
        c(hbaVar, i);
        if (dz5Var.d().c()) {
            j(dz5Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(dz5Var, obj);
        }
    }

    public final void i(hba hbaVar, int i, dz5 dz5Var, Object obj) {
        hbaVar.getClass();
        dz5Var.getClass();
        c(hbaVar, i);
        j(dz5Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(dz5 dz5Var, Object obj) {
        String str;
        dz5Var.getClass();
        wn3 wn3Var = ((my5) this.c).a;
        int ordinal = ((qj2) wn3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                y1f e = dz5Var.d().e();
                if (pt5.a(e, ugb.b) || pt5.a(e, ugb.e)) {
                    hba d = dz5Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) wn3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof ny5) {
                            str = ((ny5) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = dz5Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    dz5Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new fr2();
            }
        }
        str = null;
        if (str != null) {
        }
        dz5Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((n41) this.b).m(str);
    }

    public final void l(hba hbaVar) {
        hbaVar.getClass();
        u6d u6dVar = (u6d) this.d;
        n41 n41Var = (n41) this.b;
        n41Var.b = false;
        n41Var.l(u6dVar.b);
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
        if (!((rw2) this.f).h && !z) {
            return false;
        }
        op7 op7Var = (op7) this.e;
        if (op7Var != null) {
            op7Var.n((tw2) this.b, op7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((rd2) this.g);
        }
        this.a = true;
        z44 z44Var = (z44) this.d;
        LaunchActivity launchActivity = (LaunchActivity) z44Var.b;
        Intent intent = (Intent) z44Var.c;
        String str = LaunchActivity.C1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(hba hbaVar) {
        return false;
    }

    public c40(n41 n41Var, my5 my5Var, u6d u6dVar, c40[] c40VarArr) {
        this.b = n41Var;
        this.c = my5Var;
        this.d = u6dVar;
        this.e = c40VarArr;
        int ordinal = u6dVar.ordinal();
        if (c40VarArr != null) {
            c40 c40Var = c40VarArr[ordinal];
            if (c40Var == null && c40Var == this) {
                return;
            }
            c40VarArr[ordinal] = this;
        }
    }
}
