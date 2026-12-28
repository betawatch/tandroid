// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class p3c extends TLObject {
    public long id;
    public String md5_checksum;
    public String name;
    public int parts;

    public static p3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (p3c) TLObject.TLdeserialize("InputFile", i != -181407105 ? i != -95482955 ? i != 1658620744 ? null : new a4c() : new z3c() : new y3c(), inputSerializedData, i, z);
    }
}
