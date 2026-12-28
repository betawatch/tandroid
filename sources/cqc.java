// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class cqc extends TLObject {
    public static cqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        cqc cqcVar;
        if (i == -1758614593) {
            cqcVar = new eqc();
        } else if (i == -30197422) {
            cqcVar = new fqc();
        } else if (i != 1998212710) {
            cqcVar = null;
        } else {
            dqc dqcVar = new dqc();
            dqcVar.bid_levels = new ArrayList<>();
            dqcVar.top_bidders = new ArrayList<>();
            dqcVar.rounds = new ArrayList<>();
            cqcVar = dqcVar;
        }
        return (cqc) TLObject.TLdeserialize("StarGiftAuctionState", cqcVar, inputSerializedData, i, z);
    }
}
