// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a6e extends TLMethod {
    public int add_offset;
    public int filter_id;
    private int flags;
    public long hash;
    public int limit;
    public zxb max_position;
    public zxb min_position;
    public zxb offset_position;
    public boolean offset_to_max_read;
    public byb settings;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1250931436) {
            tLObject = i != -945711390 ? null : new vid();
        } else {
            uid uidVar = new uid();
            uidVar.messages = new ArrayList<>();
            uidVar.chats = new ArrayList<>();
            uidVar.users = new ArrayList<>();
            tLObject = uidVar;
        }
        return (tid) TLObject.TLdeserialize("feed.FeedMessages", tLObject, inputSerializedData, i, z);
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
