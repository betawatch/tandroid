// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class tfc extends TLObject {
    public boolean anonymous;
    public int count;
    public int flags;
    public boolean my;
    public cic peer_id;
    public boolean top;

    public static tfc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (tfc) TLObject.TLdeserialize("MessageReactor", i != -285158328 ? i != 1269016922 ? null : new ufc() : new TLRPC.TL_messageReactor_old(), inputSerializedData, i, z);
    }
}
