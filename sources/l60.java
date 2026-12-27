// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l60 extends Exception {
    public final boolean a;
    public final bx4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l60(int i, int i2, int i3, int i4, bx4 bx4Var, boolean z, g30 g30Var) {
        super(r3.toString(), g30Var);
        StringBuilder p = rw2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        rw2.w(p, i3, ", ", i4, ") ");
        p.append(bx4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = bx4Var;
    }
}
