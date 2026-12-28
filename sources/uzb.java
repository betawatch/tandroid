// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class uzb extends tzb {
    public static final int constructor = -73705384;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "ephemeralMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.out = TLObject.hasFlag(readInt32, 1);
        this.welcome = TLObject.hasFlag(this.flags, 32);
        this.invert_media = TLObject.hasFlag(this.flags, 128);
        this.noforwards = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.transcribed = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.id = inputSerializedData.readInt32(z);
        this.from_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.peer_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.receiver_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.top_msg_id = inputSerializedData.readInt32(z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.transcription_timestamps = Vector.deserialize(inputSerializedData, new wbe((byte) 17), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.entities = Vector.deserialize(inputSerializedData, new j57((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_markup = TLRPC.ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.reply_to = TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.rich_message = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.chat_instance = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.anchor_msg_id = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.out);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 32, this.welcome);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.invert_media);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_12, this.noforwards);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_13, this.transcribed);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 512, this.peer_id != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_14, this.transcription_timestamps != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 4, this.entities != null);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 8, this.media != null);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 16, this.reply_markup != null);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 64, this.reply_to != null);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 256, this.rich_message != null);
        this.flags = flag12;
        outputSerializedData.writeInt32(flag12);
        outputSerializedData.writeInt32(this.id);
        this.from_id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.peer_id.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.receiver_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.top_msg_id);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            Vector.serialize(outputSerializedData, this.transcription_timestamps);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.rich_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt64(this.chat_instance);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt32(this.anchor_msg_id);
        }
    }
}
