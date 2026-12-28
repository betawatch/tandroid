// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ijd extends TLObject {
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
