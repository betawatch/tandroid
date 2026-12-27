// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sac extends p8c {
    public long chat_instance;
    public byte[] data;
    private int flags;
    public TL_ephemeral.EphemeralMessage message;
    public int msg_id;
    public TLRPC.Peer peer;
    public long query_id;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateEphemeralBotCallbackQuery";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.query_id = inputSerializedData.readInt64(z);
        this.user_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.msg_id = inputSerializedData.readInt32(z);
        this.data = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.chat_instance = inputSerializedData.readInt64(z);
        }
        this.message = TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2081454550);
        int flag = TLObject.setFlag(this.flags, 1, this.peer != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.query_id);
        outputSerializedData.writeInt64(this.user_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeByteArray(this.data);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.chat_instance);
        }
        this.message.serializeToStream(outputSerializedData);
    }
}
