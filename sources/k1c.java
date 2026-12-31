// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class k1c extends TLObject {
    public long id;
    public String md5_checksum;
    public String name;
    public int parts;

    public static k1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (k1c) TLObject.TLdeserialize("InputFile", i != -181407105 ? i != -95482955 ? i != 1658620744 ? null : new v1c() : new u1c() : new t1c(), inputSerializedData, i, z);
    }
}
