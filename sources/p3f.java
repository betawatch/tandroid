// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class p3f {
    public static final void a(yrc yrcVar, op opVar, q96 q96Var) {
        AutoCloseable autoCloseable;
        opVar.getClass();
        q96Var.getClass();
        zrc zrcVar = yrcVar.a;
        synchronized (zrcVar.a) {
            autoCloseable = (AutoCloseable) zrcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        n2a n2aVar = (n2a) autoCloseable;
        if (n2aVar == null || n2aVar.c) {
            return;
        }
        n2aVar.a(opVar, q96Var);
        p96 p96Var = ((aa6) q96Var).b;
        if (p96Var == p96.b || p96Var.compareTo(p96.d) >= 0) {
            opVar.g();
        } else {
            q96Var.a(new xe3(q96Var, opVar, (byte) 1));
        }
    }
}
