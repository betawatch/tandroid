// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class egd extends TLObject {
    public static egd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (egd) TLObject.TLdeserialize("auth.Authorization", i != 782418132 ? i != 872119224 ? i != 1148485274 ? null : new ggd() : new hgd() : new fgd(), inputSerializedData, i, z);
    }
}
