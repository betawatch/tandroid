// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class o61 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o61(String str, n61 n61Var) {
        super(r2.toString());
        StringBuilder l = w50.l(str, ", frames: ");
        l.append(n61Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o61(String str, n61 n61Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = w50.l(str, ", frames: ");
        l.append(n61Var.a());
    }
}
