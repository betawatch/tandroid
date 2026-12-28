// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class lwb extends TLObject {
    public long admin_id;
    public long chat_id;
    public ArrayList<TLRPC.ChatParticipant> participants = new ArrayList<>();
    public TLRPC.ChatParticipant self_participant;
    public int version;

    public static lwb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject nwbVar;
        switch (i) {
            case nwb.constructor /* -2023500831 */:
                nwbVar = new nwb();
                break;
            case -57668565:
                nwbVar = new owb();
                break;
            case TLRPC.TL_chatParticipantsForbidden_old.constructor /* 265468810 */:
                nwbVar = new TLRPC.TL_chatParticipantsForbidden_old();
                break;
            case mwb.constructor /* 1018991608 */:
                nwbVar = new mwb();
                break;
            case 1061556205:
                nwbVar = new pwb();
                break;
            case TLRPC.TL_chatParticipants_old.constructor /* 2017571861 */:
                nwbVar = new TLRPC.TL_chatParticipants_old();
                break;
            default:
                nwbVar = null;
                break;
        }
        return (lwb) TLObject.TLdeserialize("ChatParticipants", nwbVar, inputSerializedData, i, z);
    }
}
