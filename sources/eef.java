// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class eef {
    public static final void a(h2d h2dVar, pp ppVar, we6 we6Var) {
        AutoCloseable autoCloseable;
        ppVar.getClass();
        we6Var.getClass();
        i2d i2dVar = h2dVar.a;
        synchronized (i2dVar.a) {
            autoCloseable = (AutoCloseable) i2dVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        eaa eaaVar = (eaa) autoCloseable;
        if (eaaVar == null || eaaVar.c) {
            return;
        }
        eaaVar.a(ppVar, we6Var);
        ve6 ve6Var = ((gf6) we6Var).b;
        if (ve6Var == ve6.b || ve6Var.compareTo(ve6.d) >= 0) {
            ppVar.g();
        } else {
            we6Var.a(new rg3(we6Var, ppVar, (byte) 1));
        }
    }
}
