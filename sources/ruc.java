// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ruc extends TLObject {
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public int date;
    public TLRPC.Message message;
    public ukc peer_id;
    public TLRPC.Reaction reaction;
    public TL_stories.StoryItem story;
    public long user_id;

    public static ruc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ruc) TLObject.TLdeserialize("StoryView", i != -1870436597 ? i != -1329730875 ? i != -1116418231 ? null : new uuc() : new suc() : new tuc(), inputSerializedData, i, z);
    }
}
