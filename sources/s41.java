// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class s41 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s41(String str, r41 r41Var) {
        super(r2.toString());
        StringBuilder l = z00.l(str, ", frames: ");
        l.append(r41Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s41(String str, r41 r41Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = z00.l(str, ", frames: ");
        l.append(r41Var.a());
    }
}
