// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class gsb extends esb {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "documentAttributeAudio";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.voice = TLObject.hasFlag(readInt32, 1024);
        this.duration = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.performer = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.waveform = inputSerializedData.readByteArray(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1739392570);
        int flag = TLObject.setFlag(this.flags, 1024, this.voice);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.title != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.performer != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.waveform != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeInt32((int) this.duration);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.performer);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeByteArray(this.waveform);
        }
    }
}
