// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hnb extends TLObject {
    public String about;
    public boolean can_refulfill_subscription;
    public boolean channel;
    public jlb chat;
    public int color;
    public int expires;
    public boolean fake;
    public boolean megagroup;
    public ArrayList<w8d> participants = new ArrayList<>();
    public int participants_count;
    public TLRPC.Photo photo;
    public boolean request_needed;
    public boolean scam;
    public long subscription_form_id;
    public jyc subscription_pricing;
    public String title;
    public boolean verified;

    public static hnb a(InputSerializedData inputSerializedData, int i, boolean z) {
        hnb nnbVar;
        switch (i) {
            case -840897472:
                nnbVar = new nnb();
                break;
            case -26920803:
                nnbVar = new onb();
                break;
            case 806110401:
                nnbVar = new mnb();
                nnbVar.color = 0;
                break;
            case 1516793212:
                nnbVar = new knb();
                break;
            case 1553807106:
                nnbVar = new jnb();
                break;
            case 1634294960:
                nnbVar = new lnb();
                break;
            default:
                nnbVar = null;
                break;
        }
        return (hnb) TLObject.TLdeserialize("ChatInvite", nnbVar, inputSerializedData, i, z);
    }
}
