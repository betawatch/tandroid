// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class uze implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i0f b;
    public final /* synthetic */ a8f c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ uze(i0f i0fVar, a8f a8fVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = i0fVar;
        this.c = a8fVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        a8f a8fVar = this.c;
        i0f i0fVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    i0fVar.M(j, false);
                    yv7.e().k(yv7.Y4, 1, ki6.M0(bool.booleanValue() ? 2131743396 : 2131743395, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    a8fVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    i0fVar.M(j, false);
                    yv7.e().k(yv7.Y4, 1, ki6.M0(bool2.booleanValue() ? 2131743396 : 2131743395, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    a8fVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
