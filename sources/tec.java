// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class tec implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hfc b;
    public final /* synthetic */ umc c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ tec(hfc hfcVar, umc umcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = hfcVar;
        this.c = umcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        umc umcVar = this.c;
        hfc hfcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    hfcVar.L(j, false);
                    rv7.e().k(rv7.U4, 1, hi6.M0(bool.booleanValue() ? 2131743505 : 2131743504, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    umcVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    hfcVar.L(j, false);
                    rv7.e().k(rv7.U4, 1, hi6.M0(bool2.booleanValue() ? 2131743505 : 2131743504, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    umcVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
