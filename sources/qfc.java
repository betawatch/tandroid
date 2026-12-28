// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class qfc extends TLObject {
    public boolean can_see_list;
    public int flags;
    public boolean min;
    public boolean reactions_as_tags;
    public ArrayList<TLRPC.ReactionCount> results = new ArrayList<>();
    public ArrayList<kfc> recent_reactions = new ArrayList<>();
    public ArrayList<tfc> top_reactors = new ArrayList<>();

    public static qfc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_messageReactions_layer137;
        switch (i) {
            case TLRPC.TL_messageReactions_layer137.constructor /* -1199954735 */:
                tL_messageReactions_layer137 = new TLRPC.TL_messageReactions_layer137();
                break;
            case TLRPC.TL_messageReactionsOld.constructor /* 142306870 */:
                tL_messageReactions_layer137 = new TLRPC.TL_messageReactionsOld();
                break;
            case rfc.constructor /* 171155211 */:
                tL_messageReactions_layer137 = new rfc();
                break;
            case 1328256121:
                tL_messageReactions_layer137 = new sfc();
                break;
            default:
                tL_messageReactions_layer137 = null;
                break;
        }
        return (qfc) TLObject.TLdeserialize("MessageReactions", tL_messageReactions_layer137, inputSerializedData, i, z);
    }
}
