// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m8d extends k8d {
    public long from_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateShortChatMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.out = TLObject.hasFlag(readInt32, 2);
        this.mentioned = TLObject.hasFlag(this.flags, 16);
        this.media_unread = TLObject.hasFlag(this.flags, 32);
        this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.id = inputSerializedData.readInt32(z);
        this.from_id = inputSerializedData.readInt64(z);
        this.chat_id = inputSerializedData.readInt64(z);
        this.message = inputSerializedData.readString(z);
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.fwd_from = cec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.via_bot_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to = agc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1299050149);
        int flag = TLObject.setFlag(this.flags, 2, this.out);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.mentioned);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.media_unread);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_13, this.silent);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4, this.fwd_from != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 8, this.reply_to != null);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeInt64(this.from_id);
        outputSerializedData.writeInt64(this.chat_id);
        outputSerializedData.writeString(this.message);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.fwd_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt64(this.via_bot_id);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
    }
}
