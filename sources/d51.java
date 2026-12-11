// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class d51 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d51(String str, c51 c51Var) {
        super(r2.toString());
        StringBuilder l = j10.l(str, ", frames: ");
        l.append(c51Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d51(String str, c51 c51Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = j10.l(str, ", frames: ");
        l.append(c51Var.a());
    }
}
