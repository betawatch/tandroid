// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class oyg {
    public static final void a(ime imeVar, nq nqVar, vf6 vf6Var) {
        AutoCloseable autoCloseable;
        nqVar.getClass();
        vf6Var.getClass();
        jme jmeVar = imeVar.a;
        synchronized (jmeVar.a) {
            autoCloseable = (AutoCloseable) jmeVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        laa laaVar = (laa) autoCloseable;
        if (laaVar == null || laaVar.c) {
            return;
        }
        laaVar.a(nqVar, vf6Var);
        uf6 uf6Var = ((fg6) vf6Var).b;
        if (uf6Var == uf6.b || uf6Var.compareTo(uf6.d) >= 0) {
            nqVar.g();
        } else {
            vf6Var.a(new mh3(vf6Var, nqVar, (byte) 1));
        }
    }
}
