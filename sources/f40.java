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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public f40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = w00.f;
                break;
            default:
                this.d = h40.a;
                this.a = true;
                this.g = k40.H;
                this.b = context;
                break;
        }
    }

    public static void n(c64 c64Var) {
        f40 f40Var = new f40();
        f40Var.b = new px2(f40Var, (byte) 0);
        f40Var.d = c64Var;
        int i = uic.t0;
        f40Var.g = new ge2(f40Var, (byte) 17);
        f40Var.f = nx2.r(i);
        f40Var.e = yt7.f(i);
        f40Var.c = new Handler(Looper.myLooper());
        if (f40Var.o(false)) {
            return;
        }
        ((yt7) f40Var.e).a((px2) f40Var.b, yt7.N);
        ((Handler) f40Var.c).postDelayed((ge2) f40Var.g, 1000L);
    }

    public final f40 a(tfa tfaVar) {
        f40 f40Var;
        f40[] f40VarArr = (f40[]) this.e;
        tfaVar.getClass();
        b16 b16Var = (b16) this.c;
        xbd b = zbf.b(b16Var, tfaVar);
        char c = b.a;
        r41 r41Var = (r41) this.b;
        r41Var.m(c);
        r41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = tfaVar.a();
            }
            r41Var.k();
            r41Var.n(str);
            r41Var.m(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((xbd) this.d) == b ? this : (f40VarArr == null || (f40Var = f40VarArr[b.ordinal()]) == null) ? new f40(r41Var, b16Var, b, f40VarArr) : f40Var;
    }

    public final nc3 b() {
        Context context = (Context) this.b;
        u4f.p(!this.a);
        this.a = true;
        if (((f27) this.d) == null) {
            this.d = new f27(new s30[0]);
        }
        p50 p50Var = (p50) this.f;
        jc3 jc3Var = (jc3) this.g;
        if (p50Var == null) {
            if (jc3Var == null) {
                this.g = new jc3(context);
            }
            if (((ol7) this.e) == null) {
                this.e = ol7.b;
            }
            z6d z6dVar = new z6d(context);
            w00 w00Var = context != null ? null : (w00) this.c;
            Context context2 = (Context) z6dVar.b;
            if (context2 == null) {
                z6dVar.e = w00Var;
            }
            jc3 jc3Var2 = (jc3) this.g;
            z6dVar.c = jc3Var2;
            z6dVar.d = (ol7) this.e;
            if (jc3Var2 == null) {
                z6dVar.c = new jc3(context2);
            }
            this.f = new p50(z6dVar);
        } else {
            u4f.p(jc3Var == null);
            u4f.p(((ol7) this.e) == null);
        }
        return new nc3(this);
    }

    public final void c(tfa tfaVar, int i) {
        r41 r41Var = (r41) this.b;
        tfaVar.getClass();
        int ordinal = ((xbd) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!r41Var.b) {
                r41Var.m(',');
            }
            r41Var.k();
            return;
        }
        if (ordinal == 2) {
            if (r41Var.b) {
                this.a = true;
                r41Var.k();
                return;
            }
            if (i % 2 == 0) {
                r41Var.m(',');
                r41Var.k();
            } else {
                r41Var.m(':');
                r41Var.o();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!r41Var.b) {
                r41Var.m(',');
            }
            r41Var.k();
            rnd.a((b16) this.c, tfaVar);
            k(tfaVar.g(i));
            r41Var.m(':');
            r41Var.o();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            r41Var.m(',');
            r41Var.o();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((dl1) ((r41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((dl1) ((r41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(tfa tfaVar, int i, long j) {
        tfaVar.getClass();
        c(tfaVar, i);
        e(j);
    }

    public final void g() {
        ((dl1) ((r41) this.b).c).c("null");
    }

    public final void h(tfa tfaVar, int i, s16 s16Var, Object obj) {
        tfaVar.getClass();
        s16Var.getClass();
        tfaVar.getClass();
        s16Var.getClass();
        c(tfaVar, i);
        if (s16Var.d().c()) {
            j(s16Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(s16Var, obj);
        }
    }

    public final void i(tfa tfaVar, int i, s16 s16Var, Object obj) {
        tfaVar.getClass();
        s16Var.getClass();
        c(tfaVar, i);
        j(s16Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(s16 s16Var, Object obj) {
        String str;
        s16Var.getClass();
        uo3 uo3Var = ((b16) this.c).a;
        int ordinal = ((dk2) uo3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                g7f e = s16Var.d().e();
                if (dw5.a(e, llb.b) || dw5.a(e, llb.e)) {
                    tfa d = s16Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) uo3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof c16) {
                            str = ((c16) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = s16Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    s16Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new ur2();
            }
        }
        str = null;
        if (str != null) {
        }
        s16Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((r41) this.b).n(str);
    }

    public final void l(tfa tfaVar) {
        tfaVar.getClass();
        xbd xbdVar = (xbd) this.d;
        r41 r41Var = (r41) this.b;
        r41Var.b = false;
        r41Var.m(xbdVar.b);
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
        if (!((nx2) this.f).h && !z) {
            return false;
        }
        yt7 yt7Var = (yt7) this.e;
        if (yt7Var != null) {
            yt7Var.n((px2) this.b, yt7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((ge2) this.g);
        }
        this.a = true;
        c64 c64Var = (c64) this.d;
        LaunchActivity launchActivity = (LaunchActivity) c64Var.b;
        Intent intent = (Intent) c64Var.c;
        String str = LaunchActivity.C1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(tfa tfaVar) {
        return false;
    }

    public f40(r41 r41Var, b16 b16Var, xbd xbdVar, f40[] f40VarArr) {
        this.b = r41Var;
        this.c = b16Var;
        this.d = xbdVar;
        this.e = f40VarArr;
        int ordinal = xbdVar.ordinal();
        if (f40VarArr != null) {
            f40 f40Var = f40VarArr[ordinal];
            if (f40Var == null && f40Var == this) {
                return;
            }
            f40VarArr[ordinal] = this;
        }
    }
}
