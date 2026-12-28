// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class swc extends zsc {
    public cic peer;
    public ArrayList<Long> recent_requesters;
    public int requests_pending;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePendingJoinRequests";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
