// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ikc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static ikc a(InputSerializedData inputSerializedData, int i, boolean z) {
        kkc kkcVar;
        if (i == 639736408) {
            kkc kkcVar2 = new kkc();
            kkcVar2.colors = new ArrayList<>();
            kkcVar = kkcVar2;
        } else if (i != 1987928555) {
            kkcVar = null;
        } else {
            jkc jkcVar = new jkc();
            jkcVar.palette_colors = new ArrayList<>();
            jkcVar.bg_colors = new ArrayList<>();
            jkcVar.story_colors = new ArrayList<>();
            kkcVar = jkcVar;
        }
        return (ikc) TLObject.TLdeserialize("help.PeerColorSet", kkcVar, inputSerializedData, i, z);
    }
}
