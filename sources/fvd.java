// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fvd extends TLMethod {
    public m5c chatlist;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        s9d s9dVar;
        if (279670215 != i) {
            s9dVar = null;
        } else {
            s9dVar = new s9d();
            s9dVar.invites = new ArrayList<>();
            s9dVar.chats = new ArrayList<>();
            s9dVar.users = new ArrayList<>();
        }
        return (s9d) TLObject.TLdeserialize("chatlists.exportedInvites", s9dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatlists.getExportedInvites";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-838608253);
        this.chatlist.serializeToStream(outputSerializedData);
    }
}
