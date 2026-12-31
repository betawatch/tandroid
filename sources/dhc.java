// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class dhc extends TLObject {
    public boolean anonymous;
    public int count;
    public int flags;
    public boolean my;
    public bnc peer_id;
    public boolean top;

    public static dhc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (dhc) TLObject.TLdeserialize("MessageReactor", i != -285158328 ? i != 1269016922 ? null : new ehc() : new TLRPC.TL_messageReactor_old(), inputSerializedData, i, z);
    }
}
