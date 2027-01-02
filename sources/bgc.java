// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class bgc extends agc {
    public static final int constructor = -575296651;
    public boolean reply_to_scheduled;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageReplyHeader";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.reply_to_scheduled = TLObject.hasFlag(readInt32, 4);
        this.forum_topic = TLObject.hasFlag(this.flags, 8);
        this.quote = TLObject.hasFlag(this.flags, 512);
        this.reply_to_ephemeral = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_to_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to_peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.reply_from = cec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.reply_media = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.reply_to_top_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.quote_text = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.quote_entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.quote_offset = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.todo_item_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.poll_option = inputSerializedData.readByteArray(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.quote_rich = Vector.deserialize(inputSerializedData, new bl9((byte) 0), z);
        }
        el9.f(this);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 4, this.reply_to_scheduled);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.forum_topic);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 512, this.quote);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_13, this.reply_to_ephemeral);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 1, this.reply_to_peer_id != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.reply_from != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 256, this.reply_media != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 64, this.quote_text != null);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_12, this.poll_option != null);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_14, this.quote_rich != null);
        this.flags = flag10;
        outputSerializedData.writeInt32(flag10);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.reply_to_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.reply_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.reply_media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.reply_to_top_id);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.quote_text);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            Vector.serialize(outputSerializedData, this.quote_entities);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.quote_offset);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt32(this.todo_item_id);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            outputSerializedData.writeByteArray(this.poll_option);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            Vector.serialize(outputSerializedData, this.quote_rich);
        }
    }
}
