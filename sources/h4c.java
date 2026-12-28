// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class h4c extends TLObject {
    public long access_hash;
    public long id;
    public int msg_id;
    public String slug;

    public static h4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (h4c) TLObject.TLdeserialize("InputGroupCall", i != -1945083841 ? i != -659913713 ? i != -33127873 ? null : new k4c() : new i4c() : new j4c(), inputSerializedData, i, z);
    }
}
