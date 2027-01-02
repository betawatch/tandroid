// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class sfc extends TLObject {
    public boolean can_see_list;
    public int flags;
    public boolean min;
    public boolean reactions_as_tags;
    public ArrayList<aqc> results = new ArrayList<>();
    public ArrayList<lfc> recent_reactions = new ArrayList<>();
    public ArrayList<wfc> top_reactors = new ArrayList<>();

    public static sfc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_messageReactions_layer137;
        switch (i) {
            case TLRPC.TL_messageReactions_layer137.constructor /* -1199954735 */:
                tL_messageReactions_layer137 = new TLRPC.TL_messageReactions_layer137();
                break;
            case 142306870:
                tL_messageReactions_layer137 = new ufc();
                break;
            case tfc.constructor /* 171155211 */:
                tL_messageReactions_layer137 = new tfc();
                break;
            case 1328256121:
                tL_messageReactions_layer137 = new vfc();
                break;
            default:
                tL_messageReactions_layer137 = null;
                break;
        }
        return (sfc) TLObject.TLdeserialize("MessageReactions", tL_messageReactions_layer137, inputSerializedData, i, z);
    }
}
