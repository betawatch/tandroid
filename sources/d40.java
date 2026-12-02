// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class d40 extends Exception {
    public final boolean a;
    public final jq4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d40(int i, int i2, int i3, int i4, jq4 jq4Var, boolean z, a10 a10Var) {
        super(r3.toString(), a10Var);
        StringBuilder o = et2.o("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        et2.v(o, i3, ", ", i4, ") ");
        o.append(jq4Var);
        o.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = jq4Var;
    }
}
