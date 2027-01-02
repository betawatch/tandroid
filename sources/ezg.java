// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ezg {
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
