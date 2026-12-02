// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dbb b;

    public /* synthetic */ bbb(dbb dbbVar, byte b) {
        this.a = b;
        this.b = dbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dbb dbbVar = this.b;
        switch (b) {
            case 0:
                dbbVar.e();
                break;
            default:
                dbbVar.b();
                break;
        }
    }
}
