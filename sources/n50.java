// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class n50 extends Exception {
    public final boolean a;
    public final ew4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n50(int i, int i2, int i3, int i4, ew4 ew4Var, boolean z, h20 h20Var) {
        super(r3.toString(), h20Var);
        StringBuilder p = xv2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        xv2.w(p, i3, ", ", i4, ") ");
        p.append(ew4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = ew4Var;
    }
}
