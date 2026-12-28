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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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

    public static void n(ix3 ix3Var) {
        d50 d50Var = new d50();
        d50Var.b = new jx2(d50Var, (byte) 0);
        d50Var.d = ix3Var;
        int i = b6f.w0;
        d50Var.g = new va2(d50Var, (byte) 19);
        d50Var.f = hx2.r(i);
        d50Var.e = yv7.f(i);
        d50Var.c = new Handler(Looper.myLooper());
        if (d50Var.o(false)) {
            return;
        }
        ((yv7) d50Var.e).a((jx2) d50Var.b, yv7.N);
        ((Handler) d50Var.c).postDelayed((va2) d50Var.g, 1000L);
    }

    public final d50 a(uga ugaVar) {
        d50 d50Var;
        d50[] d50VarArr = (d50[]) this.e;
        ugaVar.getClass();
        m36 m36Var = (m36) this.c;
        d1g b = u2i.b(m36Var, ugaVar);
        char c = b.a;
        e51 e51Var = (e51) this.b;
        e51Var.m(c);
        e51Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ugaVar.a();
            }
            e51Var.l();
            e51Var.o(str);
            e51Var.m(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((d1g) this.d) == b ? this : (d50VarArr == null || (d50Var = d50VarArr[b.ordinal()]) == null) ? new d50(e51Var, m36Var, b, d50VarArr) : d50Var;
    }

    public final rc3 b() {
        Context context = (Context) this.b;
        evh.q(!this.a);
        this.a = true;
        if (((bl2) this.d) == null) {
            this.d = new bl2(new q40[0]);
        }
        p60 p60Var = (p60) this.f;
        nc3 nc3Var = (nc3) this.g;
        if (p60Var == null) {
            if (nc3Var == null) {
                this.g = new nc3(context);
            }
            if (((g8h) this.e) == null) {
                this.e = g8h.a;
            }
            ewf ewfVar = new ewf(context);
            q10 q10Var = context != null ? null : (q10) this.c;
            Context context2 = (Context) ewfVar.b;
            if (context2 == null) {
                ewfVar.e = q10Var;
            }
            nc3 nc3Var2 = (nc3) this.g;
            ewfVar.c = nc3Var2;
            ewfVar.d = (g8h) this.e;
            if (nc3Var2 == null) {
                ewfVar.c = new nc3(context2);
            }
            this.f = new p60(ewfVar);
        } else {
            evh.q(nc3Var == null);
            evh.q(((g8h) this.e) == null);
        }
        return new rc3(this);
    }

    public final void c(uga ugaVar, int i) {
        e51 e51Var = (e51) this.b;
        ugaVar.getClass();
        int ordinal = ((d1g) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!e51Var.b) {
                e51Var.m(',');
            }
            e51Var.l();
            return;
        }
        if (ordinal == 2) {
            if (e51Var.b) {
                this.a = true;
                e51Var.l();
                return;
            }
            if (i % 2 == 0) {
                e51Var.m(',');
                e51Var.l();
            } else {
                e51Var.m(':');
                e51Var.q();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!e51Var.b) {
                e51Var.m(',');
            }
            e51Var.l();
            zcg.a((m36) this.c, ugaVar);
            k(ugaVar.g(i));
            e51Var.m(':');
            e51Var.q();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            e51Var.m(',');
            e51Var.q();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((ll1) ((e51) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((ll1) ((e51) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(uga ugaVar, int i, long j) {
        ugaVar.getClass();
        c(ugaVar, i);
        e(j);
    }

    public final void g() {
        ((ll1) ((e51) this.b).c).c("null");
    }

    public final void h(uga ugaVar, int i, d46 d46Var, Object obj) {
        ugaVar.getClass();
        d46Var.getClass();
        ugaVar.getClass();
        d46Var.getClass();
        c(ugaVar, i);
        if (d46Var.d().c()) {
            j(d46Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(d46Var, obj);
        }
    }

    public final void i(uga ugaVar, int i, d46 d46Var, Object obj) {
        ugaVar.getClass();
        d46Var.getClass();
        c(ugaVar, i);
        j(d46Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(d46 d46Var, Object obj) {
        String str;
        d46Var.getClass();
        bl2 bl2Var = ((m36) this.c).a;
        int ordinal = ((dk2) bl2Var.b).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                gxh e = d46Var.d().e();
                if (uy5.a(e, ylb.b) || uy5.a(e, ylb.e)) {
                    uga d = d46Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) bl2Var.d;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof n36) {
                            str = ((n36) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = d46Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    d46Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new vr2();
            }
        }
        str = null;
        if (str != null) {
        }
        d46Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((e51) this.b).o(str);
    }

    public final void l(uga ugaVar) {
        ugaVar.getClass();
        d1g d1gVar = (d1g) this.d;
        e51 e51Var = (e51) this.b;
        e51Var.b = false;
        e51Var.m(d1gVar.b);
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
        if (!((hx2) this.f).h && !z) {
            return false;
        }
        yv7 yv7Var = (yv7) this.e;
        if (yv7Var != null) {
            yv7Var.n((jx2) this.b, yv7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((va2) this.g);
        }
        this.a = true;
        ix3 ix3Var = (ix3) this.d;
        LaunchActivity launchActivity = (LaunchActivity) ix3Var.b;
        Intent intent = (Intent) ix3Var.c;
        String str = LaunchActivity.I1;
        launchActivity.W(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(uga ugaVar) {
        return false;
    }

    public d50(e51 e51Var, m36 m36Var, d1g d1gVar, d50[] d50VarArr) {
        this.b = e51Var;
        this.c = m36Var;
        this.d = d1gVar;
        this.e = d50VarArr;
        int ordinal = d1gVar.ordinal();
        if (d50VarArr != null) {
            d50 d50Var = d50VarArr[ordinal];
            if (d50Var == null && d50Var == this) {
                return;
            }
            d50VarArr[ordinal] = this;
        }
    }
}
