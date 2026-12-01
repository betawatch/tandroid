// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class i64 extends j64 {
    public final qxb c;

    public i64(long j, qxb qxbVar) {
        super(j);
        this.c = qxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // j64
    public final String toString() {
        return super.toString() + this.c;
    }
}
