// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class lic extends TLObject {
    public boolean anonymous;
    public int count;
    public int flags;
    public boolean my;
    public ukc peer_id;
    public boolean top;

    public static lic TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (lic) TLObject.TLdeserialize("MessageReactor", i != -285158328 ? i != 1269016922 ? null : new mic() : new TLRPC.TL_messageReactor_old(), inputSerializedData, i, z);
    }
}
