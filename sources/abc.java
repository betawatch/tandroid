// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class abc extends x9c {
    public TLRPC.SendMessageAction action;
    public long chat_id;
    public TLRPC.Peer from_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateChatUserTyping";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt64(z);
        this.from_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.action = TLRPC.SendMessageAction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2092401936);
        outputSerializedData.writeInt64(this.chat_id);
        this.from_id.serializeToStream(outputSerializedData);
        this.action.serializeToStream(outputSerializedData);
    }
}
