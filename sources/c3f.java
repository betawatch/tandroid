// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class c3f implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3f b;
    public final /* synthetic */ rbf c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ c3f(x3f x3fVar, rbf rbfVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = x3fVar;
        this.c = rbfVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        rbf rbfVar = this.c;
        x3f x3fVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    x3fVar.U(j, false);
                    ex7.e().k(ex7.Y4, 1, fj6.M0(bool.booleanValue() ? 2131743362 : 2131743361, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    rbfVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    x3fVar.U(j, false);
                    ex7.e().k(ex7.Y4, 1, fj6.M0(bool2.booleanValue() ? 2131743362 : 2131743361, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    rbfVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
