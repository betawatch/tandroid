// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class qhb extends phb {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botVerification";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.icon = inputSerializedData.readInt64(z);
        this.description = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-147976487);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeInt64(this.icon);
        this.description.serializeToStream(outputSerializedData);
    }
}
