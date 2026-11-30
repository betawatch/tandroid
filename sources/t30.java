// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t30 extends Exception {
    public final boolean a;
    public final ip4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t30(int i, int i2, int i3, int i4, ip4 ip4Var, boolean z, p00 p00Var) {
        super(r3.toString(), p00Var);
        StringBuilder p = ks2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        ks2.w(p, i3, ", ", i4, ") ");
        p.append(ip4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = ip4Var;
    }
}
