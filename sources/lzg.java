// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class lzg {
    public boolean a(d4 d4Var, y3 y3Var, y3 y3Var2) {
        synchronized (d4Var) {
            if (d4Var.b != y3Var) {
                return false;
            }
            d4Var.b = y3Var2;
            return true;
        }
    }

    public boolean b(d4 d4Var, Object obj, Object obj2) {
        synchronized (d4Var) {
            if (d4Var.a != obj) {
                return false;
            }
            d4Var.a = obj2;
            return true;
        }
    }

    public boolean c(d4 d4Var, c4 c4Var, c4 c4Var2) {
        synchronized (d4Var) {
            if (d4Var.c != c4Var) {
                return false;
            }
            d4Var.c = c4Var2;
            return true;
        }
    }

    public void d(c4 c4Var, c4 c4Var2) {
        c4Var.b = c4Var2;
    }

    public void e(c4 c4Var, Thread thread) {
        c4Var.a = thread;
    }
}
