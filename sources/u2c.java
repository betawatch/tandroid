// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class u2c extends TLObject {
    public int expires;
    public int flags;
    public String token;
    public String url;

    public static u2c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (u2c) TLObject.TLdeserialize("ExportedNoPaidMessagesToken", i != -1635682142 ? i != -816773698 ? i != 1767755842 ? null : new v2c() : new TLRPC.TL_exportedNoPaidMessagesToken_layer232() : new TLRPC.TL_exportedNoPaidMessagesToken_legacy(), inputSerializedData, i, z);
    }
}
