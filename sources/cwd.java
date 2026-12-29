// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cwd extends TLMethod {
    public String q;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        iad iadVar;
        if (i == -365775695) {
            iadVar = new iad();
        } else if (i != -352114556) {
            iadVar = null;
        } else {
            had hadVar = new had();
            hadVar.peers = new ArrayList<>();
            hadVar.chats = new ArrayList<>();
            hadVar.users = new ArrayList<>();
            iadVar = hadVar;
        }
        return (gad) TLObject.TLdeserialize("contacts.SponsoredPeers", iadVar, inputSerializedData, i, z);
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
