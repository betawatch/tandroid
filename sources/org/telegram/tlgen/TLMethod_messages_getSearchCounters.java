package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class TLMethod_messages_getSearchCounters extends TLMethod<Vector<TLRPC.TL_messages_searchCounter>> {
    public ArrayList<TLRPC.MessagesFilter> filters = new ArrayList<>();
    public int flags;
    public TLRPC.InputPeer peer;
    public TLRPC.InputPeer saved_peer_id;
    public int top_msg_id;

    @Override // org.telegram.tgnet.TLMethod
    public Vector<TLRPC.TL_messages_searchCounter> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new stb((byte) 0));
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(465367808);
        int flag = TLObject.setFlag(this.flags, 4, this.saved_peer_id != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.saved_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.top_msg_id);
        }
        Vector.serialize(outputSerializedData, this.filters);
    }
}
