// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class fyc extends TLObject {
    public boolean bot_canceled;
    public boolean can_refulfill;
    public boolean canceled;
    public String chat_invite_hash;
    public int flags;
    public String id;
    public String invoice_slug;
    public boolean missing_balance;
    public bnc peer;
    public ocd photo;
    public gyc pricing;
    public String title;
    public int until_date;

    public static fyc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (fyc) TLObject.TLdeserialize("StarsSubscription", i != -797707802 ? i != 779004698 ? i != 1401868056 ? null : new iyc() : new hyc() : new TL_stars.TL_starsSubscription_old(), inputSerializedData, i, z);
    }
}
