// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class fvd extends TLObject {
    public double apr;
    public long available;
    public long daily_profit;
    public boolean deposits_closed;
    public long earned_total;
    public int flags;
    public boolean halted;
    public long monthly_profit;
    public long pending_ton;
    public int round_closes_at;
    public long staked;

    public static fvd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (fvd) TLObject.TLdeserialize("wallet.StakingInfo", i != -653652662 ? i != 2012441587 ? null : new hvd() : new gvd(), inputSerializedData, i, z);
    }
}
