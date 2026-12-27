// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d4c extends TLObject {
    public byte[] body;
    public byte[] challenge_answer;
    public gfc proof;
    public long session_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputTonConnectOauthSession";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.session_id = inputSerializedData.readInt64(z);
        this.challenge_answer = inputSerializedData.readByteArray(z);
        this.body = inputSerializedData.readByteArray(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.proof = (gfc) TLObject.TLdeserialize("walletOwnershipProof", 1622985485 != readInt32 ? null : new gfc(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1654613710);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeByteArray(this.challenge_answer);
        outputSerializedData.writeByteArray(this.body);
        this.proof.serializeToStream(outputSerializedData);
    }
}
