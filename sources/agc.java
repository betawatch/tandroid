// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class agc extends TLObject {
    public int flags;
    public boolean forum_topic;
    public ylc peer;
    public byte[] poll_option;
    public boolean quote;
    public ArrayList<wcc> quote_entities = new ArrayList<>();
    public int quote_offset;
    public ArrayList<qrc> quote_rich;
    public String quote_text;
    public cec reply_from;
    public fec reply_media;
    public boolean reply_to_ephemeral;
    public int reply_to_msg_id;
    public ylc reply_to_peer_id;
    public long reply_to_random_id;
    public int reply_to_top_id;
    public int story_id;
    public int todo_item_id;

    public static agc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject igcVar;
        switch (i) {
            case -1667711039:
                igcVar = new igc();
                break;
            case -1495959709:
                igcVar = new cgc();
                break;
            case -1346631205:
                igcVar = new egc();
                break;
            case bgc.constructor /* -575296651 */:
                igcVar = new bgc();
                break;
            case 240843065:
                igcVar = new hgc();
                break;
            case 462937446:
                igcVar = new ggc();
                break;
            case TLRPC.TL_messageReplyHeader_layer165_2.constructor /* 1029445267 */:
                igcVar = new TLRPC.TL_messageReplyHeader_layer165_2();
                break;
            case 1763137035:
                igcVar = new fgc();
                break;
            case 1860946621:
                igcVar = new dgc();
                break;
            default:
                igcVar = null;
                break;
        }
        return (agc) TLObject.TLdeserialize("MessageReplyHeader", igcVar, inputSerializedData, i, z);
    }
}
