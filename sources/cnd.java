// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class cnd extends TLObject {
    public static cnd a(InputSerializedData inputSerializedData, int i, boolean z) {
        cnd cndVar;
        if (i != -1963942446) {
            cndVar = i != 223655517 ? null : new end();
        } else {
            dnd dndVar = new dnd();
            dndVar.sets = new ArrayList<>();
            cndVar = dndVar;
        }
        return (cnd) TLObject.TLdeserialize("messages.FoundStickerSets", cndVar, inputSerializedData, i, z);
    }
}
