// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
