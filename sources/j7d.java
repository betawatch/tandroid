// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j7d extends TLObject {
    public static final /* synthetic */ int a = 0;
    public byte[] tmp_password;
    public int valid_until;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.tmpPassword";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.tmp_password = inputSerializedData.readByteArray(z);
        this.valid_until = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-614138572);
        outputSerializedData.writeByteArray(this.tmp_password);
        outputSerializedData.writeInt32(this.valid_until);
    }
}
