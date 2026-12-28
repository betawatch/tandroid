// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class myb extends TLObject {
    public q1c ai_style;
    public int date;
    public long effect;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int flags;
    public String message;
    public boolean no_webpage;
    public t6c reply_to;
    public ylc rich_message;
    public gsc suggested_post;

    public static myb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject sybVar;
        switch (i) {
            case -1763006997:
                sybVar = new syb();
                break;
            case nyb.constructor /* -1666067206 */:
                sybVar = new nyb();
                break;
            case -1169445179:
                sybVar = new pyb((byte) 1);
                break;
            case TLRPC.TL_draftMessage_layer165.constructor /* -40996577 */:
                sybVar = new TLRPC.TL_draftMessage_layer165();
                break;
            case 453805082:
                sybVar = new pyb((byte) 0);
                break;
            case 583289800:
                sybVar = new oyb();
                break;
            case 761606687:
                sybVar = new ryb();
                break;
            case 1070397423:
                sybVar = new qyb();
                break;
            case 1627271828:
                sybVar = new tyb();
                break;
            default:
                sybVar = null;
                break;
        }
        return (myb) TLObject.TLdeserialize("DraftMessage", sybVar, inputSerializedData, i, z);
    }
}
