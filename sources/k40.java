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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                this.c = b10.f;
                break;
            default:
                this.d = m40.a;
                this.a = true;
                this.g = q40.H;
                this.b = context;
                break;
        }
    }

    public static void n(u64 u64Var) {
        k40 k40Var = new k40();
        k40Var.b = new dy2(k40Var, (byte) 0);
        k40Var.d = u64Var;
        int i = dlc.t0;
        k40Var.g = new pe2(k40Var, (byte) 17);
        k40Var.f = by2.r(i);
        k40Var.e = rv7.f(i);
        k40Var.c = new Handler(Looper.myLooper());
        if (k40Var.o(false)) {
            return;
        }
        ((rv7) k40Var.e).a((dy2) k40Var.b, rv7.N);
        ((Handler) k40Var.c).postDelayed((pe2) k40Var.g, 1000L);
    }

    public final k40 a(oha ohaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        ohaVar.getClass();
        c36 c36Var = (c36) this.c;
        ked b = pef.b(c36Var, ohaVar);
        char c = b.a;
        w41 w41Var = (w41) this.b;
        w41Var.n(c);
        w41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ohaVar.a();
            }
            w41Var.m();
            w41Var.o(str);
            w41Var.n(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((ked) this.d) == b ? this : (k40VarArr == null || (k40Var = k40VarArr[b.ordinal()]) == null) ? new k40(w41Var, c36Var, b, k40VarArr) : k40Var;
    }

    public final ed3 b() {
        Context context = (Context) this.b;
        k7f.p(!this.a);
        this.a = true;
        if (((v37) this.d) == null) {
            this.d = new v37(new w30[0]);
        }
        v50 v50Var = (v50) this.f;
        ad3 ad3Var = (ad3) this.g;
        if (v50Var == null) {
            if (ad3Var == null) {
                this.g = new ad3(context);
            }
            if (((hn7) this.e) == null) {
                this.e = hn7.b;
            }
            o9d o9dVar = new o9d();
            o9dVar.a = context != null ? context.getApplicationContext() : null;
            o9dVar.c = hn7.b;
            if (context == null) {
                o9dVar.d = b10.f;
            }
            b10 b10Var = context == null ? (b10) this.c : null;
            Context context2 = (Context) o9dVar.a;
            if (context2 == null) {
                o9dVar.d = b10Var;
            }
            ad3 ad3Var2 = (ad3) this.g;
            o9dVar.b = ad3Var2;
            o9dVar.c = (hn7) this.e;
            if (ad3Var2 == null) {
                o9dVar.b = new ad3(context2);
            }
            this.f = new v50(o9dVar);
        } else {
            k7f.p(ad3Var == null);
            k7f.p(((hn7) this.e) == null);
        }
        return new ed3(this);
    }

    public final void c(oha ohaVar, int i) {
        w41 w41Var = (w41) this.b;
        ohaVar.getClass();
        int ordinal = ((ked) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!w41Var.b) {
                w41Var.n(',');
            }
            w41Var.m();
            return;
        }
        if (ordinal == 2) {
            if (w41Var.b) {
                this.a = true;
                w41Var.m();
                return;
            }
            if (i % 2 == 0) {
                w41Var.n(',');
                w41Var.m();
            } else {
                w41Var.n(':');
                w41Var.p();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!w41Var.b) {
                w41Var.n(',');
            }
            w41Var.m();
            fqd.a((c36) this.c, ohaVar);
            k(ohaVar.g(i));
            w41Var.n(':');
            w41Var.p();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            w41Var.n(',');
            w41Var.p();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((il1) ((w41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((il1) ((w41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(oha ohaVar, int i, long j) {
        ohaVar.getClass();
        c(ohaVar, i);
        e(j);
    }

    public final void g() {
        ((il1) ((w41) this.b).c).c("null");
    }

    public final void h(oha ohaVar, int i, t36 t36Var, Object obj) {
        ohaVar.getClass();
        t36Var.getClass();
        ohaVar.getClass();
        t36Var.getClass();
        c(ohaVar, i);
        if (t36Var.d().c()) {
            j(t36Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(t36Var, obj);
        }
    }

    public final void i(oha ohaVar, int i, t36 t36Var, Object obj) {
        ohaVar.getClass();
        t36Var.getClass();
        c(ohaVar, i);
        j(t36Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(t36 t36Var, Object obj) {
        String str;
        t36Var.getClass();
        lp3 lp3Var = ((c36) this.c).a;
        int ordinal = ((tk2) lp3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                x9f e = t36Var.d().e();
                if (dy5.a(e, vnb.b) || dy5.a(e, vnb.e)) {
                    oha d = t36Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) lp3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof d36) {
                            str = ((d36) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = t36Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    t36Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new ks2();
            }
        }
        str = null;
        if (str != null) {
        }
        t36Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((w41) this.b).o(str);
    }

    public final void l(oha ohaVar) {
        ohaVar.getClass();
        ked kedVar = (ked) this.d;
        w41 w41Var = (w41) this.b;
        w41Var.b = false;
        w41Var.n(kedVar.b);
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
        if (!((by2) this.f).h && !z) {
            return false;
        }
        rv7 rv7Var = (rv7) this.e;
        if (rv7Var != null) {
            rv7Var.n((dy2) this.b, rv7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((pe2) this.g);
        }
        this.a = true;
        u64 u64Var = (u64) this.d;
        LaunchActivity launchActivity = (LaunchActivity) u64Var.b;
        Intent intent = (Intent) u64Var.c;
        String str = LaunchActivity.D1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(oha ohaVar) {
        return false;
    }

    public k40(w41 w41Var, c36 c36Var, ked kedVar, k40[] k40VarArr) {
        this.b = w41Var;
        this.c = c36Var;
        this.d = kedVar;
        this.e = k40VarArr;
        int ordinal = kedVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
