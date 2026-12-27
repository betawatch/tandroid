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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s50 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public s50(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = f20.f;
                break;
            default:
                this.d = u50.a;
                this.a = true;
                this.g = y50.H;
                this.b = context;
                break;
        }
    }

    public static void n(i04 i04Var) {
        s50 s50Var = new s50();
        s50Var.b = new c03(s50Var, (byte) 0);
        s50Var.d = i04Var;
        int i = aee.w0;
        s50Var.g = new wc2(s50Var, (byte) 19);
        s50Var.f = a03.r(i);
        s50Var.e = q28.f(i);
        s50Var.c = new Handler(Looper.myLooper());
        if (s50Var.o(false)) {
            return;
        }
        ((q28) s50Var.e).a((c03) s50Var.b, q28.N);
        ((Handler) s50Var.c).postDelayed((wc2) s50Var.g, 1000L);
    }

    public final s50 a(ypa ypaVar) {
        s50 s50Var;
        s50[] s50VarArr = (s50[]) this.e;
        ypaVar.getClass();
        h96 h96Var = (h96) this.c;
        e9f b = lah.b(h96Var, ypaVar);
        char c = b.a;
        g61 g61Var = (g61) this.b;
        g61Var.l(c);
        g61Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ypaVar.a();
            }
            g61Var.k();
            g61Var.m(str);
            g61Var.l(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((e9f) this.d) == b ? this : (s50VarArr == null || (s50Var = s50VarArr[b.ordinal()]) == null) ? new s50(g61Var, h96Var, b, s50VarArr) : s50Var;
    }

    public final nf3 b() {
        Context context = (Context) this.b;
        v2h.q(!this.a);
        this.a = true;
        if (((s63) this.d) == null) {
            this.d = new s63(new f50[0]);
        }
        e70 e70Var = (e70) this.f;
        jf3 jf3Var = (jf3) this.g;
        if (e70Var == null) {
            if (jf3Var == null) {
                this.g = new jf3(context);
            }
            if (((jgg) this.e) == null) {
                this.e = jgg.a;
            }
            e4f e4fVar = new e4f(context);
            f20 f20Var = context != null ? null : (f20) this.c;
            Context context2 = (Context) e4fVar.b;
            if (context2 == null) {
                e4fVar.e = f20Var;
            }
            jf3 jf3Var2 = (jf3) this.g;
            e4fVar.c = jf3Var2;
            e4fVar.d = (jgg) this.e;
            if (jf3Var2 == null) {
                e4fVar.c = new jf3(context2);
            }
            this.f = new e70(e4fVar);
        } else {
            v2h.q(jf3Var == null);
            v2h.q(((jgg) this.e) == null);
        }
        return new nf3(this);
    }

    public final void c(ypa ypaVar, int i) {
        g61 g61Var = (g61) this.b;
        ypaVar.getClass();
        int ordinal = ((e9f) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!g61Var.b) {
                g61Var.l(',');
            }
            g61Var.k();
            return;
        }
        if (ordinal == 2) {
            if (g61Var.b) {
                this.a = true;
                g61Var.k();
                return;
            }
            if (i % 2 == 0) {
                g61Var.l(',');
                g61Var.k();
            } else {
                g61Var.l(':');
                g61Var.n();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!g61Var.b) {
                g61Var.l(',');
            }
            g61Var.k();
            clf.a((h96) this.c, ypaVar);
            k(ypaVar.g(i));
            g61Var.l(':');
            g61Var.n();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            g61Var.l(',');
            g61Var.n();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((vm1) ((g61) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((vm1) ((g61) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(ypa ypaVar, int i, long j) {
        ypaVar.getClass();
        c(ypaVar, i);
        e(j);
    }

    public final void g() {
        ((vm1) ((g61) this.b).c).c("null");
    }

    public final void h(ypa ypaVar, int i, y96 y96Var, Object obj) {
        ypaVar.getClass();
        y96Var.getClass();
        ypaVar.getClass();
        y96Var.getClass();
        c(ypaVar, i);
        if (y96Var.d().c()) {
            j(y96Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(y96Var, obj);
        }
    }

    public final void i(ypa ypaVar, int i, y96 y96Var, Object obj) {
        ypaVar.getClass();
        y96Var.getClass();
        c(ypaVar, i);
        j(y96Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(y96 y96Var, Object obj) {
        String str;
        y96Var.getClass();
        s63 s63Var = ((h96) this.c).a;
        int ordinal = ((qm2) s63Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                e5h e = y96Var.d().e();
                if (g46.a(e, owb.b) || g46.a(e, owb.e)) {
                    ypa d = y96Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) s63Var.c;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof i96) {
                            str = ((i96) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = y96Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    y96Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new ju2();
            }
        }
        str = null;
        if (str != null) {
        }
        y96Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((g61) this.b).m(str);
    }

    public final void l(ypa ypaVar) {
        ypaVar.getClass();
        e9f e9fVar = (e9f) this.d;
        g61 g61Var = (g61) this.b;
        g61Var.b = false;
        g61Var.l(e9fVar.b);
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
        if (!((a03) this.f).h && !z) {
            return false;
        }
        q28 q28Var = (q28) this.e;
        if (q28Var != null) {
            q28Var.n((c03) this.b, q28.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((wc2) this.g);
        }
        this.a = true;
        i04 i04Var = (i04) this.d;
        LaunchActivity launchActivity = (LaunchActivity) i04Var.b;
        Intent intent = (Intent) i04Var.c;
        String str = LaunchActivity.I1;
        launchActivity.W(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(ypa ypaVar) {
        return false;
    }

    public s50(g61 g61Var, h96 h96Var, e9f e9fVar, s50[] s50VarArr) {
        this.b = g61Var;
        this.c = h96Var;
        this.d = e9fVar;
        this.e = s50VarArr;
        int ordinal = e9fVar.ordinal();
        if (s50VarArr != null) {
            s50 s50Var = s50VarArr[ordinal];
            if (s50Var == null && s50Var == this) {
                return;
            }
            s50VarArr[ordinal] = this;
        }
    }
}
