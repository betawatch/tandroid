// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class kbf implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ecf b;
    public final /* synthetic */ vjf c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ kbf(ecf ecfVar, vjf vjfVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = ecfVar;
        this.c = vjfVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        vjf vjfVar = this.c;
        ecf ecfVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    ecfVar.U(j, false);
                    ws7.e().k(ws7.Y4, 1, rf6.M0(bool.booleanValue() ? 2131743360 : 2131743359, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    vjfVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    ecfVar.U(j, false);
                    ws7.e().k(ws7.Y4, 1, rf6.M0(bool2.booleanValue() ? 2131743360 : 2131743359, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    vjfVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
