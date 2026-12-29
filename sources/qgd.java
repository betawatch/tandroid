// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class qgd extends TLObject {
    public int first_after_posts;
    public int flags;
    public int posts_between;
    public ArrayList<trc> messages = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    public static qgd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qgd) TLObject.TLdeserialize("messages.SponsoredMessages", i != -1700475233 ? i != -2464403 ? i != 406407439 ? null : new sgd() : new tgd() : new rgd(), inputSerializedData, i, z);
    }
}
