// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class hjd extends TLObject {
    public static hjd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (hjd) TLObject.TLdeserialize("help.AppConfig", i != -585598930 ? i != 2094949405 ? null : new jjd() : new ijd(), inputSerializedData, i, z);
    }
}
