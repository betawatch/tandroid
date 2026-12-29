// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class itc extends TLObject {
    public boolean bot_canceled;
    public boolean can_refulfill;
    public boolean canceled;
    public String chat_invite_hash;
    public int flags;
    public String id;
    public String invoice_slug;
    public boolean missing_balance;
    public ukc peer;
    public z4d photo;
    public jtc pricing;
    public String title;
    public int until_date;

    public static itc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (itc) TLObject.TLdeserialize("StarsSubscription", i != -797707802 ? i != 779004698 ? i != 1401868056 ? null : new ltc() : new ktc() : new TL_stars.TL_starsSubscription_old(), inputSerializedData, i, z);
    }
}
