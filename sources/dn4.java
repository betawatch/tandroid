// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dtb b;

    public /* synthetic */ dn4(dtb dtbVar, byte b) {
        this.a = b;
        this.b = dtbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dtb dtbVar = this.b;
        switch (b) {
            case 0:
                or7.e().k(or7.w4, dtbVar, Boolean.TRUE, null, -1);
                break;
            default:
                dtbVar.r();
                break;
        }
    }
}
