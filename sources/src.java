// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class src extends TLMethod {
    public long hash;
    public int limit;
    public String offset;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1106673293) {
            tLObject = i != -535699004 ? null : new qfc();
        } else {
            pfc pfcVar = new pfc();
            pfcVar.themes = new ArrayList<>();
            pfcVar.chats = new ArrayList<>();
            pfcVar.users = new ArrayList<>();
            tLObject = pfcVar;
        }
        return (ofc) TLObject.TLdeserialize("account.ChatThemes", tLObject, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.getUniqueGiftChatThemes";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-466818615);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }
}
