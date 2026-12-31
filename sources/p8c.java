// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class p8c extends TLObject {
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
    public ArrayList<i9c> prices = new ArrayList<>();
    public ArrayList<Long> suggested_tip_amounts = new ArrayList<>();

    public static p8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (p8c) TLObject.TLdeserialize("Invoice", i != 77522308 ? i != 1048946971 ? i != 1572428309 ? null : new s8c() : new r8c() : new q8c(), inputSerializedData, i, z);
    }
}
