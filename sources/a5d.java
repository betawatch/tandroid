// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class a5d extends TLMethod {
    public static final int constructor = 1453575101;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int flags;
    public int id;
    public boolean invert_media;
    public TLRPC.InputMedia media;
    public String message;
    public boolean no_webpage;
    public TLRPC.InputPeer peer;
    public int quick_reply_shortcut_id;
    public TLRPC.ReplyMarkup reply_markup;
    public TL_iv.TL_inputRichMessage rich_message;
    public int schedule_date;
    public int schedule_repeat_period;
    public boolean transcribed;
    public ArrayList<TLRPC.TL_transcriptionTimestamp> transcription_timestamps;

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public String getName() {
        return "messages.editMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 2, this.no_webpage);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 65536, this.invert_media);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16777216, this.transcribed);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2048, this.message != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 33554432, this.transcription_timestamps != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, TLObject.FLAG_14, this.media != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 4, this.reply_markup != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_23, this.rich_message != null);
        this.flags = flag8;
        outputSerializedData.writeInt32(flag8);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeString(this.message);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            Vector.serialize(outputSerializedData, this.transcription_timestamps);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeInt32(this.schedule_date);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            outputSerializedData.writeInt32(this.schedule_repeat_period);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            outputSerializedData.writeInt32(this.quick_reply_shortcut_id);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            this.rich_message.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
