// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class r50 extends Exception {
    public final boolean a;
    public final qq4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r50(int i, int i2, int i3, int i4, qq4 qq4Var, boolean z, m20 m20Var) {
        super(r3.toString(), m20Var);
        StringBuilder p = os2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        os2.w(p, i3, ", ", i4, ") ");
        p.append(qq4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = qq4Var;
    }
}
