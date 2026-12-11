// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l1c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1c b;

    public /* synthetic */ l1c(t1c t1cVar, byte b) {
        this.a = b;
        this.b = t1cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t1c t1cVar = this.b;
        switch (b) {
            case 0:
                t1cVar.b(false);
                break;
            case 1:
                t1cVar.c();
                break;
            default:
                t1cVar.b(false);
                break;
        }
    }
}
