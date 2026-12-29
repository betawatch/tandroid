// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class olc extends TLObject {
    public long access_hash;
    public long admin_id;
    public boolean conference_supported;
    public ArrayList<dmc> connections = new ArrayList<>();
    public d0c custom_parameters;
    public int date;
    public byte[] g_a_hash;
    public byte[] g_a_or_b;
    public byte[] g_b;
    public long id;
    public long key_fingerprint;
    public boolean need_debug;
    public boolean need_rating;
    public boolean p2p_allowed;
    public long participant_id;
    public ulc protocol;
    public plc reason;
    public int receive_date;
    public boolean video;

    public static olc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject cmcVar;
        switch (i) {
            case -1770029977:
                cmcVar = new cmc();
                break;
            case -987599081:
                cmcVar = new bmc();
                break;
            case 347139340:
                cmcVar = new amc();
                break;
            case 810769141:
                cmcVar = new wlc();
                break;
            case 912311057:
                cmcVar = new xlc();
                break;
            case 1355435489:
                cmcVar = new ylc();
                break;
            case 1399245077:
                cmcVar = new zlc();
                break;
            default:
                cmcVar = null;
                break;
        }
        return (olc) TLObject.TLdeserialize("PhoneCall", cmcVar, inputSerializedData, i, z);
    }
}
