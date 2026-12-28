// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class htd extends TLMethod {
    public String q;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        o7d o7dVar;
        if (i == -365775695) {
            o7dVar = new o7d();
        } else if (i != -352114556) {
            o7dVar = null;
        } else {
            n7d n7dVar = new n7d();
            n7dVar.peers = new ArrayList<>();
            n7dVar.chats = new ArrayList<>();
            n7dVar.users = new ArrayList<>();
            o7dVar = n7dVar;
        }
        return (m7d) TLObject.TLdeserialize("contacts.SponsoredPeers", o7dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.getSponsoredPeers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1228356717);
        outputSerializedData.writeString(this.q);
    }
}
