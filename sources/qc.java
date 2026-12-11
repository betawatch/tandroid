// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc b;

    public /* synthetic */ qc(rc rcVar, byte b) {
        this.a = b;
        this.b = rcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rc rcVar = this.b;
        switch (b) {
            case 0:
                rcVar.invalidateSelf();
                break;
            case 1:
            default:
                rcVar.a();
                break;
        }
    }
}
