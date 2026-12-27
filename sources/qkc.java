// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class qkc extends TLObject {
    public static qkc a(InputSerializedData inputSerializedData, int i, boolean z) {
        qkc qkcVar;
        if (i != -1103615738) {
            qkcVar = i != -958657434 ? null : new skc();
        } else {
            rkc rkcVar = new rkc();
            rkcVar.sets = new ArrayList<>();
            rkcVar.unread = new ArrayList<>();
            qkcVar = rkcVar;
        }
        return (qkc) TLObject.TLdeserialize("messages.FeaturedStickers", qkcVar, inputSerializedData, i, z);
    }
}
