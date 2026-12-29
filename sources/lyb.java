// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class lyb extends TLObject {
    public String about;
    public boolean can_refulfill_subscription;
    public boolean channel;
    public bxb chat;
    public int color;
    public int expires;
    public boolean fake;
    public boolean megagroup;
    public ArrayList<k2d> participants = new ArrayList<>();
    public int participants_count;
    public TLRPC.Photo photo;
    public boolean request_needed;
    public boolean scam;
    public long subscription_form_id;
    public jtc subscription_pricing;
    public String title;
    public boolean verified;

    public static lyb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject qybVar;
        switch (i) {
            case -840897472:
                qybVar = new qyb();
                break;
            case -26920803:
                qybVar = new ryb();
                break;
            case TLRPC.TL_chatInvite_layer165.constructor /* 806110401 */:
                qybVar = new TLRPC.TL_chatInvite_layer165();
                break;
            case 1516793212:
                qybVar = new oyb();
                break;
            case nyb.constructor /* 1553807106 */:
                qybVar = new nyb();
                break;
            case 1634294960:
                qybVar = new pyb();
                break;
            default:
                qybVar = null;
                break;
        }
        return (lyb) TLObject.TLdeserialize("ChatInvite", qybVar, inputSerializedData, i, z);
    }
}
