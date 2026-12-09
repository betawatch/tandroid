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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                this.g = p40.H;
                this.b = context;
                break;
        }
    }

    public static void n(g64 g64Var) {
        k40 k40Var = new k40();
        k40Var.b = new ux2(k40Var, (byte) 0);
        k40Var.d = g64Var;
        int i = njc.t0;
        k40Var.g = new ab2(k40Var, (byte) 19);
        k40Var.f = sx2.r(i);
        k40Var.e = dv7.f(i);
        k40Var.c = new Handler(Looper.myLooper());
        if (k40Var.o(false)) {
            return;
        }
        ((dv7) k40Var.e).a((ux2) k40Var.b, dv7.N);
        ((Handler) k40Var.c).postDelayed((ab2) k40Var.g, 1000L);
    }

    public final k40 a(oga ogaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        ogaVar.getClass();
        g26 g26Var = (g26) this.c;
        qcd b = ucf.b(g26Var, ogaVar);
        char c = b.a;
        w41 w41Var = (w41) this.b;
        w41Var.l(c);
        w41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ogaVar.a();
            }
            w41Var.k();
            w41Var.m(str);
            w41Var.l(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((qcd) this.d) == b ? this : (k40VarArr == null || (k40Var = k40VarArr[b.ordinal()]) == null) ? new k40(w41Var, g26Var, b, k40VarArr) : k40Var;
    }

    public final sc3 b() {
        Context context = (Context) this.b;
        p5f.p(!this.a);
        this.a = true;
        if (((j37) this.d) == null) {
            this.d = new j37(new x30[0]);
        }
        u50 u50Var = (u50) this.f;
        oc3 oc3Var = (oc3) this.g;
        if (u50Var == null) {
            if (oc3Var == null) {
                this.g = new oc3(context);
            }
            if (((um7) this.e) == null) {
                this.e = um7.b;
            }
            t7d t7dVar = new t7d();
            t7dVar.a = context != null ? context.getApplicationContext() : null;
            t7dVar.c = um7.b;
            if (context == null) {
                t7dVar.d = b10.f;
            }
            b10 b10Var = context == null ? (b10) this.c : null;
            Context context2 = (Context) t7dVar.a;
            if (context2 == null) {
                t7dVar.d = b10Var;
            }
            oc3 oc3Var2 = (oc3) this.g;
            t7dVar.b = oc3Var2;
            t7dVar.c = (um7) this.e;
            if (oc3Var2 == null) {
                t7dVar.b = new oc3(context2);
            }
            this.f = new u50(t7dVar);
        } else {
            p5f.p(oc3Var == null);
            p5f.p(((um7) this.e) == null);
        }
        return new sc3(this);
    }

    public final void c(oga ogaVar, int i) {
        w41 w41Var = (w41) this.b;
        ogaVar.getClass();
        int ordinal = ((qcd) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!w41Var.b) {
                w41Var.l(',');
            }
            w41Var.k();
            return;
        }
        if (ordinal == 2) {
            if (w41Var.b) {
                this.a = true;
                w41Var.k();
                return;
            }
            if (i % 2 == 0) {
                w41Var.l(',');
                w41Var.k();
            } else {
                w41Var.l(':');
                w41Var.n();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!w41Var.b) {
                w41Var.l(',');
            }
            w41Var.k();
            kod.a((g26) this.c, ogaVar);
            k(ogaVar.g(i));
            w41Var.l(':');
            w41Var.n();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            w41Var.l(',');
            w41Var.n();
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

    public final void f(oga ogaVar, int i, long j) {
        ogaVar.getClass();
        c(ogaVar, i);
        e(j);
    }

    public final void g() {
        ((il1) ((w41) this.b).c).c("null");
    }

    public final void h(oga ogaVar, int i, x26 x26Var, Object obj) {
        ogaVar.getClass();
        x26Var.getClass();
        ogaVar.getClass();
        x26Var.getClass();
        c(ogaVar, i);
        if (x26Var.d().c()) {
            j(x26Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(x26Var, obj);
        }
    }

    public final void i(oga ogaVar, int i, x26 x26Var, Object obj) {
        ogaVar.getClass();
        x26Var.getClass();
        c(ogaVar, i);
        j(x26Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(x26 x26Var, Object obj) {
        String str;
        x26Var.getClass();
        xo3 xo3Var = ((g26) this.c).a;
        int ordinal = ((hk2) xo3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                b8f e = x26Var.d().e();
                if (hx5.a(e, hmb.b) || hx5.a(e, hmb.e)) {
                    oga d = x26Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) xo3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof h26) {
                            str = ((h26) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = x26Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    x26Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new zr2();
            }
        }
        str = null;
        if (str != null) {
        }
        x26Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((w41) this.b).m(str);
    }

    public final void l(oga ogaVar) {
        ogaVar.getClass();
        qcd qcdVar = (qcd) this.d;
        w41 w41Var = (w41) this.b;
        w41Var.b = false;
        w41Var.l(qcdVar.b);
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
        if (!((sx2) this.f).h && !z) {
            return false;
        }
        dv7 dv7Var = (dv7) this.e;
        if (dv7Var != null) {
            dv7Var.n((ux2) this.b, dv7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((ab2) this.g);
        }
        this.a = true;
        g64 g64Var = (g64) this.d;
        LaunchActivity launchActivity = (LaunchActivity) g64Var.b;
        Intent intent = (Intent) g64Var.c;
        String str = LaunchActivity.C1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(oga ogaVar) {
        return false;
    }

    public k40(w41 w41Var, g26 g26Var, qcd qcdVar, k40[] k40VarArr) {
        this.b = w41Var;
        this.c = g26Var;
        this.d = qcdVar;
        this.e = k40VarArr;
        int ordinal = qcdVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
