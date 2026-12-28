// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class r5d extends TLObject {
    public m5d next_type;
    public String phone_code_hash;
    public int timeout;
    public s5d type;

    public static r5d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (r5d) TLObject.TLdeserialize("auth.SentCode", i != -125665601 ? i != 596704836 ? i != 1577067778 ? null : new e6d() : new g6d() : new f6d(), inputSerializedData, i, z);
    }
}
