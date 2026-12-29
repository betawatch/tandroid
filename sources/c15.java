// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c15 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubf b;

    public /* synthetic */ c15(ubf ubfVar, byte b) {
        this.a = b;
        this.b = ubfVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                if (stargiftupgradeattributes == null) {
                    ubfVar.a(null);
                    break;
                } else {
                    ubfVar.a(stargiftupgradeattributes.attributes);
                    break;
                }
            case 1:
                int i = LocalTranslate.a;
                ubfVar.a((String) obj);
                break;
            default:
                ved vedVar = (ved) obj;
                if (!(vedVar instanceof wed)) {
                    ubfVar.a(new ArrayList());
                    break;
                } else {
                    ubfVar.a(((wed) vedVar).sets);
                    break;
                }
        }
    }
}
