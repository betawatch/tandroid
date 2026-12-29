// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class cic extends TLObject {
    public boolean big;
    public int date;
    public boolean dateIsSeen;
    public int flags;
    public boolean my;
    public ukc peer_id;
    public TLRPC.Reaction reaction;
    public boolean unread;

    public static cic TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject dicVar;
        switch (i) {
            case dic.constructor /* -1938180548 */:
                dicVar = new dic();
                break;
            case TLRPC.TL_messagePeerReaction_layer137.constructor /* -1826077446 */:
                dicVar = new TLRPC.TL_messagePeerReaction_layer137();
                break;
            case TLRPC.TL_messagePeerReaction_layer154.constructor /* -1319698788 */:
                dicVar = new TLRPC.TL_messagePeerReaction_layer154();
                break;
            case TLRPC.TL_messagePeerReaction_layer144.constructor /* 1370914559 */:
                dicVar = new TLRPC.TL_messagePeerReaction_layer144();
                break;
            default:
                dicVar = null;
                break;
        }
        return (cic) TLObject.TLdeserialize("MessagePeerReaction", dicVar, inputSerializedData, i, z);
    }
}
