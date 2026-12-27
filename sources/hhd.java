// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hhd extends TLMethod {
    public int flags;
    public TLRPC.InputPeer peer;
    public ArrayList<Integer> slots;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ppc) TLObject.TLdeserialize("premium.myBoosts", -1696454430 != i ? null : new ppc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "premium.applyBoost";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1803396934);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeInt(outputSerializedData, this.slots);
        }
        this.peer.serializeToStream(outputSerializedData);
    }
}
