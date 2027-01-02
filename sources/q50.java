// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q50 extends Exception {
    public final boolean a;
    public final wo4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q50(int i, int i2, int i3, int i4, wo4 wo4Var, boolean z, l20 l20Var) {
        super(r3.toString(), l20Var);
        StringBuilder p = sr2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        sr2.v(p, i3, ", ", i4, ") ");
        p.append(wo4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = wo4Var;
    }
}
