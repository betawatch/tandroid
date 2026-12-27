// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class glc extends TLObject {
    public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
    public int count;

    public static glc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (glc) TLObject.TLdeserialize("messages.Chats", i != -1663561404 ? i != 1694474197 ? null : new hlc() : new ilc(), inputSerializedData, i, z);
    }
}
