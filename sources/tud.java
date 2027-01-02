// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class tud extends TLObject {
    public String address;
    public long balance;
    public bvd bg_nft_item;
    public int flags;
    public long monthly_profit;
    public long staked_balance;
    public ArrayList<uud> stickers = new ArrayList<>();

    public static tud a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (tud) TLObject.TLdeserialize("wallet.Card", i != -1898953807 ? i != 545746145 ? null : new vud() : new wud(), inputSerializedData, i, z);
    }
}
