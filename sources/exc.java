// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class exc extends TLObject {
    public static exc a(InputSerializedData inputSerializedData, int i, boolean z) {
        exc excVar;
        if (i == -1758614593) {
            excVar = new gxc();
        } else if (i == -30197422) {
            excVar = new hxc();
        } else if (i != 1998212710) {
            excVar = null;
        } else {
            fxc fxcVar = new fxc();
            fxcVar.bid_levels = new ArrayList<>();
            fxcVar.top_bidders = new ArrayList<>();
            fxcVar.rounds = new ArrayList<>();
            excVar = fxcVar;
        }
        return (exc) TLObject.TLdeserialize("StarGiftAuctionState", excVar, inputSerializedData, i, z);
    }
}
