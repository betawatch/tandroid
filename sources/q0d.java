// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q0d extends TLMethod {
    public boolean anchor;
    public ArrayList<TLRPC.MessageEntity> entities;
    private int flags;
    public boolean invert_media;
    public TLRPC.InputMedia media;
    public String message;
    public boolean noforwards;
    public TLRPC.InputPeer peer;
    public long query_id;
    public long random_id;
    public TLRPC.InputUser receiver_id;
    public TLRPC.ReplyMarkup reply_markup;
    public TLRPC.InputReplyTo reply_to;
    public TL_iv.TL_inputRichMessage rich_message;
    public boolean transcribed;
    public ArrayList<TLRPC.TL_transcriptionTimestamp> transcription_timestamps;
    public boolean welcome;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "ephemeral.sendMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-204290989);
        int flag = TLObject.setFlag(this.flags, 64, this.invert_media);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 128, this.welcome);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 512, this.anchor);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 1024, this.noforwards);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 2048, this.transcribed);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 256, this.peer != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.transcription_timestamps != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 2, this.entities != null);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 4, this.media != null);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 8, this.reply_markup != null);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 16, this.rich_message != null);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 32, this.reply_to != null);
        this.flags = flag12;
        outputSerializedData.writeInt32(flag12);
        if (TLObject.hasFlag(this.flags, 256)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        this.receiver_id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.query_id);
        }
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            Vector.serialize(outputSerializedData, this.transcription_timestamps);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.rich_message.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.random_id);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
    }
}
