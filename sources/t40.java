// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t40 extends Exception {
    public final boolean a;
    public final np4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t40(int i, int i2, int i3, int i4, np4 np4Var, boolean z, p10 p10Var) {
        super(r3.toString(), p10Var);
        StringBuilder p = ht2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        ht2.w(p, i3, ", ", i4, ") ");
        p.append(np4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = np4Var;
    }
}
