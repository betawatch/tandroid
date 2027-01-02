// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class rbd extends mbd {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallPaperNoFile";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.isDefault = TLObject.hasFlag(readInt32, 2);
        this.dark = TLObject.hasFlag(this.flags, 16);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.settings = nbd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-528465642);
        outputSerializedData.writeInt64(this.id);
        int flag = TLObject.setFlag(this.flags, 2, this.isDefault);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.dark);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.settings != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.settings.serializeToStream(outputSerializedData);
        }
    }
}
