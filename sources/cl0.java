// default package

import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class cl0 extends jqf {
    public Executor b;
    public b3h c;
    public yk0 d;
    public xk0 e;
    public r60 f;
    public yg2 g;
    public bl0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public sk7 p;
    public sk7 q;
    public sk7 r;
    public sk7 s;
    public sk7 t;
    public sk7 v;
    public sk7 x;
    public sk7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(sk7 sk7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            sk7Var.i(obj);
        } else {
            sk7Var.g(obj);
        }
    }

    public final int c() {
        yk0 yk0Var = this.d;
        if (yk0Var != null) {
            return t1h.a(yk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        sk7 sk7Var = this.x;
        if (sk7Var == null) {
            sk7Var = new sk7();
            this.x = sk7Var;
        }
        f(sk7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        sk7 sk7Var = this.t;
        if (sk7Var == null) {
            sk7Var = new sk7();
            this.t = sk7Var;
        }
        f(sk7Var, Boolean.valueOf(z));
    }
}
