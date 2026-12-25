// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class f55 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxc b;

    public /* synthetic */ f55(cxc cxcVar, byte b) {
        this.a = b;
        this.b = cxcVar;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                if (stargiftupgradeattributes == null) {
                    cxcVar.a(null);
                    break;
                } else {
                    cxcVar.a(stargiftupgradeattributes.attributes);
                    break;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                if (!(messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets)) {
                    cxcVar.a(new ArrayList());
                    break;
                } else {
                    cxcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    break;
                }
        }
    }
}
