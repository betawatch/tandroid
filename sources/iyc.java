// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class iyc extends TLObject {
    public boolean bot_canceled;
    public boolean can_refulfill;
    public boolean canceled;
    public String chat_invite_hash;
    public int flags;
    public String id;
    public String invoice_slug;
    public boolean missing_balance;
    public ylc peer;
    public scd photo;
    public jyc pricing;
    public String title;
    public int until_date;

    public static iyc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (iyc) TLObject.TLdeserialize("StarsSubscription", i != 779004698 ? i != 1401868056 ? null : new lyc() : new kyc(), inputSerializedData, i, z);
    }
}
