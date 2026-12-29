// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class juc extends TLObject {
    public TLRPC.Document cover;
    public ArrayList<TLRPC.Document> covers = new ArrayList<>();
    public TLRPC.StickerSet set;

    public static juc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stickerSetFullCovered_layer146;
        switch (i) {
            case TLRPC.TL_stickerSetFullCovered_layer146.constructor /* 451763941 */:
                tL_stickerSetFullCovered_layer146 = new TLRPC.TL_stickerSetFullCovered_layer146();
                break;
            case 872932635:
                tL_stickerSetFullCovered_layer146 = new muc();
                break;
            case luc.constructor /* 1087454222 */:
                tL_stickerSetFullCovered_layer146 = new luc();
                break;
            case 1678812626:
                tL_stickerSetFullCovered_layer146 = new kuc();
                break;
            case 2008112412:
                tL_stickerSetFullCovered_layer146 = new nuc();
                break;
            default:
                tL_stickerSetFullCovered_layer146 = null;
                break;
        }
        return (juc) TLObject.TLdeserialize("StickerSetCovered", tL_stickerSetFullCovered_layer146, inputSerializedData, i, z);
    }
}
