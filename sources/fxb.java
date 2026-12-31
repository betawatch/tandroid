// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class fxb extends TLObject {
    public int anchor_msg_id;
    public long chat_instance;
    public int date;
    public ArrayList<fec> entities;
    public int flags;
    public bnc from_id;
    public int id;
    public boolean invert_media;
    public mfc media;
    public String message;
    public boolean noforwards;
    public boolean out;
    public bnc peer_id;
    public long receiver_id;
    public TLRPC.ReplyMarkup reply_markup;
    public ihc reply_to;
    public trc rich_message;
    public int top_msg_id;
    public boolean transcribed;
    public ArrayList<z1d> transcription_timestamps;
    public long via_bot_id;
    public boolean welcome;

    public static fxb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (fxb) TLObject.TLdeserialize("EphemeralMessage", i != -641278950 ? i != -584597783 ? i != -73705384 ? null : new gxb() : new ixb() : new hxb(), inputSerializedData, i, z);
    }
}
