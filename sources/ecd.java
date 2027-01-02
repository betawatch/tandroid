// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ecd extends TLObject {
    public static ecd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ecd) TLObject.TLdeserialize("WalletState", i != -1782238101 ? i != -1665551636 ? null : new gcd() : new fcd(), inputSerializedData, i, z);
    }
}
