// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class c50 extends Exception {
    public final boolean a;
    public final is4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c50(int i, int i2, int i3, int i4, is4 is4Var, boolean z, x10 x10Var) {
        super(r3.toString(), x10Var);
        StringBuilder n = xu2.n("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        xu2.v(n, i3, ", ", i4, ") ");
        n.append(is4Var);
        n.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = is4Var;
    }
}
