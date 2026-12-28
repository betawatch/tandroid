// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class pcd extends TLObject {
    public ArrayList<TLRPC.Document> animatedEmoji;
    public int count;
    public int flags;
    public int next_rate;
    public int offset_id_offset;
    public int pts;
    public lmc search_flood;
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();

    public static pcd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        pcd pcdVar;
        switch (i) {
            case TLRPC.TL_messages_messages_layer215.constructor /* -1938715001 */:
                pcdVar = new TLRPC.TL_messages_messages_layer215();
                break;
            case -948520370:
                qcd qcdVar = new qcd();
                qcdVar.topics = new ArrayList<>();
                pcdVar = qcdVar;
                break;
            case rcd.constructor /* 494135274 */:
                pcdVar = new rcd();
                break;
            case TLRPC.TL_messages_messagesSlice_layer210.constructor /* 978610270 */:
                pcdVar = new TLRPC.TL_messages_messagesSlice_layer210();
                break;
            case tcd.constructor /* 1595959062 */:
                pcdVar = new tcd();
                break;
            case 1951620897:
                pcdVar = new scd();
                break;
            case TLRPC.TL_messages_messagesSlice_layer215.constructor /* 1982539325 */:
                pcdVar = new TLRPC.TL_messages_messagesSlice_layer215();
                break;
            default:
                pcdVar = null;
                break;
        }
        return (pcd) TLObject.TLdeserialize("messages.Messages", pcdVar, inputSerializedData, i, z);
    }
}
