// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class dwb extends TLObject {
    public String about;
    public boolean can_refulfill_subscription;
    public boolean channel;
    public tub chat;
    public int color;
    public int expires;
    public boolean fake;
    public boolean megagroup;
    public ArrayList<qzc> participants = new ArrayList<>();
    public int participants_count;
    public TLRPC.Photo photo;
    public boolean request_needed;
    public boolean scam;
    public long subscription_form_id;
    public rqc subscription_pricing;
    public String title;
    public boolean verified;

    public static dwb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject iwbVar;
        switch (i) {
            case -840897472:
                iwbVar = new iwb();
                break;
            case -26920803:
                iwbVar = new jwb();
                break;
            case TLRPC.TL_chatInvite_layer165.constructor /* 806110401 */:
                iwbVar = new TLRPC.TL_chatInvite_layer165();
                break;
            case 1516793212:
                iwbVar = new gwb();
                break;
            case fwb.constructor /* 1553807106 */:
                iwbVar = new fwb();
                break;
            case 1634294960:
                iwbVar = new hwb();
                break;
            default:
                iwbVar = null;
                break;
        }
        return (dwb) TLObject.TLdeserialize("ChatInvite", iwbVar, inputSerializedData, i, z);
    }
}
