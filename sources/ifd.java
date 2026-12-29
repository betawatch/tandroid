// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ifd extends TLObject {
    public ArrayList<TLRPC.Document> animatedEmoji;
    public int count;
    public int flags;
    public int next_rate;
    public int offset_id_offset;
    public int pts;
    public dpc search_flood;
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    public static ifd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        ifd ifdVar;
        switch (i) {
            case TLRPC.TL_messages_messages_layer215.constructor /* -1938715001 */:
                ifdVar = new TLRPC.TL_messages_messages_layer215();
                break;
            case -948520370:
                jfd jfdVar = new jfd();
                jfdVar.topics = new ArrayList<>();
                ifdVar = jfdVar;
                break;
            case kfd.constructor /* 494135274 */:
                ifdVar = new kfd();
                break;
            case TLRPC.TL_messages_messagesSlice_layer210.constructor /* 978610270 */:
                ifdVar = new TLRPC.TL_messages_messagesSlice_layer210();
                break;
            case mfd.constructor /* 1595959062 */:
                ifdVar = new mfd();
                break;
            case 1951620897:
                ifdVar = new lfd();
                break;
            case TLRPC.TL_messages_messagesSlice_layer215.constructor /* 1982539325 */:
                ifdVar = new TLRPC.TL_messages_messagesSlice_layer215();
                break;
            default:
                ifdVar = null;
                break;
        }
        return (ifd) TLObject.TLdeserialize("messages.Messages", ifdVar, inputSerializedData, i, z);
    }
}
