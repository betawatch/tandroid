// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class rgf {
    public static final void a(r4d r4dVar, pq pqVar, fg6 fg6Var) {
        AutoCloseable autoCloseable;
        pqVar.getClass();
        fg6Var.getClass();
        s4d s4dVar = r4dVar.a;
        synchronized (s4dVar.a) {
            autoCloseable = (AutoCloseable) s4dVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        sba sbaVar = (sba) autoCloseable;
        if (sbaVar == null || sbaVar.c) {
            return;
        }
        sbaVar.a(pqVar, fg6Var);
        eg6 eg6Var = ((pg6) fg6Var).b;
        if (eg6Var == eg6.b || eg6Var.compareTo(eg6.d) >= 0) {
            pqVar.g();
        } else {
            fg6Var.a(new vh3(fg6Var, pqVar, (byte) 1));
        }
    }
}
