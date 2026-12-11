// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class jz4 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkc b;

    public /* synthetic */ jz4(xkc xkcVar, byte b) {
        this.a = b;
        this.b = xkcVar;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                if (stargiftupgradeattributes == null) {
                    xkcVar.a(null);
                    break;
                } else {
                    xkcVar.a(stargiftupgradeattributes.attributes);
                    break;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                if (!(messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets)) {
                    xkcVar.a(new ArrayList());
                    break;
                } else {
                    xkcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    break;
                }
        }
    }
}
