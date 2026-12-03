// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
