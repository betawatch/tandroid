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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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

    public static void n(v64 v64Var) {
        k40 k40Var = new k40();
        k40Var.b = new dy2(k40Var, (byte) 0);
        k40Var.d = v64Var;
        int i = glc.t0;
        k40Var.g = new pe2(k40Var, (byte) 17);
        k40Var.f = by2.r(i);
        k40Var.e = sv7.f(i);
        k40Var.c = new Handler(Looper.myLooper());
        if (k40Var.o(false)) {
            return;
        }
        ((sv7) k40Var.e).a((dy2) k40Var.b, sv7.N);
        ((Handler) k40Var.c).postDelayed((pe2) k40Var.g, 1000L);
    }

    public final k40 a(pha phaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        phaVar.getClass();
        d36 d36Var = (d36) this.c;
        med b = ref.b(d36Var, phaVar);
        char c = b.a;
        w41 w41Var = (w41) this.b;
        w41Var.n(c);
        w41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = phaVar.a();
            }
            w41Var.m();
            w41Var.o(str);
            w41Var.n(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((med) this.d) == b ? this : (k40VarArr == null || (k40Var = k40VarArr[b.ordinal()]) == null) ? new k40(w41Var, d36Var, b, k40VarArr) : k40Var;
    }

    public final ed3 b() {
        Context context = (Context) this.b;
        m7f.p(!this.a);
        this.a = true;
        if (((w37) this.d) == null) {
            this.d = new w37(new w30[0]);
        }
        v50 v50Var = (v50) this.f;
        ad3 ad3Var = (ad3) this.g;
        if (v50Var == null) {
            if (ad3Var == null) {
                this.g = new ad3(context);
            }
            if (((in7) this.e) == null) {
                this.e = in7.b;
            }
            q9d q9dVar = new q9d();
            q9dVar.a = context != null ? context.getApplicationContext() : null;
            q9dVar.c = in7.b;
            if (context == null) {
                q9dVar.d = b10.f;
            }
            b10 b10Var = context == null ? (b10) this.c : null;
            Context context2 = (Context) q9dVar.a;
            if (context2 == null) {
                q9dVar.d = b10Var;
            }
            ad3 ad3Var2 = (ad3) this.g;
            q9dVar.b = ad3Var2;
            q9dVar.c = (in7) this.e;
            if (ad3Var2 == null) {
                q9dVar.b = new ad3(context2);
            }
            this.f = new v50(q9dVar);
        } else {
            m7f.p(ad3Var == null);
            m7f.p(((in7) this.e) == null);
        }
        return new ed3(this);
    }

    public final void c(pha phaVar, int i) {
        w41 w41Var = (w41) this.b;
        phaVar.getClass();
        int ordinal = ((med) this.d).ordinal();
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
            hqd.a((d36) this.c, phaVar);
            k(phaVar.g(i));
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

    public final void f(pha phaVar, int i, long j) {
        phaVar.getClass();
        c(phaVar, i);
        e(j);
    }

    public final void g() {
        ((il1) ((w41) this.b).c).c("null");
    }

    public final void h(pha phaVar, int i, u36 u36Var, Object obj) {
        phaVar.getClass();
        u36Var.getClass();
        phaVar.getClass();
        u36Var.getClass();
        c(phaVar, i);
        if (u36Var.d().c()) {
            j(u36Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(u36Var, obj);
        }
    }

    public final void i(pha phaVar, int i, u36 u36Var, Object obj) {
        phaVar.getClass();
        u36Var.getClass();
        c(phaVar, i);
        j(u36Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(u36 u36Var, Object obj) {
        String str;
        u36Var.getClass();
        lp3 lp3Var = ((d36) this.c).a;
        int ordinal = ((tk2) lp3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                z9f e = u36Var.d().e();
                if (ey5.a(e, ynb.b) || ey5.a(e, ynb.e)) {
                    pha d = u36Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) lp3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof e36) {
                            str = ((e36) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = u36Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    u36Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new ks2();
            }
        }
        str = null;
        if (str != null) {
        }
        u36Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((w41) this.b).o(str);
    }

    public final void l(pha phaVar) {
        phaVar.getClass();
        med medVar = (med) this.d;
        w41 w41Var = (w41) this.b;
        w41Var.b = false;
        w41Var.n(medVar.b);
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
        sv7 sv7Var = (sv7) this.e;
        if (sv7Var != null) {
            sv7Var.n((dy2) this.b, sv7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((pe2) this.g);
        }
        this.a = true;
        v64 v64Var = (v64) this.d;
        LaunchActivity launchActivity = (LaunchActivity) v64Var.b;
        Intent intent = (Intent) v64Var.c;
        String str = LaunchActivity.D1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(pha phaVar) {
        return false;
    }

    public k40(w41 w41Var, d36 d36Var, med medVar, k40[] k40VarArr) {
        this.b = w41Var;
        this.c = d36Var;
        this.d = medVar;
        this.e = k40VarArr;
        int ordinal = medVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
