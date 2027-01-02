// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nsb extends msb {
    public final /* synthetic */ byte a;

    public /* synthetic */ nsb(byte b) {
        this.a = b;
    }

    @Override // msb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.alt = inputSerializedData.readString(z);
                break;
        }
    }

    @Override // msb, org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-83208409);
                break;
            default:
                outputSerializedData.writeInt32(-1723033470);
                outputSerializedData.writeString(this.alt);
                break;
        }
    }

    private final void b(InputSerializedData inputSerializedData, boolean z) {
    }
}
