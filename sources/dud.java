// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dud extends TLMethod {
    public int add_offset;
    public int filter_id;
    private int flags;
    public long hash;
    public int limit;
    public l0c max_position;
    public l0c min_position;
    public l0c offset_position;
    public boolean offset_to_max_read;
    public n0c settings;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        w7d w7dVar;
        if (i != -1250931436) {
            w7dVar = i != -945711390 ? null : new y7d();
        } else {
            x7d x7dVar = new x7d();
            x7dVar.messages = new ArrayList<>();
            x7dVar.chats = new ArrayList<>();
            x7dVar.users = new ArrayList<>();
            w7dVar = x7dVar;
        }
        return (w7d) TLObject.TLdeserialize("feed.FeedMessages", w7dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "feed.getFeed";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1679650959);
        int flag = TLObject.setFlag(this.flags, 8, this.offset_to_max_read);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.settings != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.offset_position != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2, this.max_position != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4, this.min_position != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt32(this.filter_id);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.settings.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.offset_position.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.add_offset);
        outputSerializedData.writeInt32(this.limit);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.max_position.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.min_position.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.hash);
    }
}
