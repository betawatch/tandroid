// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ldd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static ldd a(InputSerializedData inputSerializedData, int i, boolean z) {
        mdd mddVar;
        if (i == 1146512295) {
            mddVar = new mdd();
        } else if (i != 1640638931) {
            mddVar = null;
        } else {
            ndd nddVar = new ndd();
            nddVar.users = new ArrayList<>();
            mddVar = nddVar;
        }
        return (ldd) TLObject.TLdeserialize("messages.ChatInviteJoinResult", mddVar, inputSerializedData, i, z);
    }
}
