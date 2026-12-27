// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c55 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhe b;

    public /* synthetic */ c55(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                if (stargiftupgradeattributes == null) {
                    qheVar.a(null);
                    break;
                } else {
                    qheVar.a(stargiftupgradeattributes.attributes);
                    break;
                }
            default:
                bmc bmcVar = (bmc) obj;
                if (!(bmcVar instanceof cmc)) {
                    qheVar.a(new ArrayList());
                    break;
                } else {
                    qheVar.a(((cmc) bmcVar).sets);
                    break;
                }
        }
    }
}
