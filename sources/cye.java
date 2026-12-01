// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class cye {
    public static final void a(umc umcVar, no noVar, c66 c66Var) {
        AutoCloseable autoCloseable;
        noVar.getClass();
        c66Var.getClass();
        vmc vmcVar = umcVar.a;
        synchronized (vmcVar.a) {
            autoCloseable = (AutoCloseable) vmcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        jy9 jy9Var = (jy9) autoCloseable;
        if (jy9Var == null || jy9Var.c) {
            return;
        }
        jy9Var.a(noVar, c66Var);
        b66 b66Var = ((m66) c66Var).b;
        if (b66Var == b66.b || b66Var.compareTo(b66.d) >= 0) {
            noVar.g();
        } else {
            c66Var.a(new hd3(c66Var, noVar, (byte) 1));
        }
    }
}
