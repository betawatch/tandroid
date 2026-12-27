// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class bmc extends TLObject {
    public static bmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1963942446) {
            tLObject = i != 223655517 ? null : new dmc();
        } else {
            cmc cmcVar = new cmc();
            cmcVar.sets = new ArrayList<>();
            tLObject = cmcVar;
        }
        return (bmc) TLObject.TLdeserialize("messages.FoundStickerSets", tLObject, inputSerializedData, i, z);
    }
}
