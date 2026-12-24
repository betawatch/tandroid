// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class u6f {
    public static final void a(hvc hvcVar, op opVar, ea6 ea6Var) {
        AutoCloseable autoCloseable;
        opVar.getClass();
        ea6Var.getClass();
        ivc ivcVar = hvcVar.a;
        synchronized (ivcVar.a) {
            autoCloseable = (AutoCloseable) ivcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        j4a j4aVar = (j4a) autoCloseable;
        if (j4aVar == null || j4aVar.c) {
            return;
        }
        j4aVar.a(opVar, ea6Var);
        da6 da6Var = ((oa6) ea6Var).b;
        if (da6Var == da6.b || da6Var.compareTo(da6.d) >= 0) {
            opVar.g();
        } else {
            ea6Var.a(new se3(ea6Var, opVar, (byte) 1));
        }
    }
}
