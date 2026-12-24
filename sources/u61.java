// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class u61 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u61(String str, t61 t61Var) {
        super(r2.toString());
        StringBuilder l = y50.l(str, ", frames: ");
        l.append(t61Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u61(String str, t61 t61Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = y50.l(str, ", frames: ");
        l.append(t61Var.a());
    }
}
