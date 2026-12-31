// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class rsb extends TLObject {
    public long admin_id;
    public long chat_id;
    public ArrayList<ksb> participants = new ArrayList<>();
    public ksb self_participant;
    public int version;

    public static rsb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tsbVar;
        switch (i) {
            case -2023500831:
                tsbVar = new tsb();
                break;
            case -57668565:
                tsbVar = new usb((byte) 0);
                break;
            case 265468810:
                tsbVar = new usb((byte) 1);
                break;
            case ssb.constructor /* 1018991608 */:
                tsbVar = new ssb();
                break;
            case 1061556205:
                tsbVar = new vsb();
                break;
            case TLRPC.TL_chatParticipants_old.constructor /* 2017571861 */:
                tsbVar = new TLRPC.TL_chatParticipants_old();
                break;
            default:
                tsbVar = null;
                break;
        }
        return (rsb) TLObject.TLdeserialize("ChatParticipants", tsbVar, inputSerializedData, i, z);
    }
}
