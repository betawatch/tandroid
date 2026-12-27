// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class doc extends TLObject {
    public long bot_id;
    public String credentials_title;
    public String currency;
    public int date;
    public String description;
    public TLRPC.TL_paymentRequestedInfo info;
    public TLRPC.TL_invoice invoice;
    public TLRPC.WebDocument photo;
    public long provider_id;
    public u8c shipping;
    public long tip_amount;
    public String title;
    public long total_amount;
    public String transaction_id;
    public ArrayList<TLRPC.User> users = new ArrayList<>();
}
