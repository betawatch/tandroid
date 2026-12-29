// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class d6d extends TLObject {
    public long hash;
    public ArrayList<TLRPC.EmojiStatus> statuses = new ArrayList<>();

    public static d6d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (d6d) TLObject.TLdeserialize("account.EmojiStatuses", i != -1866176559 ? i != -796072379 ? null : new f6d() : new e6d(), inputSerializedData, i, z);
    }
}
