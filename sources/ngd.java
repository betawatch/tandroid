// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ngd extends TLObject {
    public igd next_type;
    public String phone_code_hash;
    public int timeout;
    public ogd type;

    public static ngd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ngd) TLObject.TLdeserialize("auth.SentCode", i != -125665601 ? i != 596704836 ? i != 1577067778 ? null : new ahd() : new chd() : new bhd(), inputSerializedData, i, z);
    }
}
