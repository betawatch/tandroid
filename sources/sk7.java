// default package

import android.os.Looper;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class sk7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final es9 b = new es9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final zq3 j;

    public sk7() {
        Object obj = k;
        this.f = obj;
        this.j = new zq3(this, (byte) 28);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        lt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        fce.b(tm6.p("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(bb6 bb6Var) {
        if (bb6Var.b) {
            if (!bb6Var.e()) {
                bb6Var.a(false);
                return;
            }
            int i = bb6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            bb6Var.c = i2;
            bb6Var.a.D1(this.e);
        }
    }

    public final void c(bb6 bb6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (bb6Var != null) {
                b(bb6Var);
                bb6Var = null;
            } else {
                es9 es9Var = this.b;
                cs9 cs9Var = new cs9(es9Var);
                es9Var.c.put(cs9Var, Boolean.FALSE);
                while (cs9Var.hasNext()) {
                    b((bb6) ((Map.Entry) cs9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(r46 r46Var, yt7 yt7Var) {
        Object obj;
        a("observe");
        if (r46Var.m().b != i46.a) {
            ab6 ab6Var = new ab6(this, r46Var, yt7Var);
            es9 es9Var = this.b;
            bs9 c = es9Var.c(yt7Var);
            if (c != null) {
                obj = c.b;
            } else {
                bs9 bs9Var = new bs9(yt7Var, ab6Var);
                es9Var.d++;
                bs9 bs9Var2 = es9Var.b;
                if (bs9Var2 == null) {
                    es9Var.a = bs9Var;
                    es9Var.b = bs9Var;
                } else {
                    bs9Var2.c = bs9Var;
                    bs9Var.d = bs9Var2;
                    es9Var.b = bs9Var;
                }
                obj = null;
            }
            bb6 bb6Var = (bb6) obj;
            if (bb6Var == null) {
                r46Var.m().a(ab6Var);
            } else {
                if (bb6Var.d(r46Var)) {
                    return;
                }
                ld6.l("Cannot add the same observer with different lifecycles");
            }
        }
    }

    public final void g(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            lt.a().b(this.j);
        }
    }

    public void h(yt7 yt7Var) {
        a("removeObserver");
        bb6 bb6Var = (bb6) this.b.g(yt7Var);
        if (bb6Var == null) {
            return;
        }
        bb6Var.c();
        bb6Var.a(false);
    }

    public final void i(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public void e() {
    }

    public void f() {
    }
}
