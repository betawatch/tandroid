// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lzc extends rvc {
    public ukc peer;
    public ArrayList<Long> recent_requesters;
    public int requests_pending;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePendingJoinRequests";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
