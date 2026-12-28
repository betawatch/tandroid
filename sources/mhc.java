// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class mhc extends TLObject {
    public boolean checkbox;
    public boolean checked;
    public int flags;
    public String num;
    public int value;

    public static mhc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject nhcVar;
        switch (i) {
            case nhc.constructor /* -1879910928 */:
                nhcVar = new nhc();
                break;
            case TL_iv.TL_pageListOrderedItemBlocks_layer226.constructor /* -1730311882 */:
                nhcVar = new TL_iv.TL_pageListOrderedItemBlocks_layer226();
                break;
            case ohc.constructor /* 352522633 */:
                nhcVar = new ohc();
                break;
            case TL_iv.TL_pageListOrderedItemText_layer226.constructor /* 1577484359 */:
                nhcVar = new TL_iv.TL_pageListOrderedItemText_layer226();
                break;
            default:
                nhcVar = null;
                break;
        }
        return (mhc) TLObject.TLdeserialize("PageListOrderedItem", nhcVar, inputSerializedData, i, z);
    }
}
