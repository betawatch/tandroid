// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class jkc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static jkc a(InputSerializedData inputSerializedData, int i, boolean z) {
        kkc kkcVar;
        if (i == 410107472) {
            kkc kkcVar2 = new kkc();
            kkcVar2.users = new ArrayList<>();
            kkcVar = kkcVar2;
        } else if (i != 572915951) {
            kkcVar = null;
        } else {
            lkc lkcVar = new lkc();
            lkcVar.users = new ArrayList<>();
            kkcVar = lkcVar;
        }
        return (jkc) TLObject.TLdeserialize("messages.ExportedChatInvite", kkcVar, inputSerializedData, i, z);
    }
}
