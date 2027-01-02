// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j5e extends TLMethod {
    public String q;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        pid pidVar;
        if (i == -365775695) {
            pidVar = new pid();
        } else if (i != -352114556) {
            pidVar = null;
        } else {
            oid oidVar = new oid();
            oidVar.peers = new ArrayList<>();
            oidVar.chats = new ArrayList<>();
            oidVar.users = new ArrayList<>();
            pidVar = oidVar;
        }
        return (nid) TLObject.TLdeserialize("contacts.SponsoredPeers", pidVar, inputSerializedData, i, z);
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
