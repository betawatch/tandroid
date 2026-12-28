// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k4d extends TLObject {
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
