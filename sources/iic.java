// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class iic extends TLObject {
    public boolean can_see_list;
    public int flags;
    public boolean min;
    public boolean reactions_as_tags;
    public ArrayList<TLRPC.ReactionCount> results = new ArrayList<>();
    public ArrayList<cic> recent_reactions = new ArrayList<>();
    public ArrayList<lic> top_reactors = new ArrayList<>();

    public static iic TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_messageReactions_layer137;
        switch (i) {
            case TLRPC.TL_messageReactions_layer137.constructor /* -1199954735 */:
                tL_messageReactions_layer137 = new TLRPC.TL_messageReactions_layer137();
                break;
            case TLRPC.TL_messageReactionsOld.constructor /* 142306870 */:
                tL_messageReactions_layer137 = new TLRPC.TL_messageReactionsOld();
                break;
            case jic.constructor /* 171155211 */:
                tL_messageReactions_layer137 = new jic();
                break;
            case 1328256121:
                tL_messageReactions_layer137 = new kic();
                break;
            default:
                tL_messageReactions_layer137 = null;
                break;
        }
        return (iic) TLObject.TLdeserialize("MessageReactions", tL_messageReactions_layer137, inputSerializedData, i, z);
    }
}
