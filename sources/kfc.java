// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class kfc extends TLObject {
    public boolean big;
    public int date;
    public boolean dateIsSeen;
    public int flags;
    public boolean my;
    public cic peer_id;
    public TLRPC.Reaction reaction;
    public boolean unread;

    public static kfc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject lfcVar;
        switch (i) {
            case lfc.constructor /* -1938180548 */:
                lfcVar = new lfc();
                break;
            case TLRPC.TL_messagePeerReaction_layer137.constructor /* -1826077446 */:
                lfcVar = new TLRPC.TL_messagePeerReaction_layer137();
                break;
            case TLRPC.TL_messagePeerReaction_layer154.constructor /* -1319698788 */:
                lfcVar = new TLRPC.TL_messagePeerReaction_layer154();
                break;
            case TLRPC.TL_messagePeerReaction_layer144.constructor /* 1370914559 */:
                lfcVar = new TLRPC.TL_messagePeerReaction_layer144();
                break;
            default:
                lfcVar = null;
                break;
        }
        return (kfc) TLObject.TLdeserialize("MessagePeerReaction", lfcVar, inputSerializedData, i, z);
    }
}
