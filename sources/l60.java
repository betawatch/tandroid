// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l60 extends Exception {
    public final boolean a;
    public final cx4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l60(int i, int i2, int i3, int i4, cx4 cx4Var, boolean z, g30 g30Var) {
        super(r3.toString(), g30Var);
        StringBuilder p = sw2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        sw2.w(p, i3, ", ", i4, ") ");
        p.append(cx4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = cx4Var;
    }
}
