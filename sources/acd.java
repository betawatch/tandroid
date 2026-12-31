// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class acd extends TLObject {
    public static acd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (acd) TLObject.TLdeserialize("WalletState", i != -1782238101 ? i != -1665551636 ? null : new ccd() : new bcd(), inputSerializedData, i, z);
    }
}
