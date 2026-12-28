// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ryd extends TLMethod {
    public Boolean closed;
    private int flags;
    public Long icon_emoji_id;
    public int limit;
    public int offset_date;
    public int offset_id;
    public int offset_topic;
    public p5c peer;
    public String q;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (acd) TLObject.TLdeserialize("messages.forumTopics", -1446089067 != i ? null : new acd(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getForumTopics";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-963894886);
        int flag = TLObject.setFlag(this.flags, 1, this.q != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.icon_emoji_id != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.closed != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.q);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.icon_emoji_id.longValue());
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeBool(this.closed.booleanValue());
        }
        outputSerializedData.writeInt32(this.offset_date);
        outputSerializedData.writeInt32(this.offset_id);
        outputSerializedData.writeInt32(this.offset_topic);
        outputSerializedData.writeInt32(this.limit);
    }
}
