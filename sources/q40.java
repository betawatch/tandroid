// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class q40 extends Exception {
    public final boolean a;
    public final dr4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q40(int i, int i2, int i3, int i4, dr4 dr4Var, boolean z, n10 n10Var) {
        super(r3.toString(), n10Var);
        StringBuilder p = wt2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        wt2.w(p, i3, ", ", i4, ") ");
        p.append(dr4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = dr4Var;
    }
}
