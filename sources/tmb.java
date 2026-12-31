// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class tmb extends TLObject {
    public static tmb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (tmb) TLObject.TLdeserialize("BotMenuButton", i != -944407322 ? i != 1113113093 ? i != 1966318984 ? null : new vmb((byte) 1) : new vmb((byte) 0) : new umb(), inputSerializedData, i, z);
    }
}
