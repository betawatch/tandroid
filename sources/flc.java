// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class flc extends TLObject {
    public boolean checkedExpired;
    public int flags;
    public int max_read_id;
    public ukc peer;
    public ArrayList<TL_stories.StoryItem> stories = new ArrayList<>();

    public static flc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (flc) TLObject.TLdeserialize("PeerStories", i != -2045664768 ? i != -1707742823 ? null : new glc() : new TL_stories.TL_peerStories_layer162(), inputSerializedData, i, z);
    }
}
