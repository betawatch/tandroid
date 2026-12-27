// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e1d extends TLMethod {
    public String q;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ljc ljcVar;
        if (i == -365775695) {
            ljcVar = new ljc();
        } else if (i != -352114556) {
            ljcVar = null;
        } else {
            kjc kjcVar = new kjc();
            kjcVar.peers = new ArrayList<>();
            kjcVar.chats = new ArrayList<>();
            kjcVar.users = new ArrayList<>();
            ljcVar = kjcVar;
        }
        return (jjc) TLObject.TLdeserialize("contacts.SponsoredPeers", ljcVar, inputSerializedData, i, z);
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
