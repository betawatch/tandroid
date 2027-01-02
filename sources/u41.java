// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class u41 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u41(String str, t41 t41Var) {
        super(r2.toString());
        StringBuilder l = b50.l(str, ", frames: ");
        l.append(t41Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u41(String str, t41 t41Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = b50.l(str, ", frames: ");
        l.append(t41Var.a());
    }
}
