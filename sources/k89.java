// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k89 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ xmc c;
    public final /* synthetic */ e d;

    public /* synthetic */ k89(String str, xmc xmcVar, e eVar) {
        this.b = str;
        this.c = xmcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        xmc xmcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                m89.p(eVar, 0, new k89(str, xmcVar, eVar));
                break;
            default:
                if (str == null) {
                    m41.b0(eVar).N(hi6.M0(2131745501, null), hi6.M0(2131751064, null)).j();
                    break;
                } else {
                    xmcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ k89(e eVar, String str, xmc xmcVar) {
        this.d = eVar;
        this.b = str;
        this.c = xmcVar;
    }
}
