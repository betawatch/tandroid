// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class uad extends TLObject {
    public ArrayList<tub> chats = new ArrayList<>();
    public int count;

    public static uad a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (uad) TLObject.TLdeserialize("messages.Chats", i != -1663561404 ? i != 1694474197 ? null : new vad() : new wad(), inputSerializedData, i, z);
    }
}
