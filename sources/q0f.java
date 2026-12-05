// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class q0f {
    public static final void a(epc epcVar, bp bpVar, h76 h76Var) {
        AutoCloseable autoCloseable;
        bpVar.getClass();
        h76Var.getClass();
        fpc fpcVar = epcVar.a;
        synchronized (fpcVar.a) {
            autoCloseable = (AutoCloseable) fpcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        g0a g0aVar = (g0a) autoCloseable;
        if (g0aVar == null || g0aVar.c) {
            return;
        }
        g0aVar.a(bpVar, h76Var);
        g76 g76Var = ((r76) h76Var).b;
        if (g76Var == g76.b || g76Var.compareTo(g76.d) >= 0) {
            bpVar.g();
        } else {
            h76Var.a(new ae3(h76Var, bpVar, (byte) 1));
        }
    }
}
