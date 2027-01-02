// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class qub extends TLObject {
    public long access_hash;
    public int dc_id;
    public long id;
    public int key_fingerprint;
    public long size;

    public static qub a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qub) TLObject.TLdeserialize("EncryptedFile", i != -1476358952 ? i != -1038136962 ? i != 1248893260 ? null : new tub() : new sub() : new rub(), inputSerializedData, i, z);
    }
}
