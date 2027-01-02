// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class thb extends shb {
    int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botVerifierSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_modify_custom_description = TLObject.hasFlag(readInt32, 2);
        this.icon = inputSerializedData.readInt64(z);
        this.company = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.custom_description = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1591021569);
        int flag = TLObject.setFlag(this.flags, 2, this.can_modify_custom_description);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.custom_description != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.icon);
        outputSerializedData.writeString(this.company);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.custom_description.serializeToStream(outputSerializedData);
        }
    }
}
