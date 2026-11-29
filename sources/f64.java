// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f64 extends g64 {
    public final pvb c;

    public f64(long j, pvb pvbVar) {
        super(j);
        this.c = pvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // g64
    public final String toString() {
        return super.toString() + this.c;
    }
}
