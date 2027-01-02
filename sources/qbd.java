// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class qbd extends mbd {
    public static final int constructor = -1539849235;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "wallPaper";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.creator = TLObject.hasFlag(readInt32, 1);
        this.isDefault = TLObject.hasFlag(this.flags, 2);
        this.pattern = TLObject.hasFlag(this.flags, 8);
        this.dark = TLObject.hasFlag(this.flags, 16);
        this.access_hash = inputSerializedData.readInt64(z);
        this.slug = inputSerializedData.readString(z);
        this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.settings = nbd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeInt64(this.id);
        int flag = TLObject.setFlag(this.flags, 1, this.creator);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.isDefault);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.pattern);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.dark);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4, this.settings != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeString(this.slug);
        this.document.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.settings.serializeToStream(outputSerializedData);
        }
    }
}
