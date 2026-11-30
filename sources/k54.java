// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class k54 extends l54 {
    public final dvb c;

    public k54(long j, dvb dvbVar) {
        super(j);
        this.c = dvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // l54
    public final String toString() {
        return super.toString() + this.c;
    }
}
