// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class nic extends TLObject {
    public boolean checkedExpired;
    public int flags;
    public int max_read_id;
    public cic peer;
    public ArrayList<TL_stories.StoryItem> stories = new ArrayList<>();

    public static nic TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (nic) TLObject.TLdeserialize("PeerStories", i != -2045664768 ? i != -1707742823 ? null : new oic() : new TL_stories.TL_peerStories_layer162(), inputSerializedData, i, z);
    }
}
