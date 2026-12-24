// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tpc implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hqc b;
    public final /* synthetic */ hyc c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ tpc(hqc hqcVar, hyc hycVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = hqcVar;
        this.c = hycVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        hyc hycVar = this.c;
        hqc hqcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    hqcVar.L(j, false);
                    j38.e().k(j38.Y4, 1, xo6.M0(bool.booleanValue() ? 2131743393 : 2131743392, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    hycVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    hqcVar.L(j, false);
                    j38.e().k(j38.Y4, 1, xo6.M0(bool2.booleanValue() ? 2131743393 : 2131743392, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    hycVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
