// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n89 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ cnc c;
    public final /* synthetic */ e d;

    public /* synthetic */ n89(String str, cnc cncVar, e eVar) {
        this.b = str;
        this.c = cncVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        cnc cncVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                p89.p(eVar, 0, new n89(str, cncVar, eVar));
                break;
            default:
                if (str == null) {
                    m41.b0(eVar).N(ki6.M0(2131745501, null), ki6.M0(2131751064, null)).j();
                    break;
                } else {
                    cncVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ n89(e eVar, String str, cnc cncVar) {
        this.d = eVar;
        this.b = str;
        this.c = cncVar;
    }
}
