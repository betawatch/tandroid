// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class t6d extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static t6d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        u6d u6dVar;
        if (i == -250687953) {
            u6dVar = new u6d();
        } else if (i != -91752871) {
            u6dVar = i != 500007837 ? null : new TL_chatlists.TL_chatlists_chatlistInvite_layer195();
        } else {
            v6d v6dVar = new v6d();
            v6dVar.missing_peers = new ArrayList<>();
            v6dVar.already_peers = new ArrayList<>();
            v6dVar.chats = new ArrayList<>();
            v6dVar.users = new ArrayList<>();
            u6dVar = v6dVar;
        }
        return (t6d) TLObject.TLdeserialize("chatlists.ChatlistInvite", u6dVar, inputSerializedData, i, z);
    }
}
