// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
