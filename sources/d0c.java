// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class d0c extends TLObject {
    public int expires;
    public int flags;
    public String token;
    public String url;

    public static d0c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (d0c) TLObject.TLdeserialize("ExportedNoPaidMessagesToken", i != -1635682142 ? i != -816773698 ? i != 1767755842 ? null : new e0c() : new TLRPC.TL_exportedNoPaidMessagesToken_layer232() : new TLRPC.TL_exportedNoPaidMessagesToken_legacy(), inputSerializedData, i, z);
    }
}
