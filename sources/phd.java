// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class phd extends TLObject {
    public static phd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (phd) TLObject.TLdeserialize("payments.GiveawayInfo", i != -512366993 ? i != 13456752 ? i != 1130879648 ? null : new qhd() : new TLRPC.TL_payments_giveawayInfoResults_layer186() : new rhd(), inputSerializedData, i, z);
    }
}
