// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qdc extends x9c {
    public TLRPC.Peer peer;
    public ArrayList<Long> recent_requesters;
    public int requests_pending;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePendingJoinRequests";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.requests_pending = inputSerializedData.readInt32(z);
        this.recent_requesters = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1885586395);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.requests_pending);
        Vector.serializeLong(outputSerializedData, this.recent_requesters);
    }
}
