// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class rsc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public byte[] body;
    public int expires;
    private int flags;
    public int msg_id;
    public long session_id;
    public String topic;
    public String trace_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "tonConnectRequest";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.session_id = inputSerializedData.readInt64(z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.body = inputSerializedData.readByteArray(z);
        this.expires = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.topic = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.trace_id = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1587575533);
        int flag = TLObject.setFlag(this.flags, 1, this.topic != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.trace_id != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeByteArray(this.body);
        outputSerializedData.writeInt32(this.expires);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.topic);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.trace_id);
        }
    }
}
