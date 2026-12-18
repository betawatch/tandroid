// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ibc extends zaa implements Runnable {
    public final long f;

    public ibc(long j, v03 v03Var) {
        super(v03Var, v03Var.getContext());
        this.f = j;
    }

    @Override // b2, n76
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        g4f.b(this.d);
        i(new hbc("Timed out waiting for " + this.f + " ms", this));
    }
}
