// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class hz4 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mkc b;

    public /* synthetic */ hz4(mkc mkcVar, byte b) {
        this.a = b;
        this.b = mkcVar;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                if (stargiftupgradeattributes == null) {
                    mkcVar.a(null);
                    break;
                } else {
                    mkcVar.a(stargiftupgradeattributes.attributes);
                    break;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                if (!(messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets)) {
                    mkcVar.a(new ArrayList());
                    break;
                } else {
                    mkcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    break;
                }
        }
    }
}
