// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class evd extends TLObject {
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
