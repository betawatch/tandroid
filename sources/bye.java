// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class bye {
    public static final void a(qmc qmcVar, no noVar, d66 d66Var) {
        AutoCloseable autoCloseable;
        noVar.getClass();
        d66Var.getClass();
        rmc rmcVar = qmcVar.a;
        synchronized (rmcVar.a) {
            autoCloseable = (AutoCloseable) rmcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        iy9 iy9Var = (iy9) autoCloseable;
        if (iy9Var == null || iy9Var.c) {
            return;
        }
        iy9Var.a(noVar, d66Var);
        c66 c66Var = ((n66) d66Var).b;
        if (c66Var == c66.b || c66Var.compareTo(c66.d) >= 0) {
            noVar.g();
        } else {
            d66Var.a(new hd3(d66Var, noVar, (byte) 1));
        }
    }
}
