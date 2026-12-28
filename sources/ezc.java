// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ezc extends TLObject {
    public long chat_id;
    public int date;
    public int flags;
    public long from_id;
    public hfc fwd_from;
    public int id;
    public boolean media_unread;
    public boolean mentioned;
    public String message;
    public boolean out;
    public int pts;
    public int pts_count;
    public TLRPC.MessageReplyHeader reply_to;
    public int seq;
    public int seq_start;
    public boolean silent;
    public int ttl_period;
    public zsc update;
    public long user_id;
    public long via_bot_id;
    public ArrayList<zsc> updates = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();

    public static ezc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject izcVar;
        switch (i) {
            case -1877614335:
                izcVar = new izc();
                break;
            case -484987010:
                izcVar = new lzc();
                break;
            case 826001400:
                izcVar = new hzc();
                break;
            case 1299050149:
                izcVar = new gzc();
                break;
            case 1918567619:
                izcVar = new kzc();
                break;
            case 1957577280:
                izcVar = new jzc();
                break;
            case 2027216577:
                izcVar = new fzc();
                break;
            default:
                izcVar = null;
                break;
        }
        return (ezc) TLObject.TLdeserialize("Updates", izcVar, inputSerializedData, i, z);
    }
}
