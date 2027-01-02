// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class chb extends sgb {
    public int flags;
    public boolean force_large_media;
    public boolean force_small_media;
    public boolean manual;
    public boolean safe;
    public String url;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botInlineMessageMediaWebPage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.invert_media = TLObject.hasFlag(readInt32, 8);
        this.force_large_media = TLObject.hasFlag(this.flags, 16);
        this.force_small_media = TLObject.hasFlag(this.flags, 32);
        this.manual = TLObject.hasFlag(this.flags, 128);
        this.safe = TLObject.hasFlag(this.flags, 256);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        }
        this.url = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2137335386);
        int flag = TLObject.setFlag(this.flags, 8, this.invert_media);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.force_large_media);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.force_small_media);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.manual);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 256, this.safe);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 4, this.reply_markup != null);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        outputSerializedData.writeString(this.url);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
    }
}
