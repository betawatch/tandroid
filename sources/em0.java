// default package

import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class em0 extends ime {
    public Executor b;
    public kzf c;
    public am0 d;
    public zl0 e;
    public n70 f;
    public rl2 g;
    public dm0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public xw7 p;
    public xw7 q;
    public xw7 r;
    public xw7 s;
    public xw7 t;
    public xw7 v;
    public xw7 x;
    public xw7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(xw7 xw7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            xw7Var.i(obj);
        } else {
            xw7Var.g(obj);
        }
    }

    public final int c() {
        am0 am0Var = this.d;
        if (am0Var != null) {
            return nyf.a(am0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        xw7 xw7Var = this.x;
        if (xw7Var == null) {
            xw7Var = new xw7();
            this.x = xw7Var;
        }
        f(xw7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        xw7 xw7Var = this.t;
        if (xw7Var == null) {
            xw7Var = new xw7();
            this.t = xw7Var;
        }
        f(xw7Var, Boolean.valueOf(z));
    }
}
