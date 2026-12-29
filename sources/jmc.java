// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class jmc extends TLObject {
    public boolean can_view_stats;
    public int flags;
    public boolean has_unread_votes;
    public boolean min;
    public String solution;
    public TLRPC.MessageMedia solution_media;
    public int total_voters;
    public ArrayList<hmc> results = new ArrayList<>();
    public ArrayList<ukc> recent_voters = new ArrayList<>();
    public ArrayList<TLRPC.MessageEntity> solution_entities = new ArrayList<>();

    public static jmc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject kmcVar;
        switch (i) {
            case kmc.constructor /* -1166298786 */:
                kmcVar = new kmc();
                break;
            case TLRPC.TL_pollResults_layer131.constructor /* -1159937629 */:
                kmcVar = new TLRPC.TL_pollResults_layer131();
                break;
            case TLRPC.TL_pollResults_layer111.constructor /* -932174686 */:
                kmcVar = new TLRPC.TL_pollResults_layer111();
                break;
            case TLRPC.TL_pollResults_layer158.constructor /* -591909213 */:
                kmcVar = new TLRPC.TL_pollResults_layer158();
                break;
            case 1465219162:
                kmcVar = new lmc();
                break;
            case 2061444128:
                kmcVar = new mmc();
                break;
            default:
                kmcVar = null;
                break;
        }
        return (jmc) TLObject.TLdeserialize("PollResults", kmcVar, inputSerializedData, i, z);
    }
}
