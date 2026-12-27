// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class dlc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static dlc a(InputSerializedData inputSerializedData, int i, boolean z) {
        elc elcVar;
        if (i == 1146512295) {
            elcVar = new elc();
        } else if (i != 1640638931) {
            elcVar = null;
        } else {
            flc flcVar = new flc();
            flcVar.users = new ArrayList<>();
            elcVar = flcVar;
        }
        return (dlc) TLObject.TLdeserialize("messages.ChatInviteJoinResult", elcVar, inputSerializedData, i, z);
    }
}
