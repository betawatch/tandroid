// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class kkd extends TLObject {
    public String currency;
    public long monthly_amount;
    public String status_text;
    public ArrayList<wcc> status_entities = new ArrayList<>();
    public ArrayList<String> video_sections = new ArrayList<>();
    public ArrayList<dsb> videos = new ArrayList<>();
    public ArrayList<apc> period_options = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

    public static kkd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        kkd kkdVar = (kkd) TLObject.TLdeserialize("help.PremiumPromo", i != -1974518743 ? i != 1395946908 ? null : new lkd() : new TLRPC.TL_help_premiumPromo_layer144(), inputSerializedData, i, z);
        if (kkdVar != null && kkdVar.currency != null) {
            bpc bpcVar = new bpc();
            bpcVar.months = 1;
            bpcVar.currency = kkdVar.currency;
            bpcVar.amount = kkdVar.monthly_amount;
            bpcVar.store_product = "telegram_premium";
            kkdVar.period_options.add(bpcVar);
        }
        return kkdVar;
    }
}
