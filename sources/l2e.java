// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l2e extends TLMethod {
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        rfd rfdVar;
        if (i != -963811691) {
            rfdVar = i != 1603398491 ? null : new tfd();
        } else {
            sfd sfdVar = new sfd();
            sfdVar.quick_replies = new ArrayList<>();
            sfdVar.messages = new ArrayList<>();
            sfdVar.chats = new ArrayList<>();
            sfdVar.users = new ArrayList<>();
            rfdVar = sfdVar;
        }
        return (rfd) TLObject.TLdeserialize("messages.QuickReplies", rfdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getQuickReplies";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-729550168);
        outputSerializedData.writeInt64(this.hash);
    }
}
