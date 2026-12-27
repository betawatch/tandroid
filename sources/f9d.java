// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f9d extends TLMethod {
    public int add_offset;
    public TLRPC.MessagesFilter filter;
    public int flags;
    public TLRPC.InputPeer from_id;
    public long hash;
    public int limit;
    public int max_date;
    public int max_id;
    public int min_date;
    public int min_id;
    public int offset_id;
    public TLRPC.InputPeer peer;
    public String q;
    public TLRPC.InputPeer saved_peer_id;
    public ArrayList<TLRPC.Reaction> saved_reaction = new ArrayList<>();
    public int top_msg_id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_Messages.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.search";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(703497338);
        int flag = TLObject.setFlag(this.flags, 1, this.from_id != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.saved_peer_id != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.saved_reaction != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.q);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.saved_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.saved_reaction);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.top_msg_id);
        }
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.min_date);
        outputSerializedData.writeInt32(this.max_date);
        outputSerializedData.writeInt32(this.offset_id);
        outputSerializedData.writeInt32(this.add_offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt32(this.max_id);
        outputSerializedData.writeInt32(this.min_id);
        outputSerializedData.writeInt64(this.hash);
    }
}
