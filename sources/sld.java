// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class sld extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static sld a(InputSerializedData inputSerializedData, int i, boolean z) {
        tld tldVar;
        if (i == 1146512295) {
            tldVar = new tld();
        } else if (i != 1640638931) {
            tldVar = null;
        } else {
            uld uldVar = new uld();
            uldVar.users = new ArrayList<>();
            tldVar = uldVar;
        }
        return (sld) TLObject.TLdeserialize("messages.ChatInviteJoinResult", tldVar, inputSerializedData, i, z);
    }
}
