// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class lqc extends TLObject {
    public static lqc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vqcVar;
        switch (i) {
            case -1997373508:
                vqcVar = new vqc();
                break;
            case TLRPC.TL_sendMessageUploadDocumentAction_old.constructor /* -1884362354 */:
                vqcVar = new TLRPC.TL_sendMessageUploadDocumentAction_old();
                break;
            case TLRPC.TL_sendMessageUploadVideoAction_old.constructor /* -1845219337 */:
                vqcVar = new TLRPC.TL_sendMessageUploadVideoAction_old();
                break;
            case TLRPC.TL_sendMessageUploadPhotoAction_old.constructor /* -1727382502 */:
                vqcVar = new TLRPC.TL_sendMessageUploadPhotoAction_old();
                break;
            case -1584933265:
                vqcVar = new wqc();
                break;
            case crc.constructor /* -1441998364 */:
                vqcVar = new crc();
                break;
            case -1336228175:
                vqcVar = new oqc();
                break;
            case -1234857938:
                vqcVar = new qqc();
                break;
            case TLRPC.TL_sendMessageUploadRoundAction_layer66.constructor /* -1150187996 */:
                vqcVar = new TLRPC.TL_sendMessageUploadRoundAction_layer66();
                break;
            case drc.constructor /* -774682074 */:
                vqcVar = new drc();
                break;
            case -718310409:
                vqcVar = new uqc();
                break;
            case -651419003:
                vqcVar = new grc();
                break;
            case -606432698:
                vqcVar = new tqc();
                break;
            case -580219064:
                vqcVar = new rqc();
                break;
            case TLRPC.TL_sendMessageUploadAudioAction_old.constructor /* -424899985 */:
                vqcVar = new TLRPC.TL_sendMessageUploadAudioAction_old();
                break;
            case frc.constructor /* -378127636 */:
                vqcVar = new frc();
                break;
            case brc.constructor /* -212740181 */:
                vqcVar = new brc();
                break;
            case -67566928:
                vqcVar = new yqc();
                break;
            case -44119819:
                vqcVar = new mqc();
                break;
            case 381645902:
                vqcVar = new arc();
                break;
            case 393186209:
                vqcVar = new sqc();
                break;
            case erc.constructor /* 608050278 */:
                vqcVar = new erc();
                break;
            case 630664139:
                vqcVar = new pqc();
                break;
            case 909162586:
                vqcVar = new zqc();
                break;
            case 1381386387:
                vqcVar = new xqc();
                break;
            case 1653390447:
                vqcVar = new nqc();
                break;
            default:
                vqcVar = null;
                break;
        }
        return (lqc) TLObject.TLdeserialize("SendMessageAction", vqcVar, inputSerializedData, i, z);
    }
}
