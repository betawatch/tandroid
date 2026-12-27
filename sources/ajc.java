// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ajc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static ajc a(InputSerializedData inputSerializedData, int i, boolean z) {
        cjc cjcVar;
        if (i == 639736408) {
            cjc cjcVar2 = new cjc();
            cjcVar2.colors = new ArrayList<>();
            cjcVar = cjcVar2;
        } else if (i != 1987928555) {
            cjcVar = null;
        } else {
            bjc bjcVar = new bjc();
            bjcVar.palette_colors = new ArrayList<>();
            bjcVar.bg_colors = new ArrayList<>();
            bjcVar.story_colors = new ArrayList<>();
            cjcVar = bjcVar;
        }
        return (ajc) TLObject.TLdeserialize("help.PeerColorSet", cjcVar, inputSerializedData, i, z);
    }
}
