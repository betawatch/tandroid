// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class a51 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a51(String str, z41 z41Var) {
        super(r2.toString());
        StringBuilder m = o40.m(str, ", frames: ");
        m.append(z41Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a51(String str, z41 z41Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder m = o40.m(str, ", frames: ");
        m.append(z41Var.a());
    }
}
