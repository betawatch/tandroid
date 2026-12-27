// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class evd extends gba implements Runnable {
    public final long f;

    public evd(long j, o13 o13Var) {
        super(o13Var, o13Var.getContext());
        this.f = j;
    }

    @Override // b2, l86
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        qog.b(this.d);
        i(new dvd("Timed out waiting for " + this.f + " ms", this));
    }
}
