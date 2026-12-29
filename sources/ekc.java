// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ekc extends TLObject {
    public boolean checkbox;
    public boolean checked;
    public int flags;
    public String num;
    public int value;

    public static ekc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject fkcVar;
        switch (i) {
            case fkc.constructor /* -1879910928 */:
                fkcVar = new fkc();
                break;
            case TL_iv.TL_pageListOrderedItemBlocks_layer226.constructor /* -1730311882 */:
                fkcVar = new TL_iv.TL_pageListOrderedItemBlocks_layer226();
                break;
            case gkc.constructor /* 352522633 */:
                fkcVar = new gkc();
                break;
            case TL_iv.TL_pageListOrderedItemText_layer226.constructor /* 1577484359 */:
                fkcVar = new TL_iv.TL_pageListOrderedItemText_layer226();
                break;
            default:
                fkcVar = null;
                break;
        }
        return (ekc) TLObject.TLdeserialize("PageListOrderedItem", fkcVar, inputSerializedData, i, z);
    }
}
