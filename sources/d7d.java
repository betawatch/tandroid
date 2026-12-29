// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d7d extends TLObject {
    public String email_pattern;
    public int length;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.sentEmailCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.email_pattern = inputSerializedData.readString(z);
        this.length = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2128640689);
        outputSerializedData.writeString(this.email_pattern);
        outputSerializedData.writeInt32(this.length);
    }
}
