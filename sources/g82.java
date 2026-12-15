// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g82 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnc b;

    public /* synthetic */ g82(cnc cncVar, byte b) {
        this.a = b;
        this.b = cncVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(new bq8((String) obj));
                break;
            case 1:
                b6d b6dVar = (b6d) obj;
                if (b6dVar != null) {
                    cncVar.a(b6dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                ib5.m("disconnect session", str);
                cncVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                cncVar.a(Boolean.valueOf(z));
                break;
            case 4:
                cncVar.a((TL_stars.StarGift) obj);
                break;
            default:
                cncVar.a((Boolean) obj);
                break;
        }
    }
}
