// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class dcd extends TLObject {
    public static dcd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (dcd) TLObject.TLdeserialize("help.PromoData", i != -1942390465 ? i != -1728664459 ? i != 145021050 ? null : new ecd() : new fcd() : new TLRPC.TL_help_promoData_layer202(), inputSerializedData, i, z);
    }
}
