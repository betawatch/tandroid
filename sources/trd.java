// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class trd extends TLObject {
    public int flags;
    public String next_offset;
    public long subscriptions_missing_balance;
    public String subscriptions_next_offset;
    public xxc balance = zbi.b(0);
    public ArrayList<fyc> subscriptions = new ArrayList<>();
    public ArrayList<kyc> history = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static trd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (trd) TLObject.TLdeserialize("payments.StarsStatus", i != -1141231252 ? i != 1822222573 ? null : new urd() : new vrd(), inputSerializedData, i, z);
    }
}
