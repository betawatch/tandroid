// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class d9d extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static d9d a(InputSerializedData inputSerializedData, int i, boolean z) {
        f9d f9dVar;
        if (i == 639736408) {
            f9d f9dVar2 = new f9d();
            f9dVar2.colors = new ArrayList<>();
            f9dVar = f9dVar2;
        } else if (i != 1987928555) {
            f9dVar = null;
        } else {
            e9d e9dVar = new e9d();
            e9dVar.palette_colors = new ArrayList<>();
            e9dVar.bg_colors = new ArrayList<>();
            e9dVar.story_colors = new ArrayList<>();
            f9dVar = e9dVar;
        }
        return (d9d) TLObject.TLdeserialize("help.PeerColorSet", f9dVar, inputSerializedData, i, z);
    }
}
