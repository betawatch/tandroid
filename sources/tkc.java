// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class tkc extends TLObject {
    public static tkc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1963942446) {
            tLObject = i != 223655517 ? null : new vkc();
        } else {
            ukc ukcVar = new ukc();
            ukcVar.sets = new ArrayList<>();
            tLObject = ukcVar;
        }
        return (tkc) TLObject.TLdeserialize("messages.FoundStickerSets", tLObject, inputSerializedData, i, z);
    }
}
