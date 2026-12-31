// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class qic extends TLObject {
    public static qic TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vicVar;
        switch (i) {
            case -2134272152:
                vicVar = new vic();
                break;
            case -1777752804:
                vicVar = new xic();
                break;
            case -1629621880:
                vicVar = new sic();
                break;
            case -1614803355:
                vicVar = new bjc();
                break;
            case -1253451181:
                vicVar = new ric((byte) 6);
                break;
            case -1040652646:
                vicVar = new ric((byte) 4);
                break;
            case TLRPC.TL_inputMessagesFilterPhotoVideoDocuments.constructor /* -648121413 */:
                vicVar = new TLRPC.TL_inputMessagesFilterPhotoVideoDocuments();
                break;
            case -530392189:
                vicVar = new ric((byte) 1);
                break;
            case -419271411:
                vicVar = new ric((byte) 3);
                break;
            case -97793782:
                vicVar = new yic();
                break;
            case -3644025:
                vicVar = new tic();
                break;
            case 464520273:
                vicVar = new ric((byte) 5);
                break;
            case 928101534:
                vicVar = new uic();
                break;
            case 975236280:
                vicVar = new ric((byte) 0);
                break;
            case 1358283666:
                vicVar = new ric((byte) 7);
                break;
            case 1458172132:
                vicVar = new wic();
                break;
            case 1474492012:
                vicVar = new ric((byte) 2);
                break;
            case 2054952868:
                vicVar = new zic();
                break;
            case 2129714567:
                vicVar = new ajc();
                break;
            default:
                vicVar = null;
                break;
        }
        return (qic) TLObject.TLdeserialize("MessagesFilter", vicVar, inputSerializedData, i, z);
    }
}
