// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q9c implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dac b;
    public final /* synthetic */ phc c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ q9c(dac dacVar, phc phcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = dacVar;
        this.c = phcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        phc phcVar = this.c;
        dac dacVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    dacVar.K(j, false);
                    nr7.e().k(nr7.S4, 1, ve6.M0(bool.booleanValue() ? 2131743594 : 2131743593, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    phcVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    dacVar.K(j, false);
                    nr7.e().k(nr7.S4, 1, ve6.M0(bool2.booleanValue() ? 2131743594 : 2131743593, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    phcVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
