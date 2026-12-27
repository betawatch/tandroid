// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qed extends TLMethod {
    private int flags;
    public int limit;
    public String offset;
    public boolean order_by_date;
    public boolean order_by_revenue;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        dpc dpcVar;
        if (-1261053863 != i) {
            dpcVar = null;
        } else {
            dpcVar = new dpc();
            dpcVar.suggested_bots = new ArrayList<>();
            dpcVar.users = new ArrayList<>();
        }
        return (dpc) TLObject.TLdeserialize("payments.suggestedStarRefBots", dpcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getSuggestedStarRefBots";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(225134839);
        int flag = TLObject.setFlag(this.flags, 1, this.order_by_revenue);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.order_by_date);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
