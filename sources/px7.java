// default package

import android.os.Looper;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class px7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final oaa b = new oaa();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final z04 j;

    public px7() {
        Object obj = k;
        this.f = obj;
        this.j = new z04(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        yt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        w5c.h(yz6.m("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(an6 an6Var) {
        if (an6Var.b) {
            if (!an6Var.e()) {
                an6Var.a(false);
                return;
            }
            int i = an6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            an6Var.c = i2;
            an6Var.a.k1(this.e);
        }
    }

    public final void c(an6 an6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (an6Var != null) {
                b(an6Var);
                an6Var = null;
            } else {
                oaa oaaVar = this.b;
                maa maaVar = new maa(oaaVar);
                oaaVar.c.put(maaVar, Boolean.FALSE);
                while (maaVar.hasNext()) {
                    b((an6) ((Map.Entry) maaVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(ng6 ng6Var, b78 b78Var) {
        Object obj;
        a("observe");
        if (ng6Var.m().b != eg6.a) {
            zm6 zm6Var = new zm6(this, ng6Var, b78Var);
            oaa oaaVar = this.b;
            laa c = oaaVar.c(b78Var);
            if (c != null) {
                obj = c.b;
            } else {
                laa laaVar = new laa(b78Var, zm6Var);
                oaaVar.d++;
                laa laaVar2 = oaaVar.b;
                if (laaVar2 == null) {
                    oaaVar.a = laaVar;
                    oaaVar.b = laaVar;
                } else {
                    laaVar2.c = laaVar;
                    laaVar.d = laaVar2;
                    oaaVar.b = laaVar;
                }
                obj = null;
            }
            an6 an6Var = (an6) obj;
            if (an6Var == null) {
                ng6Var.m().a(zm6Var);
            } else {
                if (an6Var.d(ng6Var)) {
                    return;
                }
                wo6.j("Cannot add the same observer with different lifecycles");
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
            yt.a().b(this.j);
        }
    }

    public void h(b78 b78Var) {
        a("removeObserver");
        an6 an6Var = (an6) this.b.g(b78Var);
        if (an6Var == null) {
            return;
        }
        an6Var.c();
        an6Var.a(false);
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
