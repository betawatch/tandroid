// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mac implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zac b;
    public final /* synthetic */ nic c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ mac(zac zacVar, nic nicVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = zacVar;
        this.c = nicVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        nic nicVar = this.c;
        zac zacVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    zacVar.K(j, false);
                    es7.e().k(es7.S4, 1, qf6.M0(bool.booleanValue() ? 2131743586 : 2131743585, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    nicVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    zacVar.K(j, false);
                    es7.e().k(es7.S4, 1, qf6.M0(bool2.booleanValue() ? 2131743586 : 2131743585, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    nicVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
