// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class agc extends TLObject {
    public static agc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject fgcVar;
        switch (i) {
            case -2134272152:
                fgcVar = new fgc();
                break;
            case -1777752804:
                fgcVar = new hgc();
                break;
            case -1629621880:
                fgcVar = new cgc();
                break;
            case -1614803355:
                fgcVar = new lgc();
                break;
            case -1253451181:
                fgcVar = new bgc((byte) 6);
                break;
            case -1040652646:
                fgcVar = new bgc((byte) 4);
                break;
            case TLRPC.TL_inputMessagesFilterPhotoVideoDocuments.constructor /* -648121413 */:
                fgcVar = new TLRPC.TL_inputMessagesFilterPhotoVideoDocuments();
                break;
            case -530392189:
                fgcVar = new bgc((byte) 1);
                break;
            case -419271411:
                fgcVar = new bgc((byte) 3);
                break;
            case -97793782:
                fgcVar = new igc();
                break;
            case -3644025:
                fgcVar = new dgc();
                break;
            case 464520273:
                fgcVar = new bgc((byte) 5);
                break;
            case 928101534:
                fgcVar = new egc();
                break;
            case 975236280:
                fgcVar = new bgc((byte) 0);
                break;
            case 1358283666:
                fgcVar = new bgc((byte) 7);
                break;
            case 1458172132:
                fgcVar = new ggc();
                break;
            case 1474492012:
                fgcVar = new bgc((byte) 2);
                break;
            case 2054952868:
                fgcVar = new jgc();
                break;
            case 2129714567:
                fgcVar = new kgc();
                break;
            default:
                fgcVar = null;
                break;
        }
        return (agc) TLObject.TLdeserialize("MessagesFilter", fgcVar, inputSerializedData, i, z);
    }
}
