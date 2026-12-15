// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class c50 extends Exception {
    public final boolean a;
    public final fs4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c50(int i, int i2, int i3, int i4, fs4 fs4Var, boolean z, x10 x10Var) {
        super(r3.toString(), x10Var);
        StringBuilder n = zu2.n("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        zu2.v(n, i3, ", ", i4, ") ");
        n.append(fs4Var);
        n.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = fs4Var;
    }
}
