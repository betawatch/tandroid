// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oyc extends TLMethod {
    public ArrayList<TLRPC.InputUser> admins = new ArrayList<>();
    public TLRPC.InputChannel channel;
    public z1c events_filter;
    public int flags;
    public int limit;
    public long max_id;
    public long min_id;
    public String q;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        nic nicVar;
        if (-309659827 != i) {
            nicVar = null;
        } else {
            nicVar = new nic();
            nicVar.events = new ArrayList<>();
            nicVar.chats = new ArrayList<>();
            nicVar.users = new ArrayList<>();
        }
        return (nic) TLObject.TLdeserialize("channels.adminLogResults", nicVar, inputSerializedData, i, z);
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
