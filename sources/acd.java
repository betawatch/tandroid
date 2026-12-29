// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class acd extends TLObject {
    public static acd a(InputSerializedData inputSerializedData, int i, boolean z) {
        acd acdVar;
        if (i != 16313608) {
            acdVar = i != 732034510 ? null : new ccd();
        } else {
            bcd bcdVar = new bcd();
            bcdVar.colors = new ArrayList<>();
            acdVar = bcdVar;
        }
        return (acd) TLObject.TLdeserialize("help.PeerColors", acdVar, inputSerializedData, i, z);
    }
}
