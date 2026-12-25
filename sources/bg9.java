// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ cxc c;
    public final /* synthetic */ e d;

    public /* synthetic */ bg9(String str, cxc cxcVar, e eVar) {
        this.b = str;
        this.c = cxcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        cxc cxcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                dg9.p(eVar, 0, new bg9(str, cxcVar, eVar));
                break;
            default:
                if (str == null) {
                    b61.b0(eVar).N(uo6.M0(2131745423, null), uo6.M0(2131751028, null)).j();
                    break;
                } else {
                    cxcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ bg9(e eVar, String str, cxc cxcVar) {
        this.d = eVar;
        this.b = str;
        this.c = cxcVar;
    }
}
