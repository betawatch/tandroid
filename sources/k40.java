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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        int i = ilc.t0;
        k40Var.g = new pe2(k40Var, (byte) 17);
        k40Var.f = by2.r(i);
        k40Var.e = uv7.f(i);
        k40Var.c = new Handler(Looper.myLooper());
        if (k40Var.o(false)) {
            return;
        }
        ((uv7) k40Var.e).a((dy2) k40Var.b, uv7.N);
        ((Handler) k40Var.c).postDelayed((pe2) k40Var.g, 1000L);
    }

    public final k40 a(rha rhaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        rhaVar.getClass();
        f36 f36Var = (f36) this.c;
        oed b = tef.b(f36Var, rhaVar);
        char c = b.a;
        w41 w41Var = (w41) this.b;
        w41Var.n(c);
        w41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = rhaVar.a();
            }
            w41Var.m();
            w41Var.o(str);
            w41Var.n(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((oed) this.d) == b ? this : (k40VarArr == null || (k40Var = k40VarArr[b.ordinal()]) == null) ? new k40(w41Var, f36Var, b, k40VarArr) : k40Var;
    }

    public final ed3 b() {
        Context context = (Context) this.b;
        o7f.p(!this.a);
        this.a = true;
        if (((y37) this.d) == null) {
            this.d = new y37(new w30[0]);
        }
        v50 v50Var = (v50) this.f;
        ad3 ad3Var = (ad3) this.g;
        if (v50Var == null) {
            if (ad3Var == null) {
                this.g = new ad3(context);
            }
            if (((kn7) this.e) == null) {
                this.e = kn7.b;
            }
            s9d s9dVar = new s9d();
            s9dVar.a = context != null ? context.getApplicationContext() : null;
            s9dVar.c = kn7.b;
            if (context == null) {
                s9dVar.d = b10.f;
            }
            b10 b10Var = context == null ? (b10) this.c : null;
            Context context2 = (Context) s9dVar.a;
            if (context2 == null) {
                s9dVar.d = b10Var;
            }
            ad3 ad3Var2 = (ad3) this.g;
            s9dVar.b = ad3Var2;
            s9dVar.c = (kn7) this.e;
            if (ad3Var2 == null) {
                s9dVar.b = new ad3(context2);
            }
            this.f = new v50(s9dVar);
        } else {
            o7f.p(ad3Var == null);
            o7f.p(((kn7) this.e) == null);
        }
        return new ed3(this);
    }

    public final void c(rha rhaVar, int i) {
        w41 w41Var = (w41) this.b;
        rhaVar.getClass();
        int ordinal = ((oed) this.d).ordinal();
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
            jqd.a((f36) this.c, rhaVar);
            k(rhaVar.g(i));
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

    public final void f(rha rhaVar, int i, long j) {
        rhaVar.getClass();
        c(rhaVar, i);
        e(j);
    }

    public final void g() {
        ((il1) ((w41) this.b).c).c("null");
    }

    public final void h(rha rhaVar, int i, w36 w36Var, Object obj) {
        rhaVar.getClass();
        w36Var.getClass();
        rhaVar.getClass();
        w36Var.getClass();
        c(rhaVar, i);
        if (w36Var.d().c()) {
            j(w36Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(w36Var, obj);
        }
    }

    public final void i(rha rhaVar, int i, w36 w36Var, Object obj) {
        rhaVar.getClass();
        w36Var.getClass();
        c(rhaVar, i);
        j(w36Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(w36 w36Var, Object obj) {
        String str;
        w36Var.getClass();
        lp3 lp3Var = ((f36) this.c).a;
        int ordinal = ((tk2) lp3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                baf e = w36Var.d().e();
                if (gy5.a(e, aob.b) || gy5.a(e, aob.e)) {
                    rha d = w36Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) lp3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof g36) {
                            str = ((g36) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = w36Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    w36Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new ks2();
            }
        }
        str = null;
        if (str != null) {
        }
        w36Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((w41) this.b).o(str);
    }

    public final void l(rha rhaVar) {
        rhaVar.getClass();
        oed oedVar = (oed) this.d;
        w41 w41Var = (w41) this.b;
        w41Var.b = false;
        w41Var.n(oedVar.b);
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
        uv7 uv7Var = (uv7) this.e;
        if (uv7Var != null) {
            uv7Var.n((dy2) this.b, uv7.N);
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

    public final boolean p(rha rhaVar) {
        return false;
    }

    public k40(w41 w41Var, f36 f36Var, oed oedVar, k40[] k40VarArr) {
        this.b = w41Var;
        this.c = f36Var;
        this.d = oedVar;
        this.e = k40VarArr;
        int ordinal = oedVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
