// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class c1c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static c1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (c1c) TLObject.TLdeserialize("InputDocument", i != 448771445 ? i != 1928391342 ? null : new d1c((byte) 1) : new d1c((byte) 0), inputSerializedData, i, z);
    }
}
