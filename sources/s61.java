// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class s61 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s61(String str, r61 r61Var) {
        super(r2.toString());
        StringBuilder l = y50.l(str, ", frames: ");
        l.append(r61Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s61(String str, r61 r61Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = y50.l(str, ", frames: ");
        l.append(r61Var.a());
    }
}
