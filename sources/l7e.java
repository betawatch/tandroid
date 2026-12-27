// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l7e implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7e b;
    public final /* synthetic */ bge c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ l7e(z7e z7eVar, bge bgeVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = z7eVar;
        this.c = bgeVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        bge bgeVar = this.c;
        z7e z7eVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    z7eVar.M(j, false);
                    q28.e().k(q28.Y4, 1, oo6.M0(bool.booleanValue() ? 2131743396 : 2131743395, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    bgeVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    z7eVar.M(j, false);
                    q28.e().k(q28.Y4, 1, oo6.M0(bool2.booleanValue() ? 2131743396 : 2131743395, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    bgeVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
