// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class rrc extends TLObject {
    public TLRPC.Document cover;
    public ArrayList<TLRPC.Document> covers = new ArrayList<>();
    public TLRPC.StickerSet set;

    public static rrc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stickerSetFullCovered_layer146;
        switch (i) {
            case TLRPC.TL_stickerSetFullCovered_layer146.constructor /* 451763941 */:
                tL_stickerSetFullCovered_layer146 = new TLRPC.TL_stickerSetFullCovered_layer146();
                break;
            case 872932635:
                tL_stickerSetFullCovered_layer146 = new urc();
                break;
            case trc.constructor /* 1087454222 */:
                tL_stickerSetFullCovered_layer146 = new trc();
                break;
            case 1678812626:
                tL_stickerSetFullCovered_layer146 = new src();
                break;
            case 2008112412:
                tL_stickerSetFullCovered_layer146 = new vrc();
                break;
            default:
                tL_stickerSetFullCovered_layer146 = null;
                break;
        }
        return (rrc) TLObject.TLdeserialize("StickerSetCovered", tL_stickerSetFullCovered_layer146, inputSerializedData, i, z);
    }
}
