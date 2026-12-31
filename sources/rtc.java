// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class rtc extends TLObject {
    public static rtc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rtc) TLObject.TLdeserialize("SecureFile", i != -534283678 ? i != 1679398724 ? i != 2097791614 ? null : new stc() : new ttc() : new utc(), inputSerializedData, i, z);
    }
}
