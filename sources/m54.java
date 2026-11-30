// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class m54 extends n54 {
    public final kwb c;

    public m54(long j, kwb kwbVar) {
        super(j);
        this.c = kwbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // n54
    public final String toString() {
        return super.toString() + this.c;
    }
}
