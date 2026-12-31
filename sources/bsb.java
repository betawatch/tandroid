// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class bsb extends TLObject {
    public String about;
    public boolean can_refulfill_subscription;
    public boolean channel;
    public iqb chat;
    public int color;
    public int expires;
    public boolean fake;
    public boolean megagroup;
    public ArrayList<s8d> participants = new ArrayList<>();
    public int participants_count;
    public TLRPC.Photo photo;
    public boolean request_needed;
    public boolean scam;
    public long subscription_form_id;
    public gyc subscription_pricing;
    public String title;
    public boolean verified;

    public static bsb a(InputSerializedData inputSerializedData, int i, boolean z) {
        bsb hsbVar;
        switch (i) {
            case -840897472:
                hsbVar = new hsb();
                break;
            case -26920803:
                hsbVar = new isb();
                break;
            case 806110401:
                hsbVar = new gsb();
                hsbVar.color = 0;
                break;
            case 1516793212:
                hsbVar = new esb();
                break;
            case 1553807106:
                hsbVar = new dsb();
                break;
            case 1634294960:
                hsbVar = new fsb();
                break;
            default:
                hsbVar = null;
                break;
        }
        return (bsb) TLObject.TLdeserialize("ChatInvite", hsbVar, inputSerializedData, i, z);
    }
}
