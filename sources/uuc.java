// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class uuc extends TLObject {
    public static uuc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject evcVar;
        switch (i) {
            case -1997373508:
                evcVar = new evc();
                break;
            case TLRPC.TL_sendMessageUploadDocumentAction_old.constructor /* -1884362354 */:
                evcVar = new TLRPC.TL_sendMessageUploadDocumentAction_old();
                break;
            case TLRPC.TL_sendMessageUploadVideoAction_old.constructor /* -1845219337 */:
                evcVar = new TLRPC.TL_sendMessageUploadVideoAction_old();
                break;
            case TLRPC.TL_sendMessageUploadPhotoAction_old.constructor /* -1727382502 */:
                evcVar = new TLRPC.TL_sendMessageUploadPhotoAction_old();
                break;
            case -1584933265:
                evcVar = new fvc();
                break;
            case lvc.constructor /* -1441998364 */:
                evcVar = new lvc();
                break;
            case -1336228175:
                evcVar = new xuc();
                break;
            case -1234857938:
                evcVar = new zuc();
                break;
            case TLRPC.TL_sendMessageUploadRoundAction_layer66.constructor /* -1150187996 */:
                evcVar = new TLRPC.TL_sendMessageUploadRoundAction_layer66();
                break;
            case mvc.constructor /* -774682074 */:
                evcVar = new mvc();
                break;
            case -718310409:
                evcVar = new dvc();
                break;
            case -651419003:
                evcVar = new pvc();
                break;
            case -606432698:
                evcVar = new cvc();
                break;
            case -580219064:
                evcVar = new avc();
                break;
            case TLRPC.TL_sendMessageUploadAudioAction_old.constructor /* -424899985 */:
                evcVar = new TLRPC.TL_sendMessageUploadAudioAction_old();
                break;
            case ovc.constructor /* -378127636 */:
                evcVar = new ovc();
                break;
            case kvc.constructor /* -212740181 */:
                evcVar = new kvc();
                break;
            case -67566928:
                evcVar = new hvc();
                break;
            case -44119819:
                evcVar = new vuc();
                break;
            case 381645902:
                evcVar = new jvc();
                break;
            case 393186209:
                evcVar = new bvc();
                break;
            case nvc.constructor /* 608050278 */:
                evcVar = new nvc();
                break;
            case 630664139:
                evcVar = new yuc();
                break;
            case 909162586:
                evcVar = new ivc();
                break;
            case 1381386387:
                evcVar = new gvc();
                break;
            case 1653390447:
                evcVar = new wuc();
                break;
            default:
                evcVar = null;
                break;
        }
        return (uuc) TLObject.TLdeserialize("SendMessageAction", evcVar, inputSerializedData, i, z);
    }
}
