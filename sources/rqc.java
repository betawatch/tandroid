// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class rqc extends TLObject {
    public boolean force_reply;
    public String placeholder;
    public boolean selective;
    public boolean single_use;

    public static rqc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject xqcVar;
        switch (i) {
            case -2049074735:
                xqcVar = new xqc();
                break;
            case -2035021048:
                xqcVar = new uqc();
                break;
            case -1606526075:
                xqcVar = new wqc();
                break;
            case sqc.constructor /* -1297000592 */:
                xqcVar = new sqc();
                break;
            case -200242528:
                xqcVar = new vqc();
                break;
            case 889353612:
                xqcVar = new yqc();
                break;
            case 1218642516:
                xqcVar = new tqc();
                break;
            case TLRPC.TL_replyInlineMarkup_layer228_old.constructor /* 1492647094 */:
                xqcVar = new TLRPC.TL_replyInlineMarkup_layer228_old();
                break;
            default:
                xqcVar = null;
                break;
        }
        return (rqc) TLObject.TLdeserialize("ReplyMarkup", xqcVar, inputSerializedData, i, z);
    }
}
