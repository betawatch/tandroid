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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d50 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public d50(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = q10.f;
                break;
            default:
                this.d = f50.a;
                this.a = true;
                this.g = j50.H;
                this.b = context;
                break;
        }
    }

    public static void n(jx3 jx3Var) {
        d50 d50Var = new d50();
        d50Var.b = new lx2(d50Var, (byte) 0);
        d50Var.d = jx3Var;
        int i = t9f.w0;
        d50Var.g = new wa2(d50Var, (byte) 19);
        d50Var.f = jx2.r(i);
        d50Var.e = ex7.f(i);
        d50Var.c = new Handler(Looper.myLooper());
        if (d50Var.o(false)) {
            return;
        }
        ((ex7) d50Var.e).a((lx2) d50Var.b, ex7.N);
        ((Handler) d50Var.c).postDelayed((wa2) d50Var.g, 1000L);
    }

    public final d50 a(oia oiaVar) {
        d50 d50Var;
        d50[] d50VarArr = (d50[]) this.e;
        oiaVar.getClass();
        n36 n36Var = (n36) this.c;
        y4g b = m6i.b(n36Var, oiaVar);
        char c = b.a;
        f51 f51Var = (f51) this.b;
        f51Var.m(c);
        f51Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = oiaVar.a();
            }
            f51Var.l();
            f51Var.o(str);
            f51Var.m(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((y4g) this.d) == b ? this : (d50VarArr == null || (d50Var = d50VarArr[b.ordinal()]) == null) ? new d50(f51Var, n36Var, b, d50VarArr) : d50Var;
    }

    public final sc3 b() {
        Context context = (Context) this.b;
        wyh.q(!this.a);
        this.a = true;
        if (((cl2) this.d) == null) {
            this.d = new cl2(new q40[0]);
        }
        p60 p60Var = (p60) this.f;
        oc3 oc3Var = (oc3) this.g;
        if (p60Var == null) {
            if (oc3Var == null) {
                this.g = new oc3(context);
            }
            if (((ach) this.e) == null) {
                this.e = ach.a;
            }
            zzf zzfVar = new zzf(context);
            q10 q10Var = context != null ? null : (q10) this.c;
            Context context2 = (Context) zzfVar.b;
            if (context2 == null) {
                zzfVar.e = q10Var;
            }
            oc3 oc3Var2 = (oc3) this.g;
            zzfVar.c = oc3Var2;
            zzfVar.d = (ach) this.e;
            if (oc3Var2 == null) {
                zzfVar.c = new oc3(context2);
            }
            this.f = new p60(zzfVar);
        } else {
            wyh.q(oc3Var == null);
            wyh.q(((ach) this.e) == null);
        }
        return new sc3(this);
    }

    public final void c(oia oiaVar, int i) {
        f51 f51Var = (f51) this.b;
        oiaVar.getClass();
        int ordinal = ((y4g) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!f51Var.b) {
                f51Var.m(',');
            }
            f51Var.l();
            return;
        }
        if (ordinal == 2) {
            if (f51Var.b) {
                this.a = true;
                f51Var.l();
                return;
            }
            if (i % 2 == 0) {
                f51Var.m(',');
                f51Var.l();
            } else {
                f51Var.m(':');
                f51Var.q();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!f51Var.b) {
                f51Var.m(',');
            }
            f51Var.l();
            sgg.a((n36) this.c, oiaVar);
            k(oiaVar.g(i));
            f51Var.m(':');
            f51Var.q();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            f51Var.m(',');
            f51Var.q();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((ml1) ((f51) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((ml1) ((f51) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(oia oiaVar, int i, long j) {
        oiaVar.getClass();
        c(oiaVar, i);
        e(j);
    }

    public final void g() {
        ((ml1) ((f51) this.b).c).c("null");
    }

    public final void h(oia oiaVar, int i, e46 e46Var, Object obj) {
        oiaVar.getClass();
        e46Var.getClass();
        oiaVar.getClass();
        e46Var.getClass();
        c(oiaVar, i);
        if (e46Var.d().c()) {
            j(e46Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(e46Var, obj);
        }
    }

    public final void i(oia oiaVar, int i, e46 e46Var, Object obj) {
        oiaVar.getClass();
        e46Var.getClass();
        c(oiaVar, i);
        j(e46Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(e46 e46Var, Object obj) {
        String str;
        e46Var.getClass();
        cl2 cl2Var = ((n36) this.c).a;
        int ordinal = ((ek2) cl2Var.b).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                y0i e = e46Var.d().e();
                if (vy5.a(e, ynb.b) || vy5.a(e, ynb.e)) {
                    oia d = e46Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) cl2Var.d;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof o36) {
                            str = ((o36) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = e46Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    e46Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new wr2();
            }
        }
        str = null;
        if (str != null) {
        }
        e46Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((f51) this.b).o(str);
    }

    public final void l(oia oiaVar) {
        oiaVar.getClass();
        y4g y4gVar = (y4g) this.d;
        f51 f51Var = (f51) this.b;
        f51Var.b = false;
        f51Var.m(y4gVar.b);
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
        if (!((jx2) this.f).h && !z) {
            return false;
        }
        ex7 ex7Var = (ex7) this.e;
        if (ex7Var != null) {
            ex7Var.n((lx2) this.b, ex7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((wa2) this.g);
        }
        this.a = true;
        jx3 jx3Var = (jx3) this.d;
        LaunchActivity launchActivity = (LaunchActivity) jx3Var.b;
        Intent intent = (Intent) jx3Var.c;
        String str = LaunchActivity.I1;
        launchActivity.W(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(oia oiaVar) {
        return false;
    }

    public d50(f51 f51Var, n36 n36Var, y4g y4gVar, d50[] d50VarArr) {
        this.b = f51Var;
        this.c = n36Var;
        this.d = y4gVar;
        this.e = d50VarArr;
        int ordinal = y4gVar.ordinal();
        if (d50VarArr != null) {
            d50 d50Var = d50VarArr[ordinal];
            if (d50Var == null && d50Var == this) {
                return;
            }
            d50VarArr[ordinal] = this;
        }
    }
}
