// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class r40 extends Exception {
    public final boolean a;
    public final er4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r40(int i, int i2, int i3, int i4, er4 er4Var, boolean z, o10 o10Var) {
        super(r3.toString(), o10Var);
        StringBuilder o = zt2.o("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        zt2.w(o, i3, ", ", i4, ") ");
        o.append(er4Var);
        o.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = er4Var;
    }
}
