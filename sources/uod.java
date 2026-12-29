// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uod extends TLMethod {
    public String slug;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        t6d t6dVar;
        if (-1708937439 != i) {
            t6dVar = null;
        } else {
            t6dVar = new t6d();
            t6dVar.entities = new ArrayList<>();
            t6dVar.chats = new ArrayList<>();
            t6dVar.users = new ArrayList<>();
        }
        return (t6d) TLObject.TLdeserialize("account.resolvedBusinessChatLinks", t6dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.resolveBusinessChatLink";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1418913262);
        outputSerializedData.writeString(this.slug);
    }
}
