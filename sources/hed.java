// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class hed extends TLObject {
    public static hed a(InputSerializedData inputSerializedData, int i, boolean z) {
        hed hedVar;
        if (i != -2011186869) {
            hedVar = i != 1874111879 ? null : new jed();
        } else {
            ied iedVar = new ied();
            iedVar.groups = new ArrayList<>();
            hedVar = iedVar;
        }
        return (hed) TLObject.TLdeserialize("messages.EmojiGroups", hedVar, inputSerializedData, i, z);
    }
}
