// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class m4d extends TLObject {
    public static m4d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1707242387) {
            tLObject = i != -199313886 ? null : new o4d();
        } else {
            n4d n4dVar = new n4d();
            n4dVar.themes = new ArrayList<>();
            tLObject = n4dVar;
        }
        return (m4d) TLObject.TLdeserialize("account.Themes", tLObject, inputSerializedData, i, z);
    }
}
