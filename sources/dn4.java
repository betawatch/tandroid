// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
