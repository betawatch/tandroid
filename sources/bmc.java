// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class bmc extends TLObject {
    public int date;
    public TLRPC.EncryptedFile file;

    public static bmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (bmc) TLObject.TLdeserialize("messages.SentEncryptedMessage", i != -1802240206 ? i != 1443858741 ? null : new dmc() : new cmc(), inputSerializedData, i, z);
    }
}
