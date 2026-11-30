// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class gw4 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfc b;

    public /* synthetic */ gw4(gfc gfcVar, byte b) {
        this.a = b;
        this.b = gfcVar;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                if (stargiftupgradeattributes == null) {
                    gfcVar.a(null);
                    break;
                } else {
                    gfcVar.a(stargiftupgradeattributes.attributes);
                    break;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                if (!(messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets)) {
                    gfcVar.a(new ArrayList());
                    break;
                } else {
                    gfcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    break;
                }
        }
    }
}
