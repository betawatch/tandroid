// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class j74 extends k74 {
    public final w0c c;

    public j74(long j, w0c w0cVar) {
        super(j);
        this.c = w0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // k74
    public final String toString() {
        return super.toString() + this.c;
    }
}
