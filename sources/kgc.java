// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kgc extends TLObject {
    public int expires;
    public String nonce;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.simBindNonce";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.nonce = inputSerializedData.readString(z);
        this.expires = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-531519848);
        outputSerializedData.writeString(this.nonce);
        outputSerializedData.writeInt32(this.expires);
    }
}
