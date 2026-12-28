// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fld extends TLMethod {
    public long hash;
    public int limit;
    public String offset;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        b3d b3dVar;
        if (i != -1106673293) {
            b3dVar = i != -535699004 ? null : new d3d();
        } else {
            c3d c3dVar = new c3d();
            c3dVar.themes = new ArrayList<>();
            c3dVar.chats = new ArrayList<>();
            c3dVar.users = new ArrayList<>();
            b3dVar = c3dVar;
        }
        return (b3d) TLObject.TLdeserialize("account.ChatThemes", b3dVar, inputSerializedData, i, z);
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
