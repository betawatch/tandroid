// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
