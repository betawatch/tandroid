// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class iic extends TLObject {
    public String digital_credential_payload;
    public String nonce;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "auth.firebasePnvIntent";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.nonce = inputSerializedData.readString(z);
        this.digital_credential_payload = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-547700724);
        outputSerializedData.writeString(this.nonce);
        outputSerializedData.writeString(this.digital_credential_payload);
    }
}
