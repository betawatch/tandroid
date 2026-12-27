// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class icc extends x9c {
    public TLRPC.InputGroupCall call;
    public byte[] encrypted_message;
    public TLRPC.Peer from_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateGroupCallEncryptedMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = TLRPC.InputGroupCall.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.from_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.encrypted_message = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-917002394);
        this.call.serializeToStream(outputSerializedData);
        this.from_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.encrypted_message);
    }
}
