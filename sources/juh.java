// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class juh {
    public static final void a(hif hifVar, aq aqVar, z96 z96Var) {
        AutoCloseable autoCloseable;
        aqVar.getClass();
        z96Var.getClass();
        iif iifVar = hifVar.a;
        synchronized (iifVar.a) {
            autoCloseable = (AutoCloseable) iifVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        p3a p3aVar = (p3a) autoCloseable;
        if (p3aVar == null || p3aVar.c) {
            return;
        }
        p3aVar.a(aqVar, z96Var);
        y96 y96Var = ((ja6) z96Var).b;
        if (y96Var == y96.b || y96Var.compareTo(y96.d) >= 0) {
            aqVar.g();
        } else {
            z96Var.a(new te3(z96Var, aqVar, (byte) 1));
        }
    }
}
