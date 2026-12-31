// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class gkd extends TLObject {
    public String currency;
    public long monthly_amount;
    public String status_text;
    public ArrayList<fec> status_entities = new ArrayList<>();
    public ArrayList<String> video_sections = new ArrayList<>();
    public ArrayList<TLRPC.Document> videos = new ArrayList<>();
    public ArrayList<rpc> period_options = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static gkd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        gkd gkdVar = (gkd) TLObject.TLdeserialize("help.PremiumPromo", i != -1974518743 ? i != -533328101 ? i != 1395946908 ? null : new hkd() : new TLRPC.TL_help_premiumPromo_layer140() : new TLRPC.TL_help_premiumPromo_layer144(), inputSerializedData, i, z);
        if (gkdVar != null && gkdVar.currency != null) {
            spc spcVar = new spc();
            spcVar.months = 1;
            spcVar.currency = gkdVar.currency;
            spcVar.amount = gkdVar.monthly_amount;
            spcVar.store_product = "telegram_premium";
            gkdVar.period_options.add(spcVar);
        }
        return gkdVar;
    }
}
