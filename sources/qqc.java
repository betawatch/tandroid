// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class qqc extends TLObject {
    public boolean bot_canceled;
    public boolean can_refulfill;
    public boolean canceled;
    public String chat_invite_hash;
    public int flags;
    public String id;
    public String invoice_slug;
    public boolean missing_balance;
    public cic peer;
    public f2d photo;
    public rqc pricing;
    public String title;
    public int until_date;

    public static qqc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qqc) TLObject.TLdeserialize("StarsSubscription", i != -797707802 ? i != 779004698 ? i != 1401868056 ? null : new tqc() : new sqc() : new TL_stars.TL_starsSubscription_old(), inputSerializedData, i, z);
    }
}
