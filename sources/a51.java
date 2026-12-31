// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class a51 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a51(String str, z41 z41Var) {
        super(r2.toString());
        StringBuilder l = c50.l(str, ", frames: ");
        l.append(z41Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a51(String str, z41 z41Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = c50.l(str, ", frames: ");
        l.append(z41Var.a());
    }
}
