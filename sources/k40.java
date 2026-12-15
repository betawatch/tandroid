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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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

    public static void n(s64 s64Var) {
        k40 k40Var = new k40();
        k40Var.b = new dy2(k40Var, (byte) 0);
        k40Var.d = s64Var;
        int i = wkc.t0;
        k40Var.g = new pe2(k40Var, (byte) 17);
        k40Var.f = by2.r(i);
        k40Var.e = ov7.f(i);
        k40Var.c = new Handler(Looper.myLooper());
        if (k40Var.o(false)) {
            return;
        }
        ((ov7) k40Var.e).a((dy2) k40Var.b, ov7.N);
        ((Handler) k40Var.c).postDelayed((pe2) k40Var.g, 1000L);
    }

    public final k40 a(lha lhaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        lhaVar.getClass();
        a36 a36Var = (a36) this.c;
        bed b = fef.b(a36Var, lhaVar);
        char c = b.a;
        w41 w41Var = (w41) this.b;
        w41Var.n(c);
        w41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = lhaVar.a();
            }
            w41Var.m();
            w41Var.o(str);
            w41Var.n(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((bed) this.d) == b ? this : (k40VarArr == null || (k40Var = k40VarArr[b.ordinal()]) == null) ? new k40(w41Var, a36Var, b, k40VarArr) : k40Var;
    }

    public final ed3 b() {
        Context context = (Context) this.b;
        a7f.p(!this.a);
        this.a = true;
        if (((s37) this.d) == null) {
            this.d = new s37(new w30[0]);
        }
        v50 v50Var = (v50) this.f;
        ad3 ad3Var = (ad3) this.g;
        if (v50Var == null) {
            if (ad3Var == null) {
                this.g = new ad3(context);
            }
            if (((en7) this.e) == null) {
                this.e = en7.b;
            }
            f9d f9dVar = new f9d();
            f9dVar.a = context != null ? context.getApplicationContext() : null;
            f9dVar.c = en7.b;
            if (context == null) {
                f9dVar.d = b10.f;
            }
            b10 b10Var = context == null ? (b10) this.c : null;
            Context context2 = (Context) f9dVar.a;
            if (context2 == null) {
                f9dVar.d = b10Var;
            }
            ad3 ad3Var2 = (ad3) this.g;
            f9dVar.b = ad3Var2;
            f9dVar.c = (en7) this.e;
            if (ad3Var2 == null) {
                f9dVar.b = new ad3(context2);
            }
            this.f = new v50(f9dVar);
        } else {
            a7f.p(ad3Var == null);
            a7f.p(((en7) this.e) == null);
        }
        return new ed3(this);
    }

    public final void c(lha lhaVar, int i) {
        w41 w41Var = (w41) this.b;
        lhaVar.getClass();
        int ordinal = ((bed) this.d).ordinal();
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
            vpd.a((a36) this.c, lhaVar);
            k(lhaVar.g(i));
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

    public final void f(lha lhaVar, int i, long j) {
        lhaVar.getClass();
        c(lhaVar, i);
        e(j);
    }

    public final void g() {
        ((il1) ((w41) this.b).c).c("null");
    }

    public final void h(lha lhaVar, int i, r36 r36Var, Object obj) {
        lhaVar.getClass();
        r36Var.getClass();
        lhaVar.getClass();
        r36Var.getClass();
        c(lhaVar, i);
        if (r36Var.d().c()) {
            j(r36Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(r36Var, obj);
        }
    }

    public final void i(lha lhaVar, int i, r36 r36Var, Object obj) {
        lhaVar.getClass();
        r36Var.getClass();
        c(lhaVar, i);
        j(r36Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(r36 r36Var, Object obj) {
        String str;
        r36Var.getClass();
        jp3 jp3Var = ((a36) this.c).a;
        int ordinal = ((tk2) jp3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                n9f e = r36Var.d().e();
                if (by5.a(e, onb.b) || by5.a(e, onb.e)) {
                    lha d = r36Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) jp3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof b36) {
                            str = ((b36) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = r36Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    r36Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new ks2();
            }
        }
        str = null;
        if (str != null) {
        }
        r36Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((w41) this.b).o(str);
    }

    public final void l(lha lhaVar) {
        lhaVar.getClass();
        bed bedVar = (bed) this.d;
        w41 w41Var = (w41) this.b;
        w41Var.b = false;
        w41Var.n(bedVar.b);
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
        ov7 ov7Var = (ov7) this.e;
        if (ov7Var != null) {
            ov7Var.n((dy2) this.b, ov7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((pe2) this.g);
        }
        this.a = true;
        s64 s64Var = (s64) this.d;
        LaunchActivity launchActivity = (LaunchActivity) s64Var.b;
        Intent intent = (Intent) s64Var.c;
        String str = LaunchActivity.D1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(lha lhaVar) {
        return false;
    }

    public k40(w41 w41Var, a36 a36Var, bed bedVar, k40[] k40VarArr) {
        this.b = w41Var;
        this.c = a36Var;
        this.d = bedVar;
        this.e = k40VarArr;
        int ordinal = bedVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
