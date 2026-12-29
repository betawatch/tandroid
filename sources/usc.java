// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class usc extends TLObject {
    public static usc a(InputSerializedData inputSerializedData, int i, boolean z) {
        usc uscVar;
        if (i == -1758614593) {
            uscVar = new wsc();
        } else if (i == -30197422) {
            uscVar = new xsc();
        } else if (i != 1998212710) {
            uscVar = null;
        } else {
            vsc vscVar = new vsc();
            vscVar.bid_levels = new ArrayList<>();
            vscVar.top_bidders = new ArrayList<>();
            vscVar.rounds = new ArrayList<>();
            uscVar = vscVar;
        }
        return (usc) TLObject.TLdeserialize("StarGiftAuctionState", uscVar, inputSerializedData, i, z);
    }
}
