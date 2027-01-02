// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ifc extends fec {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageMediaWebPage";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.force_large_media = TLObject.hasFlag(readInt32, 1);
        this.force_small_media = TLObject.hasFlag(this.flags, 2);
        this.manual = TLObject.hasFlag(this.flags, 8);
        this.safe = TLObject.hasFlag(this.flags, 16);
        this.webpage = xcd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-571405253);
        int flag = TLObject.setFlag(this.flags, 1, this.force_large_media);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.force_small_media);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.manual);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.safe);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.webpage.serializeToStream(outputSerializedData);
    }
}
