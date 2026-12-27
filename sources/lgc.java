// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class lgc extends TLObject {
    public static lgc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1707242387) {
            tLObject = i != -199313886 ? null : new ngc();
        } else {
            mgc mgcVar = new mgc();
            mgcVar.themes = new ArrayList<>();
            tLObject = mgcVar;
        }
        return (lgc) TLObject.TLdeserialize("account.Themes", tLObject, inputSerializedData, i, z);
    }
}
