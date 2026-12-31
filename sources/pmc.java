// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class pmc extends TLObject {
    public h4c peer;

    public static pmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (pmc) TLObject.TLdeserialize("PaidReactionPrivacy", i != -596837136 ? i != 520887001 ? i != 543872158 ? null : new rmc() : new qmc() : new smc(), inputSerializedData, i, z);
    }
}
