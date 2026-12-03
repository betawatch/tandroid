// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lac implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yac b;
    public final /* synthetic */ mic c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ lac(yac yacVar, mic micVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = yacVar;
        this.c = micVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        mic micVar = this.c;
        yac yacVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    yacVar.K(j, false);
                    ds7.e().k(ds7.S4, 1, of6.M0(bool.booleanValue() ? 2131743588 : 2131743587, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    micVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    yacVar.K(j, false);
                    ds7.e().k(ds7.S4, 1, of6.M0(bool2.booleanValue() ? 2131743588 : 2131743587, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    micVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
