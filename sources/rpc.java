// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rpc extends TLObject {
    public byte[] challenge;
    public long event_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.tonConnectChallenge";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.challenge = inputSerializedData.readByteArray(z);
        this.event_id = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1271436947);
        outputSerializedData.writeByteArray(this.challenge);
        outputSerializedData.writeInt64(this.event_id);
    }
}
