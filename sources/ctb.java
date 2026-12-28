// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ctb extends esb {
    public TLRPC.ForumTopic new_topic;
    public TLRPC.ForumTopic prev_topic;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionEditTopic";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_topic = TLRPC.ForumTopic.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_topic = TLRPC.ForumTopic.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-261103096);
        this.prev_topic.serializeToStream(outputSerializedData);
        this.new_topic.serializeToStream(outputSerializedData);
    }
}
