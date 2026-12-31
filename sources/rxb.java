// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class rxb extends TLObject {
    public int expires;
    public int flags;
    public String token;
    public String url;

    public static rxb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rxb) TLObject.TLdeserialize("ExportedNoPaidMessagesToken", i != -1635682142 ? i != -816773698 ? i != 1767755842 ? null : new sxb() : new TLRPC.TL_exportedNoPaidMessagesToken_layer232() : new TLRPC.TL_exportedNoPaidMessagesToken_legacy(), inputSerializedData, i, z);
    }
}
