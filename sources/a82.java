// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a82 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;

    public /* synthetic */ a82(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(new rn8((String) obj));
                break;
            case 1:
                c3d c3dVar = (c3d) obj;
                if (c3dVar != null) {
                    fkcVar.a(c3dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                b95.m("disconnect session", str);
                fkcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                fkcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                fkcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                fkcVar.a((Boolean) obj);
                break;
        }
    }
}
