// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class t30 extends Exception {
    public final boolean a;
    public final np4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t30(int i, int i2, int i3, int i4, np4 np4Var, boolean z, p00 p00Var) {
        super(r3.toString(), p00Var);
        StringBuilder o = ls2.o("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        ls2.v(o, i3, ", ", i4, ") ");
        o.append(np4Var);
        o.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = np4Var;
    }
}
