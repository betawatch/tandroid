// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class c6d extends a6d {
    public String email;
    public l8d sent_code;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.emailVerifiedLogin";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.email = inputSerializedData.readString(z);
        this.sent_code = l8d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-507835039);
        outputSerializedData.writeString(this.email);
        this.sent_code.serializeToStream(outputSerializedData);
    }
}
