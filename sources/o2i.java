// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class o2i {
    public static final void a(jqf jqfVar, cq cqVar, j46 j46Var) {
        AutoCloseable autoCloseable;
        cqVar.getClass();
        j46Var.getClass();
        kqf kqfVar = jqfVar.a;
        synchronized (kqfVar.a) {
            autoCloseable = (AutoCloseable) kqfVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        jt9 jt9Var = (jt9) autoCloseable;
        if (jt9Var == null || jt9Var.c) {
            return;
        }
        jt9Var.a(cqVar, j46Var);
        i46 i46Var = ((t46) j46Var).b;
        if (i46Var == i46.b || i46Var.compareTo(i46.d) >= 0) {
            cqVar.g();
        } else {
            j46Var.a(new yb3(j46Var, cqVar, (byte) 1));
        }
    }
}
