// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class r40 extends Exception {
    public final boolean a;
    public final mr4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r40(int i, int i2, int i3, int i4, mr4 mr4Var, boolean z, o10 o10Var) {
        super(r3.toString(), o10Var);
        StringBuilder o = zt2.o("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        zt2.v(o, i3, ", ", i4, ") ");
        o.append(mr4Var);
        o.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = mr4Var;
    }
}
