// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ogd extends TLObject {
    public int date;
    public d2c file;

    public static ogd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ogd) TLObject.TLdeserialize("messages.SentEncryptedMessage", i != -1802240206 ? i != 1443858741 ? null : new pgd((byte) 1) : new pgd((byte) 0), inputSerializedData, i, z);
    }
}
