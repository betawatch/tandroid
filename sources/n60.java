// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n60 extends Exception {
    public final boolean a;
    public final ix4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n60(int i, int i2, int i3, int i4, ix4 ix4Var, boolean z, i30 i30Var) {
        super(r3.toString(), i30Var);
        StringBuilder p = ax2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        ax2.w(p, i3, ", ", i4, ") ");
        p.append(ix4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = ix4Var;
    }
}
