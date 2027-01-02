// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q2c extends n2c {
    public String id;
    public byte[] tmp_password;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPaymentCredentialsSaved";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.tmp_password = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1056001329);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeByteArray(this.tmp_password);
    }
}
