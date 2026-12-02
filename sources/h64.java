// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
