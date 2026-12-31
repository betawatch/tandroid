// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class rwb extends TLObject {
    public int until;

    public static rwb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vwbVar;
        switch (i) {
            case -1835310691:
                vwbVar = new vwb();
                break;
            case swb.constructor /* -402717046 */:
                vwbVar = new swb();
                break;
            case TLRPC.TL_emojiStatusUntil_layer197.constructor /* -97474361 */:
                vwbVar = new TLRPC.TL_emojiStatusUntil_layer197();
                break;
            case 118758847:
                vwbVar = new wwb();
                break;
            case 769727150:
                vwbVar = new uwb();
                break;
            case 1904500795:
                vwbVar = new twb();
                break;
            default:
                vwbVar = null;
                break;
        }
        return (rwb) TLObject.TLdeserialize("EmojiStatus", vwbVar, inputSerializedData, i, z);
    }
}
