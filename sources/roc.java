// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class roc extends TLObject {
    public ukc peer;
    public boolean pinned;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int top_message;
    public int unread_count;
    public int unread_reactions_count;

    public static roc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (roc) TLObject.TLdeserialize("SavedDialog", i != -1115174036 ? i != 1681948327 ? null : new soc() : new toc(), inputSerializedData, i, z);
    }
}
