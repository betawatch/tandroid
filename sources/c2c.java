// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class c2c extends TLObject {
    public long access_hash;
    public long id;
    public int msg_id;
    public String slug;

    public static c2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (c2c) TLObject.TLdeserialize("InputGroupCall", i != -1945083841 ? i != -659913713 ? i != -33127873 ? null : new f2c() : new d2c() : new e2c(), inputSerializedData, i, z);
    }
}
