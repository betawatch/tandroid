// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class n9d extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static n9d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        o9d o9dVar;
        if (i == -250687953) {
            o9dVar = new o9d();
        } else if (i != -91752871) {
            o9dVar = i != 500007837 ? null : new TL_chatlists.TL_chatlists_chatlistInvite_layer195();
        } else {
            p9d p9dVar = new p9d();
            p9dVar.missing_peers = new ArrayList<>();
            p9dVar.already_peers = new ArrayList<>();
            p9dVar.chats = new ArrayList<>();
            p9dVar.users = new ArrayList<>();
            o9dVar = p9dVar;
        }
        return (n9d) TLObject.TLdeserialize("chatlists.ChatlistInvite", o9dVar, inputSerializedData, i, z);
    }
}
