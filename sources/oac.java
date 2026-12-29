// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class oac extends TLObject {
    public long access_hash;
    public long id;
    public String short_name;

    public static oac TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject yacVar;
        switch (i) {
            case -2044933984:
                yacVar = new yac();
                break;
            case -1645763991:
                yacVar = new wac();
                break;
            case -930399486:
                yacVar = new xac();
                break;
            case qac.constructor /* -427863538 */:
                yacVar = new qac();
                break;
            case -4838507:
                yacVar = new vac();
                break;
            case 42402760:
                yacVar = new pac();
                break;
            case 80008398:
                yacVar = new uac();
                break;
            case 485912992:
                yacVar = new zac();
                break;
            case 701560302:
                yacVar = new sac();
                break;
            case 1153562857:
                yacVar = new tac();
                break;
            case 1232373075:
                yacVar = new rac();
                break;
            case TLRPC.TL_inputStickerSetDice_layer111.constructor /* 2044861011 */:
                yacVar = new TLRPC.TL_inputStickerSetDice_layer111();
                break;
            default:
                yacVar = null;
                break;
        }
        return (oac) TLObject.TLdeserialize("InputStickerSet", yacVar, inputSerializedData, i, z);
    }
}
