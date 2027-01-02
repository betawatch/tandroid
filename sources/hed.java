// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hed extends fed {
    public String email;
    public qgd sent_code;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.emailVerifiedLogin";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.email = inputSerializedData.readString(z);
        this.sent_code = qgd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-507835039);
        outputSerializedData.writeString(this.email);
        this.sent_code.serializeToStream(outputSerializedData);
    }
}
