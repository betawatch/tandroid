// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class q40 extends Exception {
    public final boolean a;
    public final cr4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q40(int i, int i2, int i3, int i4, cr4 cr4Var, boolean z, n10 n10Var) {
        super(r3.toString(), n10Var);
        StringBuilder p = wt2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        wt2.w(p, i3, ", ", i4, ") ");
        p.append(cr4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = cr4Var;
    }
}
