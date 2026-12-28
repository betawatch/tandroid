// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cvc extends zsc {
    public long chat_instance;
    public byte[] data;
    private int flags;
    public tzb message;
    public int msg_id;
    public cic peer;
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
            this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.msg_id = inputSerializedData.readInt32(z);
        this.data = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.chat_instance = inputSerializedData.readInt64(z);
        }
        this.message = tzb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
