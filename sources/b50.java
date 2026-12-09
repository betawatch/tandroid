// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b50 extends Exception {
    public final boolean a;
    public final ur4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b50(int i, int i2, int i3, int i4, ur4 ur4Var, boolean z, y10 y10Var) {
        super(r3.toString(), y10Var);
        StringBuilder o = lu2.o("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        lu2.v(o, i3, ", ", i4, ") ");
        o.append(ur4Var);
        o.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = ur4Var;
    }
}
