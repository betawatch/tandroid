// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class lkc extends TLObject {
    public static lkc a(InputSerializedData inputSerializedData, int i, boolean z) {
        lkc lkcVar;
        if (i != 16313608) {
            lkcVar = i != 732034510 ? null : new nkc();
        } else {
            mkc mkcVar = new mkc();
            mkcVar.colors = new ArrayList<>();
            lkcVar = mkcVar;
        }
        return (lkc) TLObject.TLdeserialize("help.PeerColors", lkcVar, inputSerializedData, i, z);
    }
}
