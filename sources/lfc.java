// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class lfc extends TLObject {
    public boolean big;
    public int date;
    public boolean dateIsSeen;
    public int flags;
    public boolean my;
    public ylc peer_id;
    public zpc reaction;
    public boolean unread;

    public static lfc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject mfcVar;
        switch (i) {
            case -1938180548:
                mfcVar = new mfc();
                break;
            case -1826077446:
                mfcVar = new nfc((byte) 2);
                break;
            case -1319698788:
                mfcVar = new nfc((byte) 1);
                break;
            case 1370914559:
                mfcVar = new nfc((byte) 0);
                break;
            default:
                mfcVar = null;
                break;
        }
        return (lfc) TLObject.TLdeserialize("MessagePeerReaction", mfcVar, inputSerializedData, i, z);
    }
}
