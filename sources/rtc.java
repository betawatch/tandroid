// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class rtc extends TLObject {
    public static rtc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rtc) TLObject.TLdeserialize("SecurePlainData", i != 569137759 ? i != 2103482845 ? null : new ttc() : new stc(), inputSerializedData, i, z);
    }
}
