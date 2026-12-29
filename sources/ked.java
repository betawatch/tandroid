// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ked extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static ked a(InputSerializedData inputSerializedData, int i, boolean z) {
        led ledVar;
        if (i == 410107472) {
            led ledVar2 = new led();
            ledVar2.users = new ArrayList<>();
            ledVar = ledVar2;
        } else if (i != 572915951) {
            ledVar = null;
        } else {
            med medVar = new med();
            medVar.users = new ArrayList<>();
            ledVar = medVar;
        }
        return (ked) TLObject.TLdeserialize("messages.ExportedChatInvite", ledVar, inputSerializedData, i, z);
    }
}
