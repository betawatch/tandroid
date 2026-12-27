// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class jnc extends TLObject {
    public int date;
    public TLRPC.EncryptedFile file;

    public static jnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (jnc) TLObject.TLdeserialize("messages.SentEncryptedMessage", i != -1802240206 ? i != 1443858741 ? null : new lnc() : new knc(), inputSerializedData, i, z);
    }
}
