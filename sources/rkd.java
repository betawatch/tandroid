// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class rkd extends TLObject {
    public int count;
    public int flags;
    public int forwards_count;
    public int reactions_count;
    public int views_count;
    public ArrayList<ruc> views = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();
    public String next_offset = "";

    public static rkd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rkd) TLObject.TLdeserialize("stories.StoryViewsList", i != 1189722604 ? i != 1507299269 ? null : new skd() : new TL_stories.TL_storyViewsList_layer167(), inputSerializedData, i, z);
    }
}
