// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jqd extends TLObject {
    public static jqd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (jqd) TLObject.TLdeserialize("payments.GiveawayInfo", i != -512366993 ? i != 13456752 ? i != 1130879648 ? null : new kqd() : new TLRPC.TL_payments_giveawayInfoResults_layer186() : new lqd(), inputSerializedData, i, z);
    }
}
