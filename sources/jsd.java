// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jsd extends TLMethod {
    public v2c chatlist;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        w6d w6dVar;
        if (-1816295539 != i) {
            w6dVar = null;
        } else {
            w6dVar = new w6d();
            w6dVar.missing_peers = new ArrayList<>();
            w6dVar.chats = new ArrayList<>();
            w6dVar.users = new ArrayList<>();
        }
        return (w6d) TLObject.TLdeserialize("chatlists.chatlistUpdates", w6dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatlists.getChatlistUpdates";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1992190687);
        this.chatlist.serializeToStream(outputSerializedData);
    }
}
