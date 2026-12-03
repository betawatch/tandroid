// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class t41 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t41(String str, s41 s41Var) {
        super(r2.toString());
        StringBuilder l = a10.l(str, ", frames: ");
        l.append(s41Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t41(String str, s41 s41Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = a10.l(str, ", frames: ");
        l.append(s41Var.a());
    }
}
