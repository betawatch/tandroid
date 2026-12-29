// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class tyb extends TLObject {
    public long admin_id;
    public long chat_id;
    public ArrayList<TLRPC.ChatParticipant> participants = new ArrayList<>();
    public TLRPC.ChatParticipant self_participant;
    public int version;

    public static tyb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vybVar;
        switch (i) {
            case vyb.constructor /* -2023500831 */:
                vybVar = new vyb();
                break;
            case -57668565:
                vybVar = new wyb();
                break;
            case TLRPC.TL_chatParticipantsForbidden_old.constructor /* 265468810 */:
                vybVar = new TLRPC.TL_chatParticipantsForbidden_old();
                break;
            case uyb.constructor /* 1018991608 */:
                vybVar = new uyb();
                break;
            case 1061556205:
                vybVar = new xyb();
                break;
            case TLRPC.TL_chatParticipants_old.constructor /* 2017571861 */:
                vybVar = new TLRPC.TL_chatParticipants_old();
                break;
            default:
                vybVar = null;
                break;
        }
        return (tyb) TLObject.TLdeserialize("ChatParticipants", vybVar, inputSerializedData, i, z);
    }
}
