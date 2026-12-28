// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ggd extends TLObject {
    public int flags;
    public String next_offset;
    public long subscriptions_missing_balance;
    public String subscriptions_next_offset;
    public TL_stars.StarsAmount balance = TL_stars.StarsAmount.ofStars(0);
    public ArrayList<qqc> subscriptions = new ArrayList<>();
    public ArrayList<TL_stars.StarsTransaction> history = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();

    public static ggd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ggd) TLObject.TLdeserialize("payments.StarsStatus", i != -1141231252 ? i != 1822222573 ? null : new hgd() : new TL_stars.TL_payments_starsStatus_layer194(), inputSerializedData, i, z);
    }
}
