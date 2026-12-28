// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class b15 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8f b;

    public /* synthetic */ b15(d8f d8fVar, byte b) {
        this.a = b;
        this.b = d8fVar;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                if (stargiftupgradeattributes == null) {
                    d8fVar.a(null);
                    break;
                } else {
                    d8fVar.a(stargiftupgradeattributes.attributes);
                    break;
                }
            default:
                bcd bcdVar = (bcd) obj;
                if (!(bcdVar instanceof ccd)) {
                    d8fVar.a(new ArrayList());
                    break;
                } else {
                    d8fVar.a(((ccd) bcdVar).sets);
                    break;
                }
        }
    }
}
