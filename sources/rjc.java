// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class rjc extends TLObject {
    public boolean can_view_stats;
    public int flags;
    public boolean has_unread_votes;
    public boolean min;
    public String solution;
    public TLRPC.MessageMedia solution_media;
    public int total_voters;
    public ArrayList<pjc> results = new ArrayList<>();
    public ArrayList<cic> recent_voters = new ArrayList<>();
    public ArrayList<TLRPC.MessageEntity> solution_entities = new ArrayList<>();

    public static rjc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject sjcVar;
        switch (i) {
            case sjc.constructor /* -1166298786 */:
                sjcVar = new sjc();
                break;
            case TLRPC.TL_pollResults_layer131.constructor /* -1159937629 */:
                sjcVar = new TLRPC.TL_pollResults_layer131();
                break;
            case TLRPC.TL_pollResults_layer111.constructor /* -932174686 */:
                sjcVar = new TLRPC.TL_pollResults_layer111();
                break;
            case TLRPC.TL_pollResults_layer158.constructor /* -591909213 */:
                sjcVar = new TLRPC.TL_pollResults_layer158();
                break;
            case 1465219162:
                sjcVar = new tjc();
                break;
            case 2061444128:
                sjcVar = new ujc();
                break;
            default:
                sjcVar = null;
                break;
        }
        return (rjc) TLObject.TLdeserialize("PollResults", sjcVar, inputSerializedData, i, z);
    }
}
