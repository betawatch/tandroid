// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b50 extends Exception {
    public final boolean a;
    public final sr4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b50(int i, int i2, int i3, int i4, sr4 sr4Var, boolean z, x10 x10Var) {
        super(r3.toString(), x10Var);
        StringBuilder o = ku2.o("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        ku2.v(o, i3, ", ", i4, ") ");
        o.append(sr4Var);
        o.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = sr4Var;
    }
}
