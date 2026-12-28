// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class e6c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static e6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (e6c) TLObject.TLdeserialize("InputPhoto", i != 483901197 ? i != 1001634122 ? null : new f6c((byte) 0) : new f6c((byte) 1), inputSerializedData, i, z);
    }
}
