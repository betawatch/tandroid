// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class g9d extends TLObject {
    public static g9d a(InputSerializedData inputSerializedData, int i, boolean z) {
        g9d g9dVar;
        if (i != 16313608) {
            g9dVar = i != 732034510 ? null : new i9d();
        } else {
            h9d h9dVar = new h9d();
            h9dVar.colors = new ArrayList<>();
            g9dVar = h9dVar;
        }
        return (g9d) TLObject.TLdeserialize("help.PeerColors", g9dVar, inputSerializedData, i, z);
    }
}
