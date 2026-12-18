// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class u51 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u51(String str, t51 t51Var) {
        super(r2.toString());
        StringBuilder l = y40.l(str, ", frames: ");
        l.append(t51Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u51(String str, t51 t51Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = y40.l(str, ", frames: ");
        l.append(t51Var.a());
    }
}
