// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class evc extends TLObject {
    public ukc completed_by;
    public int date;
    public int id;

    public static evc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (evc) TLObject.TLdeserialize("TodoCompletion", i != 572241380 ? i != 1287725239 ? null : new TLRPC.TL_todoCompletion_layer216() : new fvc(), inputSerializedData, i, z);
    }
}
