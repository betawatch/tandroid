// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t2e extends TLMethod {
    public ArrayList<g6c> admins = new ArrayList<>();
    public hyb channel;
    public vkb events_filter;
    public int flags;
    public int limit;
    public long max_id;
    public long min_id;
    public String q;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ihd ihdVar;
        if (-309659827 != i) {
            ihdVar = null;
        } else {
            ihdVar = new ihd();
            ihdVar.events = new ArrayList<>();
            ihdVar.chats = new ArrayList<>();
            ihdVar.users = new ArrayList<>();
        }
        return (ihd) TLObject.TLdeserialize("channels.adminLogResults", ihdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "channels.getAdminLog";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(870184064);
        int flag = TLObject.setFlag(this.flags, 1, this.events_filter != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.q);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.events_filter.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.admins);
        }
        outputSerializedData.writeInt64(this.max_id);
        outputSerializedData.writeInt64(this.min_id);
        outputSerializedData.writeInt32(this.limit);
    }
}
