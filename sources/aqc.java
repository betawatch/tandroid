// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class aqc extends TLObject {
    public boolean chosen;
    public int chosen_order;
    public int count;
    public int flags;
    public int lastDrawnPosition;
    public zpc reaction;

    public static aqc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (aqc) TLObject.TLdeserialize("ReactionCount", i != -1546531968 ? i != 1873957073 ? null : new TLRPC.TL_reactionCount_layer144() : new bqc(), inputSerializedData, i, z);
    }
}
