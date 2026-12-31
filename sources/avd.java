// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class avd extends TLObject {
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

    public static avd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (avd) TLObject.TLdeserialize("wallet.StakingInfo", i != -653652662 ? i != 2012441587 ? null : new cvd() : new bvd(), inputSerializedData, i, z);
    }
}
