// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class d2c extends TLObject {
    public long access_hash;
    public int dc_id;
    public long id;
    public int key_fingerprint;
    public long size;

    public static d2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (d2c) TLObject.TLdeserialize("EncryptedFile", i != -1476358952 ? i != -1038136962 ? i != 1248893260 ? null : new g2c() : new f2c() : new e2c(), inputSerializedData, i, z);
    }
}
