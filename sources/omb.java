// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class omb extends amb {
    public String chat_data;
    private int flags;
    public int height;
    public byte[] payload;
    public String public_data;
    public long public_data_hash;
    public long widget_id;
    public int width;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botInlineMessageWidget";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.invert_media = TLObject.hasFlag(readInt32, 32);
        this.width = inputSerializedData.readInt32(z);
        this.height = inputSerializedData.readInt32(z);
        this.payload = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.public_data = inputSerializedData.readString(z);
            this.public_data_hash = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.chat_data = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup = TLRPC.ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.widget_id = inputSerializedData.readInt64(z);
        }
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1163823052);
        int flag = TLObject.setFlag(this.flags, 32, this.invert_media);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.public_data != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.chat_data != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.reply_markup != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.widget_id != 0);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt32(this.width);
        outputSerializedData.writeInt32(this.height);
        outputSerializedData.writeByteArray(this.payload);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.public_data);
            outputSerializedData.writeInt64(this.public_data_hash);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.chat_data);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.widget_id);
        }
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
    }
}
