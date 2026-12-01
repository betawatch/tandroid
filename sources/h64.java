// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
