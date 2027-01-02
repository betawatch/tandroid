// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hsb extends gsb {
    public final /* synthetic */ byte a;

    public /* synthetic */ hsb(byte b) {
        this.a = b;
    }

    @Override // gsb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.duration = inputSerializedData.readInt32(z);
                break;
            default:
                this.duration = inputSerializedData.readInt32(z);
                this.title = inputSerializedData.readString(z);
                this.performer = inputSerializedData.readString(z);
                break;
        }
    }

    @Override // gsb, org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(85215461);
                outputSerializedData.writeInt32((int) this.duration);
                break;
            default:
                outputSerializedData.writeInt32(-556656416);
                outputSerializedData.writeInt32((int) this.duration);
                outputSerializedData.writeString(this.title);
                outputSerializedData.writeString(this.performer);
                break;
        }
    }
}
