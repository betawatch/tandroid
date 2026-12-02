// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t9c implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gac b;
    public final /* synthetic */ shc c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ t9c(gac gacVar, shc shcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = gacVar;
        this.c = shcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        shc shcVar = this.c;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    gacVar.K(j, false);
                    or7.e().k(or7.S4, 1, ue6.M0(bool.booleanValue() ? 2131743589 : 2131743588, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    shcVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    gacVar.K(j, false);
                    or7.e().k(or7.S4, 1, ue6.M0(bool2.booleanValue() ? 2131743589 : 2131743588, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    shcVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
