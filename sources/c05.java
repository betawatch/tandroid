// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class c05 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnc b;

    public /* synthetic */ c05(cnc cncVar, byte b) {
        this.a = b;
        this.b = cncVar;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                if (stargiftupgradeattributes == null) {
                    cncVar.a(null);
                    break;
                } else {
                    cncVar.a(stargiftupgradeattributes.attributes);
                    break;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                if (!(messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets)) {
                    cncVar.a(new ArrayList());
                    break;
                } else {
                    cncVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    break;
                }
        }
    }
}
