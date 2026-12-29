// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class sic extends TLObject {
    public static sic TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject xicVar;
        switch (i) {
            case -2134272152:
                xicVar = new xic();
                break;
            case -1777752804:
                xicVar = new zic();
                break;
            case -1629621880:
                xicVar = new uic();
                break;
            case -1614803355:
                xicVar = new djc();
                break;
            case -1253451181:
                xicVar = new tic((byte) 6);
                break;
            case -1040652646:
                xicVar = new tic((byte) 4);
                break;
            case TLRPC.TL_inputMessagesFilterPhotoVideoDocuments.constructor /* -648121413 */:
                xicVar = new TLRPC.TL_inputMessagesFilterPhotoVideoDocuments();
                break;
            case -530392189:
                xicVar = new tic((byte) 1);
                break;
            case -419271411:
                xicVar = new tic((byte) 3);
                break;
            case -97793782:
                xicVar = new ajc();
                break;
            case -3644025:
                xicVar = new vic();
                break;
            case 464520273:
                xicVar = new tic((byte) 5);
                break;
            case 928101534:
                xicVar = new wic();
                break;
            case 975236280:
                xicVar = new tic((byte) 0);
                break;
            case 1358283666:
                xicVar = new tic((byte) 7);
                break;
            case 1458172132:
                xicVar = new yic();
                break;
            case 1474492012:
                xicVar = new tic((byte) 2);
                break;
            case 2054952868:
                xicVar = new bjc();
                break;
            case 2129714567:
                xicVar = new cjc();
                break;
            default:
                xicVar = null;
                break;
        }
        return (sic) TLObject.TLdeserialize("MessagesFilter", xicVar, inputSerializedData, i, z);
    }
}
