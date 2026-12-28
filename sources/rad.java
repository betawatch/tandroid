// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class rad extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static rad a(InputSerializedData inputSerializedData, int i, boolean z) {
        sad sadVar;
        if (i == 1146512295) {
            sadVar = new sad();
        } else if (i != 1640638931) {
            sadVar = null;
        } else {
            tad tadVar = new tad();
            tadVar.users = new ArrayList<>();
            sadVar = tadVar;
        }
        return (rad) TLObject.TLdeserialize("messages.ChatInviteJoinResult", sadVar, inputSerializedData, i, z);
    }
}
