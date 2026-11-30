// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l8c implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y8c b;
    public final /* synthetic */ kgc c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ l8c(y8c y8cVar, kgc kgcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = y8cVar;
        this.c = kgcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        kgc kgcVar = this.c;
        y8c y8cVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    y8cVar.K(j, false);
                    lq7.e().k(lq7.S4, 1, xd6.M0(bool.booleanValue() ? 2131743594 : 2131743593, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    kgcVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    y8cVar.K(j, false);
                    lq7.e().k(lq7.S4, 1, xd6.M0(bool2.booleanValue() ? 2131743594 : 2131743593, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    kgcVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
