// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class qgc extends mfc {
    public static final int constructor = 574157332;
    public boolean background_query;
    public boolean can_query;
    public String chat_data;
    public int height;
    public boolean is_copy;
    public byte[] payload;
    public String public_data;
    public long public_data_hash;
    public long widget_id;
    public int width;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageMediaWidget";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.is_copy = TLObject.hasFlag(readInt32, 1);
        this.can_query = TLObject.hasFlag(this.flags, 2);
        this.background_query = TLObject.hasFlag(this.flags, 4);
        this.width = inputSerializedData.readInt32(z);
        this.height = inputSerializedData.readInt32(z);
        this.payload = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.public_data = inputSerializedData.readString(z);
            this.public_data_hash = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.chat_data = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.widget_id = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.is_copy);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.can_query);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.background_query);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.public_data != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.chat_data != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.widget_id != 0);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeInt32(this.width);
        outputSerializedData.writeInt32(this.height);
        outputSerializedData.writeByteArray(this.payload);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.public_data);
            outputSerializedData.writeInt64(this.public_data_hash);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.chat_data);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt64(this.widget_id);
        }
    }
}
