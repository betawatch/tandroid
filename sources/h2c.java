// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class h2c extends TLObject {
    public byte[] bytes;
    public int chat_id;
    public int date;
    public d2c file;

    public static h2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (h2c) TLObject.TLdeserialize("EncryptedMessage", i != -317144808 ? i != 594758406 ? null : new j2c() : new i2c(), inputSerializedData, i, z);
    }
}
