// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class tnc extends TLObject {
    public static tnc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject docVar;
        switch (i) {
            case -1997373508:
                docVar = new doc();
                break;
            case TLRPC.TL_sendMessageUploadDocumentAction_old.constructor /* -1884362354 */:
                docVar = new TLRPC.TL_sendMessageUploadDocumentAction_old();
                break;
            case TLRPC.TL_sendMessageUploadVideoAction_old.constructor /* -1845219337 */:
                docVar = new TLRPC.TL_sendMessageUploadVideoAction_old();
                break;
            case TLRPC.TL_sendMessageUploadPhotoAction_old.constructor /* -1727382502 */:
                docVar = new TLRPC.TL_sendMessageUploadPhotoAction_old();
                break;
            case -1584933265:
                docVar = new eoc();
                break;
            case koc.constructor /* -1441998364 */:
                docVar = new koc();
                break;
            case -1336228175:
                docVar = new wnc();
                break;
            case -1234857938:
                docVar = new ync();
                break;
            case TLRPC.TL_sendMessageUploadRoundAction_layer66.constructor /* -1150187996 */:
                docVar = new TLRPC.TL_sendMessageUploadRoundAction_layer66();
                break;
            case loc.constructor /* -774682074 */:
                docVar = new loc();
                break;
            case -718310409:
                docVar = new coc();
                break;
            case -651419003:
                docVar = new ooc();
                break;
            case -606432698:
                docVar = new boc();
                break;
            case -580219064:
                docVar = new znc();
                break;
            case TLRPC.TL_sendMessageUploadAudioAction_old.constructor /* -424899985 */:
                docVar = new TLRPC.TL_sendMessageUploadAudioAction_old();
                break;
            case noc.constructor /* -378127636 */:
                docVar = new noc();
                break;
            case joc.constructor /* -212740181 */:
                docVar = new joc();
                break;
            case -67566928:
                docVar = new goc();
                break;
            case -44119819:
                docVar = new unc();
                break;
            case 381645902:
                docVar = new ioc();
                break;
            case 393186209:
                docVar = new aoc();
                break;
            case moc.constructor /* 608050278 */:
                docVar = new moc();
                break;
            case 630664139:
                docVar = new xnc();
                break;
            case 909162586:
                docVar = new hoc();
                break;
            case 1381386387:
                docVar = new foc();
                break;
            case 1653390447:
                docVar = new vnc();
                break;
            default:
                docVar = null;
                break;
        }
        return (tnc) TLObject.TLdeserialize("SendMessageAction", docVar, inputSerializedData, i, z);
    }
}
