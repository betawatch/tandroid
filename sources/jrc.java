// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class jrc extends TLObject {
    public static jrc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1427448608) {
            tLObject = i != 2050977279 ? null : new lrc();
        } else {
            krc krcVar = new krc();
            krcVar.backdrops = new ArrayList<>();
            tLObject = krcVar;
        }
        return (jrc) TLObject.TLdeserialize("ShareThemeBackdrops", tLObject, inputSerializedData, i, z);
    }
}
