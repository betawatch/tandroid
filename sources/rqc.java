// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class rqc extends TLObject {
    public boolean chosen;
    public int chosen_order;
    public int count;
    public int flags;
    public int lastDrawnPosition;
    public qqc reaction;

    public static rqc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rqc) TLObject.TLdeserialize("ReactionCount", i != -1546531968 ? i != 1873957073 ? null : new TLRPC.TL_reactionCount_layer144() : new sqc(), inputSerializedData, i, z);
    }
}
