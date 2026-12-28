// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n5d extends TLObject {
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
