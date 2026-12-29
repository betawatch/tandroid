// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class lcc extends TLObject {
    public String currency;
    public boolean email_requested;
    public boolean email_to_provider;
    public int flags;
    public boolean flexible;
    public long max_tip_amount;
    public boolean name_requested;
    public boolean phone_requested;
    public boolean phone_to_provider;
    public boolean recurring;
    public boolean shipping_address_requested;
    public int subscription_period;
    public String terms_url;
    public boolean test;
    public ArrayList<ddc> prices = new ArrayList<>();
    public ArrayList<Long> suggested_tip_amounts = new ArrayList<>();

    public static lcc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (lcc) TLObject.TLdeserialize("Invoice", i != 77522308 ? i != 1048946971 ? i != 1572428309 ? null : new ncc() : new TLRPC.TL_invoice_layer163() : new mcc(), inputSerializedData, i, z);
    }
}
