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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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

    public static void n(v44 v44Var) {
        u50 u50Var = new u50();
        u50Var.b = new j03(u50Var, (byte) 0);
        u50Var.d = v44Var;
        int i = yuc.w0;
        u50Var.g = new dd2(u50Var, (byte) 19);
        u50Var.f = h03.r(i);
        u50Var.e = v28.f(i);
        u50Var.c = new Handler(Looper.myLooper());
        if (u50Var.o(false)) {
            return;
        }
        ((v28) u50Var.e).a((j03) u50Var.b, v28.N);
        ((Handler) u50Var.c).postDelayed((dd2) u50Var.g, 1000L);
    }

    public final u50 a(fqa fqaVar) {
        u50 u50Var;
        u50[] u50VarArr = (u50[]) this.e;
        fqaVar.getClass();
        o96 o96Var = (o96) this.c;
        fqd b = vqf.b(o96Var, fqaVar);
        char c = b.a;
        l61 l61Var = (l61) this.b;
        l61Var.k(c);
        l61Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = fqaVar.a();
            }
            l61Var.j();
            l61Var.l(str);
            l61Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((fqd) this.d) == b ? this : (u50VarArr == null || (u50Var = u50VarArr[b.ordinal()]) == null) ? new u50(l61Var, o96Var, b, u50VarArr) : u50Var;
    }

    public final uf3 b() {
        Context context = (Context) this.b;
        tjf.q(!this.a);
        this.a = true;
        if (((z63) this.d) == null) {
            this.d = new z63(new h50[0]);
        }
        g70 g70Var = (g70) this.f;
        qf3 qf3Var = (qf3) this.g;
        if (g70Var == null) {
            if (qf3Var == null) {
                this.g = new qf3(context);
            }
            if (((jxe) this.e) == null) {
                this.e = jxe.a;
            }
            fld fldVar = new fld(context);
            h20 h20Var = context != null ? null : (h20) this.c;
            Context context2 = (Context) fldVar.b;
            if (context2 == null) {
                fldVar.e = h20Var;
            }
            qf3 qf3Var2 = (qf3) this.g;
            fldVar.c = qf3Var2;
            fldVar.d = (jxe) this.e;
            if (qf3Var2 == null) {
                fldVar.c = new qf3(context2);
            }
            this.f = new g70(fldVar);
        } else {
            tjf.q(qf3Var == null);
            tjf.q(((jxe) this.e) == null);
        }
        return new uf3(this);
    }

    public final void c(fqa fqaVar, int i) {
        l61 l61Var = (l61) this.b;
        fqaVar.getClass();
        int ordinal = ((fqd) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!l61Var.b) {
                l61Var.k(',');
            }
            l61Var.j();
            return;
        }
        if (ordinal == 2) {
            if (l61Var.b) {
                this.a = true;
                l61Var.j();
                return;
            }
            if (i % 2 == 0) {
                l61Var.k(',');
                l61Var.j();
            } else {
                l61Var.k(':');
                l61Var.n();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!l61Var.b) {
                l61Var.k(',');
            }
            l61Var.j();
            a2e.a((o96) this.c, fqaVar);
            k(fqaVar.g(i));
            l61Var.k(':');
            l61Var.n();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            l61Var.k(',');
            l61Var.n();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((an1) ((l61) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((an1) ((l61) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(fqa fqaVar, int i, long j) {
        fqaVar.getClass();
        c(fqaVar, i);
        e(j);
    }

    public final void g() {
        ((an1) ((l61) this.b).c).c("null");
    }

    public final void h(fqa fqaVar, int i, fa6 fa6Var, Object obj) {
        fqaVar.getClass();
        fa6Var.getClass();
        fqaVar.getClass();
        fa6Var.getClass();
        c(fqaVar, i);
        if (fa6Var.d().c()) {
            j(fa6Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(fa6Var, obj);
        }
    }

    public final void i(fqa fqaVar, int i, fa6 fa6Var, Object obj) {
        fqaVar.getClass();
        fa6Var.getClass();
        c(fqaVar, i);
        j(fa6Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(fa6 fa6Var, Object obj) {
        String str;
        fa6Var.getClass();
        z63 z63Var = ((o96) this.c).a;
        int ordinal = ((xm2) z63Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                xlf e = fa6Var.d().e();
                if (n46.a(e, vwb.b) || n46.a(e, vwb.e)) {
                    fqa d = fa6Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) z63Var.c;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof p96) {
                            str = ((p96) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = fa6Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    fa6Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new qu2();
            }
        }
        str = null;
        if (str != null) {
        }
        fa6Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((l61) this.b).l(str);
    }

    public final void l(fqa fqaVar) {
        fqaVar.getClass();
        fqd fqdVar = (fqd) this.d;
        l61 l61Var = (l61) this.b;
        l61Var.b = false;
        l61Var.k(fqdVar.b);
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
        if (!((h03) this.f).h && !z) {
            return false;
        }
        v28 v28Var = (v28) this.e;
        if (v28Var != null) {
            v28Var.n((j03) this.b, v28.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((dd2) this.g);
        }
        this.a = true;
        v44 v44Var = (v44) this.d;
        LaunchActivity launchActivity = (LaunchActivity) v44Var.b;
        Intent intent = (Intent) v44Var.c;
        String str = LaunchActivity.I1;
        launchActivity.W(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(fqa fqaVar) {
        return false;
    }

    public u50(l61 l61Var, o96 o96Var, fqd fqdVar, u50[] u50VarArr) {
        this.b = l61Var;
        this.c = o96Var;
        this.d = fqdVar;
        this.e = u50VarArr;
        int ordinal = fqdVar.ordinal();
        if (u50VarArr != null) {
            u50 u50Var = u50VarArr[ordinal];
            if (u50Var == null && u50Var == this) {
                return;
            }
            u50VarArr[ordinal] = this;
        }
    }
}
