// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class n60 extends Exception {
    public final boolean a;
    public final gx4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n60(int i, int i2, int i3, int i4, gx4 gx4Var, boolean z, i30 i30Var) {
        super(r3.toString(), i30Var);
        StringBuilder p = yw2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        yw2.w(p, i3, ", ", i4, ") ");
        p.append(gx4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = gx4Var;
    }
}
