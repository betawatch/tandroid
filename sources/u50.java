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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u50 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public u50(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = h20.f;
                break;
            default:
                this.d = w50.a;
                this.a = true;
                this.g = a60.H;
                this.b = context;
                break;
        }
    }

    public static void n(x44 x44Var) {
        u50 u50Var = new u50();
        u50Var.b = new l03(u50Var, (byte) 0);
        u50Var.d = x44Var;
        int i = hwc.w0;
        u50Var.g = new mg2(u50Var, (byte) 18);
        u50Var.f = j03.r(i);
        u50Var.e = j38.f(i);
        u50Var.c = new Handler(Looper.myLooper());
        if (u50Var.o(false)) {
            return;
        }
        ((j38) u50Var.e).a((l03) u50Var.b, j38.N);
        ((Handler) u50Var.c).postDelayed((mg2) u50Var.g, 1000L);
    }

    public final u50 a(fra fraVar) {
        u50 u50Var;
        u50[] u50VarArr = (u50[]) this.e;
        fraVar.getClass();
        r96 r96Var = (r96) this.c;
        ord b = csf.b(r96Var, fraVar);
        char c = b.a;
        n61 n61Var = (n61) this.b;
        n61Var.k(c);
        n61Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = fraVar.a();
            }
            n61Var.j();
            n61Var.l(str);
            n61Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((ord) this.d) == b ? this : (u50VarArr == null || (u50Var = u50VarArr[b.ordinal()]) == null) ? new u50(n61Var, r96Var, b, u50VarArr) : u50Var;
    }

    public final wf3 b() {
        Context context = (Context) this.b;
        alf.q(!this.a);
        this.a = true;
        if (((b73) this.d) == null) {
            this.d = new b73(new h50[0]);
        }
        g70 g70Var = (g70) this.f;
        sf3 sf3Var = (sf3) this.g;
        if (g70Var == null) {
            if (sf3Var == null) {
                this.g = new sf3(context);
            }
            if (((sye) this.e) == null) {
                this.e = sye.a;
            }
            omd omdVar = new omd(context);
            h20 h20Var = context != null ? null : (h20) this.c;
            Context context2 = (Context) omdVar.b;
            if (context2 == null) {
                omdVar.e = h20Var;
            }
            sf3 sf3Var2 = (sf3) this.g;
            omdVar.c = sf3Var2;
            omdVar.d = (sye) this.e;
            if (sf3Var2 == null) {
                omdVar.c = new sf3(context2);
            }
            this.f = new g70(omdVar);
        } else {
            alf.q(sf3Var == null);
            alf.q(((sye) this.e) == null);
        }
        return new wf3(this);
    }

    public final void c(fra fraVar, int i) {
        n61 n61Var = (n61) this.b;
        fraVar.getClass();
        int ordinal = ((ord) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!n61Var.b) {
                n61Var.k(',');
            }
            n61Var.j();
            return;
        }
        if (ordinal == 2) {
            if (n61Var.b) {
                this.a = true;
                n61Var.j();
                return;
            }
            if (i % 2 == 0) {
                n61Var.k(',');
                n61Var.j();
            } else {
                n61Var.k(':');
                n61Var.n();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!n61Var.b) {
                n61Var.k(',');
            }
            n61Var.j();
            f3e.a((r96) this.c, fraVar);
            k(fraVar.g(i));
            n61Var.k(':');
            n61Var.n();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            n61Var.k(',');
            n61Var.n();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((cn1) ((n61) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((cn1) ((n61) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(fra fraVar, int i, long j) {
        fraVar.getClass();
        c(fraVar, i);
        e(j);
    }

    public final void g() {
        ((cn1) ((n61) this.b).c).c("null");
    }

    public final void h(fra fraVar, int i, ia6 ia6Var, Object obj) {
        fraVar.getClass();
        ia6Var.getClass();
        fraVar.getClass();
        ia6Var.getClass();
        c(fraVar, i);
        if (ia6Var.d().c()) {
            j(ia6Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(ia6Var, obj);
        }
    }

    public final void i(fra fraVar, int i, ia6 ia6Var, Object obj) {
        fraVar.getClass();
        ia6Var.getClass();
        c(fraVar, i);
        j(ia6Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ia6 ia6Var, Object obj) {
        String str;
        ia6Var.getClass();
        b73 b73Var = ((r96) this.c).a;
        int ordinal = ((zm2) b73Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                fnf e = ia6Var.d().e();
                if (q46.a(e, txb.b) || q46.a(e, txb.e)) {
                    fra d = ia6Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) b73Var.c;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof s96) {
                            str = ((s96) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = ia6Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    ia6Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new su2();
            }
        }
        str = null;
        if (str != null) {
        }
        ia6Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((n61) this.b).l(str);
    }

    public final void l(fra fraVar) {
        fraVar.getClass();
        ord ordVar = (ord) this.d;
        n61 n61Var = (n61) this.b;
        n61Var.b = false;
        n61Var.k(ordVar.b);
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
        if (!((j03) this.f).h && !z) {
            return false;
        }
        j38 j38Var = (j38) this.e;
        if (j38Var != null) {
            j38Var.n((l03) this.b, j38.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((mg2) this.g);
        }
        this.a = true;
        x44 x44Var = (x44) this.d;
        LaunchActivity launchActivity = (LaunchActivity) x44Var.b;
        Intent intent = (Intent) x44Var.c;
        String str = LaunchActivity.J1;
        launchActivity.W(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(fra fraVar) {
        return false;
    }

    public u50(n61 n61Var, r96 r96Var, ord ordVar, u50[] u50VarArr) {
        this.b = n61Var;
        this.c = r96Var;
        this.d = ordVar;
        this.e = u50VarArr;
        int ordinal = ordVar.ordinal();
        if (u50VarArr != null) {
            u50 u50Var = u50VarArr[ordinal];
            if (u50Var == null && u50Var == this) {
                return;
            }
            u50VarArr[ordinal] = this;
        }
    }
}
