// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class c8d extends TLObject {
    public static c8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -323604576) {
            tLObject = i != 2043617685 ? null : new e8d();
        } else {
            d8d d8dVar = new d8d();
            d8dVar.categories = new ArrayList<>();
            d8dVar.selected = new ArrayList<>();
            tLObject = d8dVar;
        }
        return (c8d) TLObject.TLdeserialize("feed.InterestCategories", tLObject, inputSerializedData, i, z);
    }
}
