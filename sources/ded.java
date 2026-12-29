// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ded extends TLObject {
    public static ded a(InputSerializedData inputSerializedData, int i, boolean z) {
        ded dedVar;
        if (i != 1155883043) {
            dedVar = i != 1508266805 ? null : new fed();
        } else {
            eed eedVar = new eed();
            eedVar.params = new ArrayList<>();
            dedVar = eedVar;
        }
        return (ded) TLObject.TLdeserialize("messages.EmojiGameInfo", dedVar, inputSerializedData, i, z);
    }
}
