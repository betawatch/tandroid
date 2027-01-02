// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class bxc extends TLObject {
    public static bxc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i == -1758614593) {
            tLObject = new dxc();
        } else if (i == -30197422) {
            tLObject = new exc();
        } else if (i != 1998212710) {
            tLObject = null;
        } else {
            cxc cxcVar = new cxc();
            cxcVar.bid_levels = new ArrayList<>();
            cxcVar.top_bidders = new ArrayList<>();
            cxcVar.rounds = new ArrayList<>();
            tLObject = cxcVar;
        }
        return (bxc) TLObject.TLdeserialize("StarGiftAuctionState", tLObject, inputSerializedData, i, z);
    }
}
