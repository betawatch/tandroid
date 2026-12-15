// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h89 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ qmc c;
    public final /* synthetic */ e d;

    public /* synthetic */ h89(String str, qmc qmcVar, e eVar) {
        this.b = str;
        this.c = qmcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        qmc qmcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                j89.p(eVar, 0, new h89(str, qmcVar, eVar));
                break;
            default:
                if (str == null) {
                    m41.b0(eVar).N(fi6.M0(2131745501, null), fi6.M0(2131751064, null)).j();
                    break;
                } else {
                    qmcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ h89(e eVar, String str, qmc qmcVar) {
        this.d = eVar;
        this.b = str;
        this.c = qmcVar;
    }
}
