// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class odd extends TLObject {
    public ArrayList<bxb> chats = new ArrayList<>();
    public int count;

    public static odd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (odd) TLObject.TLdeserialize("messages.Chats", i != -1663561404 ? i != 1694474197 ? null : new pdd() : new qdd(), inputSerializedData, i, z);
    }
}
