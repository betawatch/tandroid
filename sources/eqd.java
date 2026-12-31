// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class eqd extends TLObject {
    public static eqd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (eqd) TLObject.TLdeserialize("payments.GiveawayInfo", i != -512366993 ? i != 13456752 ? i != 1130879648 ? null : new fqd() : new TLRPC.TL_payments_giveawayInfoResults_layer186() : new gqd(), inputSerializedData, i, z);
    }
}
