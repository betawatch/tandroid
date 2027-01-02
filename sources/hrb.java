// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hrb extends drb {
    @Override // drb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.random_id = inputSerializedData.readInt64(z);
        this.ttl = inputSerializedData.readInt32(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.media = nqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.via_bot_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to_random_id = inputSerializedData.readInt64(z);
        }
        boolean z2 = i21.a;
        dj0.B(this.message, this.entities);
    }

    @Override // drb, org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(917541342);
        int flag = TLObject.setFlag(this.flags, 2048, this.via_bot_name != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeInt32(this.ttl);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeString(this.via_bot_name);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.reply_to_random_id);
        }
    }
}
