// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class djc extends TLObject {
    public static djc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 16313608) {
            tLObject = i != 732034510 ? null : new fjc();
        } else {
            ejc ejcVar = new ejc();
            ejcVar.colors = new ArrayList<>();
            tLObject = ejcVar;
        }
        return (djc) TLObject.TLdeserialize("help.PeerColors", tLObject, inputSerializedData, i, z);
    }
}
