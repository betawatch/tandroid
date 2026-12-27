// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s0d extends TLMethod {
    public int add_offset;
    public int filter_id;
    private int flags;
    public long hash;
    public int limit;
    public a2c max_position;
    public a2c min_position;
    public a2c offset_position;
    public boolean offset_to_max_read;
    public TL_feed.FeedSourcesSettings settings;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        lic licVar;
        if (i != -1250931436) {
            licVar = i != -945711390 ? null : new nic();
        } else {
            mic micVar = new mic();
            micVar.messages = new ArrayList<>();
            micVar.chats = new ArrayList<>();
            micVar.users = new ArrayList<>();
            licVar = micVar;
        }
        return (lic) TLObject.TLdeserialize("feed.FeedMessages", licVar, inputSerializedData, i, z);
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
