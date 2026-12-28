// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class h3c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static h3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (h3c) TLObject.TLdeserialize("InputDocument", i != 448771445 ? i != 1928391342 ? null : new i3c((byte) 1) : new i3c((byte) 0), inputSerializedData, i, z);
    }
}
