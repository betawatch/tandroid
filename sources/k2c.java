// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class k2c extends TLObject {
    public int anchor_msg_id;
    public long chat_instance;
    public int date;
    public ArrayList<TLRPC.MessageEntity> entities;
    public int flags;
    public ukc from_id;
    public int id;
    public boolean invert_media;
    public TLRPC.MessageMedia media;
    public String message;
    public boolean noforwards;
    public boolean out;
    public ukc peer_id;
    public long receiver_id;
    public TLRPC.ReplyMarkup reply_markup;
    public TLRPC.MessageReplyHeader reply_to;
    public qoc rich_message;
    public int top_msg_id;
    public boolean transcribed;
    public ArrayList<qvc> transcription_timestamps;
    public long via_bot_id;
    public boolean welcome;

    public static k2c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_ephemeralMessage_layer229_old;
        switch (i) {
            case TL_ephemeral.TL_ephemeralMessage_layer229_old.constructor /* -1896618863 */:
                tL_ephemeralMessage_layer229_old = new TL_ephemeral.TL_ephemeralMessage_layer229_old();
                break;
            case -641278950:
                tL_ephemeralMessage_layer229_old = new m2c();
                break;
            case -584597783:
                tL_ephemeralMessage_layer229_old = new n2c();
                break;
            case l2c.constructor /* -73705384 */:
                tL_ephemeralMessage_layer229_old = new l2c();
                break;
            default:
                tL_ephemeralMessage_layer229_old = null;
                break;
        }
        return (k2c) TLObject.TLdeserialize("EphemeralMessage", tL_ephemeralMessage_layer229_old, inputSerializedData, i, z);
    }
}
