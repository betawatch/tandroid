// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ kyc c;
    public final /* synthetic */ e d;

    public /* synthetic */ ch9(String str, kyc kycVar, e eVar) {
        this.b = str;
        this.c = kycVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        kyc kycVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                eh9.p(eVar, 0, new ch9(str, kycVar, eVar));
                break;
            default:
                if (str == null) {
                    d61.b0(eVar).N(xo6.M0(2131745420, null), xo6.M0(2131751028, null)).j();
                    break;
                } else {
                    kycVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ ch9(e eVar, String str, kyc kycVar) {
        this.d = eVar;
        this.b = str;
        this.c = kycVar;
    }
}
