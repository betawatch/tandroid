// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class c0h {
    public static final void a(xne xneVar, nq nqVar, xf6 xf6Var) {
        AutoCloseable autoCloseable;
        nqVar.getClass();
        xf6Var.getClass();
        yne yneVar = xneVar.a;
        synchronized (yneVar.a) {
            autoCloseable = (AutoCloseable) yneVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        kba kbaVar = (kba) autoCloseable;
        if (kbaVar == null || kbaVar.c) {
            return;
        }
        kbaVar.a(nqVar, xf6Var);
        wf6 wf6Var = ((hg6) xf6Var).b;
        if (wf6Var == wf6.b || wf6Var.compareTo(wf6.d) >= 0) {
            nqVar.g();
        } else {
            xf6Var.a(new nh3(xf6Var, nqVar, (byte) 1));
        }
    }
}
