// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dc4 extends ec4 {
    public final ndc c;

    public dc4(long j, ndc ndcVar) {
        super(j);
        this.c = ndcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // ec4
    public final String toString() {
        return super.toString() + this.c;
    }
}
