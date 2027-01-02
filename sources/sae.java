// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sae extends TLMethod {
    public Boolean closed;
    private int flags;
    public Long icon_emoji_id;
    public int limit;
    public int offset_date;
    public int offset_id;
    public int offset_topic;
    public r2c peer;
    public String q;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (gnd) TLObject.TLdeserialize("messages.forumTopics", -1446089067 != i ? null : new gnd(), inputSerializedData, i, z);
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
