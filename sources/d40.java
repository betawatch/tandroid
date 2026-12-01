// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class d40 extends Exception {
    public final boolean a;
    public final kq4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d40(int i, int i2, int i3, int i4, kq4 kq4Var, boolean z, a10 a10Var) {
        super(r3.toString(), a10Var);
        StringBuilder o = et2.o("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        et2.v(o, i3, ", ", i4, ") ");
        o.append(kq4Var);
        o.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = kq4Var;
    }
}
