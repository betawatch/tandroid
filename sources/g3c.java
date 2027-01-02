// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class g3c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static g3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (g3c) TLObject.TLdeserialize("InputPhoto", i != 483901197 ? i != 1001634122 ? null : new h3c((byte) 0) : new h3c((byte) 1), inputSerializedData, i, z);
    }
}
