// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class v31 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v31(String str, u31 u31Var) {
        super(r2.toString());
        StringBuilder l = b00.l(str, ", frames: ");
        l.append(u31Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v31(String str, u31 u31Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = b00.l(str, ", frames: ");
        l.append(u31Var.a());
    }
}
