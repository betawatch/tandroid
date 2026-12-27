// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class n61 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n61(String str, m61 m61Var) {
        super(r2.toString());
        StringBuilder l = w50.l(str, ", frames: ");
        l.append(m61Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n61(String str, m61 m61Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = w50.l(str, ", frames: ");
        l.append(m61Var.a());
    }
}
