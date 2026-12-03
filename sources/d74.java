// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class d74 extends e74 {
    public final kyb c;

    public d74(long j, kyb kybVar) {
        super(j);
        this.c = kybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // e74
    public final String toString() {
        return super.toString() + this.c;
    }
}
