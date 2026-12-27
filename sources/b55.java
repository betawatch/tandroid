// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b55 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ege b;

    public /* synthetic */ b55(ege egeVar, byte b) {
        this.a = b;
        this.b = egeVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ege egeVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                if (stargiftupgradeattributes == null) {
                    egeVar.a(null);
                    break;
                } else {
                    egeVar.a(stargiftupgradeattributes.attributes);
                    break;
                }
            default:
                tkc tkcVar = (tkc) obj;
                if (!(tkcVar instanceof ukc)) {
                    egeVar.a(new ArrayList());
                    break;
                } else {
                    egeVar.a(((ukc) tkcVar).sets);
                    break;
                }
        }
    }
}
