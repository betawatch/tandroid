// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h64 extends i64 {
    public final rze c;

    public h64(long j, rze rzeVar) {
        super(j);
        this.c = rzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // i64
    public final String toString() {
        return super.toString() + this.c;
    }
}
