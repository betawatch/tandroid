// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
