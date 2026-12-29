// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class g6c extends TLObject {
    public long id;
    public String md5_checksum;
    public String name;
    public int parts;

    public static g6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (g6c) TLObject.TLdeserialize("InputFile", i != -181407105 ? i != -95482955 ? i != 1658620744 ? null : new r6c() : new q6c() : new p6c(), inputSerializedData, i, z);
    }
}
