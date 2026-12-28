// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rqd extends TLMethod {
    public ArrayList<b9c> admins = new ArrayList<>();
    public h2c channel;
    public hub events_filter;
    public int flags;
    public int limit;
    public long max_id;
    public long min_id;
    public String q;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        j6d j6dVar;
        if (-309659827 != i) {
            j6dVar = null;
        } else {
            j6dVar = new j6d();
            j6dVar.events = new ArrayList<>();
            j6dVar.chats = new ArrayList<>();
            j6dVar.users = new ArrayList<>();
        }
        return (j6d) TLObject.TLdeserialize("channels.adminLogResults", j6dVar, inputSerializedData, i, z);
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
