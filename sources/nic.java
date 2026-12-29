// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class nic extends TLObject {
    public long channel_id;
    public boolean comments;
    public int flags;
    public int max_id;
    public int read_max_id;
    public ArrayList<ukc> recent_repliers = new ArrayList<>();
    public int replies;
    public int replies_pts;

    public static nic a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (nic) TLObject.TLdeserialize("MessageReplies", i != -2083123262 ? i != 1093204652 ? null : new pic() : new oic(), inputSerializedData, i, z);
    }
}
