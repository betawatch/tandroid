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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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

    public static void n(j04 j04Var) {
        s50 s50Var = new s50();
        s50Var.b = new d03(s50Var, (byte) 0);
        s50Var.d = j04Var;
        int i = mfe.w0;
        s50Var.g = new xc2(s50Var, (byte) 19);
        s50Var.f = b03.r(i);
        s50Var.e = e38.f(i);
        s50Var.c = new Handler(Looper.myLooper());
        if (s50Var.o(false)) {
            return;
        }
        ((e38) s50Var.e).a((d03) s50Var.b, e38.N);
        ((Handler) s50Var.c).postDelayed((xc2) s50Var.g, 1000L);
    }

    public final s50 a(xqa xqaVar) {
        s50 s50Var;
        s50[] s50VarArr = (s50[]) this.e;
        xqaVar.getClass();
        j96 j96Var = (j96) this.c;
        taf b = obh.b(j96Var, xqaVar);
        char c = b.a;
        h61 h61Var = (h61) this.b;
        h61Var.l(c);
        h61Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = xqaVar.a();
            }
            h61Var.k();
            h61Var.m(str);
            h61Var.l(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((taf) this.d) == b ? this : (s50VarArr == null || (s50Var = s50VarArr[b.ordinal()]) == null) ? new s50(h61Var, j96Var, b, s50VarArr) : s50Var;
    }

    public final of3 b() {
        Context context = (Context) this.b;
        i4h.q(!this.a);
        this.a = true;
        if (((t63) this.d) == null) {
            this.d = new t63(new f50[0]);
        }
        e70 e70Var = (e70) this.f;
        kf3 kf3Var = (kf3) this.g;
        if (e70Var == null) {
            if (kf3Var == null) {
                this.g = new kf3(context);
            }
            if (((yhg) this.e) == null) {
                this.e = yhg.a;
            }
            t5f t5fVar = new t5f(context);
            f20 f20Var = context != null ? null : (f20) this.c;
            Context context2 = (Context) t5fVar.b;
            if (context2 == null) {
                t5fVar.e = f20Var;
            }
            kf3 kf3Var2 = (kf3) this.g;
            t5fVar.c = kf3Var2;
            t5fVar.d = (yhg) this.e;
            if (kf3Var2 == null) {
                t5fVar.c = new kf3(context2);
            }
            this.f = new e70(t5fVar);
        } else {
            i4h.q(kf3Var == null);
            i4h.q(((yhg) this.e) == null);
        }
        return new of3(this);
    }

    public final void c(xqa xqaVar, int i) {
        h61 h61Var = (h61) this.b;
        xqaVar.getClass();
        int ordinal = ((taf) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!h61Var.b) {
                h61Var.l(',');
            }
            h61Var.k();
            return;
        }
        if (ordinal == 2) {
            if (h61Var.b) {
                this.a = true;
                h61Var.k();
                return;
            }
            if (i % 2 == 0) {
                h61Var.l(',');
                h61Var.k();
            } else {
                h61Var.l(':');
                h61Var.n();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!h61Var.b) {
                h61Var.l(',');
            }
            h61Var.k();
            qmf.a((j96) this.c, xqaVar);
            k(xqaVar.g(i));
            h61Var.l(':');
            h61Var.n();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            h61Var.l(',');
            h61Var.n();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((wm1) ((h61) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((wm1) ((h61) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(xqa xqaVar, int i, long j) {
        xqaVar.getClass();
        c(xqaVar, i);
        e(j);
    }

    public final void g() {
        ((wm1) ((h61) this.b).c).c("null");
    }

    public final void h(xqa xqaVar, int i, aa6 aa6Var, Object obj) {
        xqaVar.getClass();
        aa6Var.getClass();
        xqaVar.getClass();
        aa6Var.getClass();
        c(xqaVar, i);
        if (aa6Var.d().c()) {
            j(aa6Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(aa6Var, obj);
        }
    }

    public final void i(xqa xqaVar, int i, aa6 aa6Var, Object obj) {
        xqaVar.getClass();
        aa6Var.getClass();
        c(xqaVar, i);
        j(aa6Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(aa6 aa6Var, Object obj) {
        String str;
        aa6Var.getClass();
        t63 t63Var = ((j96) this.c).a;
        int ordinal = ((rm2) t63Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                q6h e = aa6Var.d().e();
                if (i46.a(e, mxb.b) || i46.a(e, mxb.e)) {
                    xqa d = aa6Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) t63Var.c;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof k96) {
                            str = ((k96) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = aa6Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    aa6Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new ku2();
            }
        }
        str = null;
        if (str != null) {
        }
        aa6Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((h61) this.b).m(str);
    }

    public final void l(xqa xqaVar) {
        xqaVar.getClass();
        taf tafVar = (taf) this.d;
        h61 h61Var = (h61) this.b;
        h61Var.b = false;
        h61Var.l(tafVar.b);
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
        if (!((b03) this.f).h && !z) {
            return false;
        }
        e38 e38Var = (e38) this.e;
        if (e38Var != null) {
            e38Var.n((d03) this.b, e38.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((xc2) this.g);
        }
        this.a = true;
        j04 j04Var = (j04) this.d;
        LaunchActivity launchActivity = (LaunchActivity) j04Var.b;
        Intent intent = (Intent) j04Var.c;
        String str = LaunchActivity.I1;
        launchActivity.W(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(xqa xqaVar) {
        return false;
    }

    public s50(h61 h61Var, j96 j96Var, taf tafVar, s50[] s50VarArr) {
        this.b = h61Var;
        this.c = j96Var;
        this.d = tafVar;
        this.e = s50VarArr;
        int ordinal = tafVar.ordinal();
        if (s50VarArr != null) {
            s50 s50Var = s50VarArr[ordinal];
            if (s50Var == null && s50Var == this) {
                return;
            }
            s50VarArr[ordinal] = this;
        }
    }
}
