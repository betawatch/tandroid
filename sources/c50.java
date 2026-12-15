// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class c50 extends Exception {
    public final boolean a;
    public final hs4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c50(int i, int i2, int i3, int i4, hs4 hs4Var, boolean z, x10 x10Var) {
        super(r3.toString(), x10Var);
        StringBuilder n = zu2.n("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        zu2.v(n, i3, ", ", i4, ") ");
        n.append(hs4Var);
        n.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = hs4Var;
    }
}
