// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class oud extends TLObject {
    public String address;
    public long balance;
    public wud bg_nft_item;
    public int flags;
    public long monthly_profit;
    public long staked_balance;
    public ArrayList<pud> stickers = new ArrayList<>();

    public static oud a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (oud) TLObject.TLdeserialize("wallet.Card", i != -1898953807 ? i != 545746145 ? null : new qud() : new rud(), inputSerializedData, i, z);
    }
}
