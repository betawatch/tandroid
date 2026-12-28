// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class lsc extends TLObject {
    public cic completed_by;
    public int date;
    public int id;

    public static lsc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (lsc) TLObject.TLdeserialize("TodoCompletion", i != 572241380 ? i != 1287725239 ? null : new TLRPC.TL_todoCompletion_layer216() : new msc(), inputSerializedData, i, z);
    }
}
