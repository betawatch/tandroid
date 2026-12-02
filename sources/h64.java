// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class h64 extends i64 {
    public final sxb c;

    public h64(long j, sxb sxbVar) {
        super(j);
        this.c = sxbVar;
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
