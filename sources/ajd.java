// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ajd extends TLObject {
    public int flags;
    public String next_offset;
    public long subscriptions_missing_balance;
    public String subscriptions_next_offset;
    public TL_stars.StarsAmount balance = TL_stars.StarsAmount.ofStars(0);
    public ArrayList<itc> subscriptions = new ArrayList<>();
    public ArrayList<TL_stars.StarsTransaction> history = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    public static ajd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ajd) TLObject.TLdeserialize("payments.StarsStatus", i != -1141231252 ? i != 1822222573 ? null : new bjd() : new TL_stars.TL_payments_starsStatus_layer194(), inputSerializedData, i, z);
    }
}
