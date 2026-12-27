// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class rlc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static rlc a(InputSerializedData inputSerializedData, int i, boolean z) {
        slc slcVar;
        if (i == 410107472) {
            slc slcVar2 = new slc();
            slcVar2.users = new ArrayList<>();
            slcVar = slcVar2;
        } else if (i != 572915951) {
            slcVar = null;
        } else {
            tlc tlcVar = new tlc();
            tlcVar.users = new ArrayList<>();
            slcVar = tlcVar;
        }
        return (rlc) TLObject.TLdeserialize("messages.ExportedChatInvite", slcVar, inputSerializedData, i, z);
    }
}
