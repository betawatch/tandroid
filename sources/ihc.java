// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ihc extends TLObject {
    public int flags;
    public boolean forum_topic;
    public bnc peer;
    public byte[] poll_option;
    public boolean quote;
    public ArrayList<fec> quote_entities = new ArrayList<>();
    public int quote_offset;
    public ArrayList<urc> quote_rich;
    public String quote_text;
    public jfc reply_from;
    public mfc reply_media;
    public boolean reply_to_ephemeral;
    public int reply_to_msg_id;
    public bnc reply_to_peer_id;
    public long reply_to_random_id;
    public boolean reply_to_scheduled;
    public int reply_to_top_id;
    public int story_id;
    public int todo_item_id;

    public static ihc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject qhcVar;
        switch (i) {
            case -1667711039:
                qhcVar = new qhc();
                break;
            case -1495959709:
                qhcVar = new khc();
                break;
            case -1346631205:
                qhcVar = new mhc();
                break;
            case jhc.constructor /* -575296651 */:
                qhcVar = new jhc();
                break;
            case 240843065:
                qhcVar = new phc();
                break;
            case 462937446:
                qhcVar = new ohc();
                break;
            case TLRPC.TL_messageReplyHeader_layer165_2.constructor /* 1029445267 */:
                qhcVar = new TLRPC.TL_messageReplyHeader_layer165_2();
                break;
            case 1763137035:
                qhcVar = new nhc();
                break;
            case 1860946621:
                qhcVar = new lhc();
                break;
            default:
                qhcVar = null;
                break;
        }
        return (ihc) TLObject.TLdeserialize("MessageReplyHeader", qhcVar, inputSerializedData, i, z);
    }
}
