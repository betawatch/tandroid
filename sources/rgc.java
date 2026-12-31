// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class rgc extends TLObject {
    public boolean big;
    public int date;
    public boolean dateIsSeen;
    public int flags;
    public boolean my;
    public bnc peer_id;
    public qqc reaction;
    public boolean unread;

    public static rgc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject sgcVar;
        switch (i) {
            case -1938180548:
                sgcVar = new sgc();
                break;
            case TLRPC.TL_messagePeerReaction_layer137.constructor /* -1826077446 */:
                sgcVar = new TLRPC.TL_messagePeerReaction_layer137();
                break;
            case -1319698788:
                sgcVar = new tgc((byte) 1);
                break;
            case 1370914559:
                sgcVar = new tgc((byte) 0);
                break;
            default:
                sgcVar = null;
                break;
        }
        return (rgc) TLObject.TLdeserialize("MessagePeerReaction", sgcVar, inputSerializedData, i, z);
    }
}
