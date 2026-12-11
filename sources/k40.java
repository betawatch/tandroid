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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                this.c = a10.f;
                break;
            default:
                this.d = m40.a;
                this.a = true;
                this.g = p40.H;
                this.b = context;
                break;
        }
    }

    public static void n(e64 e64Var) {
        k40 k40Var = new k40();
        k40Var.b = new rx2(k40Var, (byte) 0);
        k40Var.d = e64Var;
        int i = djc.t0;
        k40Var.g = new je2(k40Var, (byte) 17);
        k40Var.f = px2.r(i);
        k40Var.e = ru7.f(i);
        k40Var.c = new Handler(Looper.myLooper());
        if (k40Var.o(false)) {
            return;
        }
        ((ru7) k40Var.e).a((rx2) k40Var.b, ru7.N);
        ((Handler) k40Var.c).postDelayed((je2) k40Var.g, 1000L);
    }

    public final k40 a(gga ggaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        ggaVar.getClass();
        e26 e26Var = (e26) this.c;
        icd b = mcf.b(e26Var, ggaVar);
        char c = b.a;
        w41 w41Var = (w41) this.b;
        w41Var.k(c);
        w41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ggaVar.a();
            }
            w41Var.j();
            w41Var.l(str);
            w41Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((icd) this.d) == b ? this : (k40VarArr == null || (k40Var = k40VarArr[b.ordinal()]) == null) ? new k40(w41Var, e26Var, b, k40VarArr) : k40Var;
    }

    public final qc3 b() {
        Context context = (Context) this.b;
        g5f.p(!this.a);
        this.a = true;
        if (((x27) this.d) == null) {
            this.d = new x27(new w30[0]);
        }
        u50 u50Var = (u50) this.f;
        mc3 mc3Var = (mc3) this.g;
        if (u50Var == null) {
            if (mc3Var == null) {
                this.g = new mc3(context);
            }
            if (((hm7) this.e) == null) {
                this.e = hm7.b;
            }
            k7d k7dVar = new k7d();
            k7dVar.a = context != null ? context.getApplicationContext() : null;
            k7dVar.c = hm7.b;
            if (context == null) {
                k7dVar.d = a10.f;
            }
            a10 a10Var = context == null ? (a10) this.c : null;
            Context context2 = (Context) k7dVar.a;
            if (context2 == null) {
                k7dVar.d = a10Var;
            }
            mc3 mc3Var2 = (mc3) this.g;
            k7dVar.b = mc3Var2;
            k7dVar.c = (hm7) this.e;
            if (mc3Var2 == null) {
                k7dVar.b = new mc3(context2);
            }
            this.f = new u50(k7dVar);
        } else {
            g5f.p(mc3Var == null);
            g5f.p(((hm7) this.e) == null);
        }
        return new qc3(this);
    }

    public final void c(gga ggaVar, int i) {
        w41 w41Var = (w41) this.b;
        ggaVar.getClass();
        int ordinal = ((icd) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!w41Var.b) {
                w41Var.k(',');
            }
            w41Var.j();
            return;
        }
        if (ordinal == 2) {
            if (w41Var.b) {
                this.a = true;
                w41Var.j();
                return;
            }
            if (i % 2 == 0) {
                w41Var.k(',');
                w41Var.j();
            } else {
                w41Var.k(':');
                w41Var.m();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!w41Var.b) {
                w41Var.k(',');
            }
            w41Var.j();
            dod.a((e26) this.c, ggaVar);
            k(ggaVar.g(i));
            w41Var.k(':');
            w41Var.m();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            w41Var.k(',');
            w41Var.m();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((fl1) ((w41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((fl1) ((w41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(gga ggaVar, int i, long j) {
        ggaVar.getClass();
        c(ggaVar, i);
        e(j);
    }

    public final void g() {
        ((fl1) ((w41) this.b).c).c("null");
    }

    public final void h(gga ggaVar, int i, v26 v26Var, Object obj) {
        ggaVar.getClass();
        v26Var.getClass();
        ggaVar.getClass();
        v26Var.getClass();
        c(ggaVar, i);
        if (v26Var.d().c()) {
            j(v26Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(v26Var, obj);
        }
    }

    public final void i(gga ggaVar, int i, v26 v26Var, Object obj) {
        ggaVar.getClass();
        v26Var.getClass();
        c(ggaVar, i);
        j(v26Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(v26 v26Var, Object obj) {
        String str;
        v26Var.getClass();
        wo3 wo3Var = ((e26) this.c).a;
        int ordinal = ((hk2) wo3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                s7f e = v26Var.d().e();
                if (fx5.a(e, cmb.b) || fx5.a(e, cmb.e)) {
                    gga d = v26Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) wo3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof f26) {
                            str = ((f26) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = v26Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    v26Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new yr2();
            }
        }
        str = null;
        if (str != null) {
        }
        v26Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((w41) this.b).l(str);
    }

    public final void l(gga ggaVar) {
        ggaVar.getClass();
        icd icdVar = (icd) this.d;
        w41 w41Var = (w41) this.b;
        w41Var.b = false;
        w41Var.k(icdVar.b);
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
        if (!((px2) this.f).h && !z) {
            return false;
        }
        ru7 ru7Var = (ru7) this.e;
        if (ru7Var != null) {
            ru7Var.n((rx2) this.b, ru7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((je2) this.g);
        }
        this.a = true;
        e64 e64Var = (e64) this.d;
        LaunchActivity launchActivity = (LaunchActivity) e64Var.b;
        Intent intent = (Intent) e64Var.c;
        String str = LaunchActivity.D1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(gga ggaVar) {
        return false;
    }

    public k40(w41 w41Var, e26 e26Var, icd icdVar, k40[] k40VarArr) {
        this.b = w41Var;
        this.c = e26Var;
        this.d = icdVar;
        this.e = k40VarArr;
        int ordinal = icdVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
