// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class thc extends TLObject {
    public static thc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1707242387) {
            tLObject = i != -199313886 ? null : new vhc();
        } else {
            uhc uhcVar = new uhc();
            uhcVar.themes = new ArrayList<>();
            tLObject = uhcVar;
        }
        return (thc) TLObject.TLdeserialize("account.Themes", tLObject, inputSerializedData, i, z);
    }
}
