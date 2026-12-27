// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g6d extends TLMethod {
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ilc ilcVar;
        if (i != -963811691) {
            ilcVar = i != 1603398491 ? null : new klc();
        } else {
            jlc jlcVar = new jlc();
            jlcVar.quick_replies = new ArrayList<>();
            jlcVar.messages = new ArrayList<>();
            jlcVar.chats = new ArrayList<>();
            jlcVar.users = new ArrayList<>();
            ilcVar = jlcVar;
        }
        return (ilc) TLObject.TLdeserialize("messages.QuickReplies", ilcVar, inputSerializedData, i, z);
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
