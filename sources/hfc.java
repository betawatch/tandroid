// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class hfc extends TLObject {
    public int channel_post;
    public int date;
    public int flags;
    public cic from_id;
    public String from_name;
    public boolean imported;
    public String post_author;
    public String psa_type;
    public int saved_date;
    public cic saved_from_id;
    public int saved_from_msg_id;
    public String saved_from_name;
    public cic saved_from_peer;
    public boolean saved_out;

    public static hfc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_messageFwdHeader_layer68;
        switch (i) {
            case TLRPC.TL_messageFwdHeader_layer68.constructor /* -947462709 */:
                tL_messageFwdHeader_layer68 = new TLRPC.TL_messageFwdHeader_layer68();
                break;
            case TLRPC.TL_messageFwdHeader_layer112.constructor /* -332168592 */:
                tL_messageFwdHeader_layer68 = new TLRPC.TL_messageFwdHeader_layer112();
                break;
            case TLRPC.TL_messageFwdHeader_layer72.constructor /* -85986132 */:
                tL_messageFwdHeader_layer68 = new TLRPC.TL_messageFwdHeader_layer72();
                break;
            case TLRPC.TL_messageFwdHeader_layer118.constructor /* 893020267 */:
                tL_messageFwdHeader_layer68 = new TLRPC.TL_messageFwdHeader_layer118();
                break;
            case ifc.constructor /* 1313731771 */:
                tL_messageFwdHeader_layer68 = new ifc();
                break;
            case TLRPC.TL_messageFwdHeader_layer96.constructor /* 1436466797 */:
                tL_messageFwdHeader_layer68 = new TLRPC.TL_messageFwdHeader_layer96();
                break;
            case 1601666510:
                tL_messageFwdHeader_layer68 = new jfc();
                break;
            default:
                tL_messageFwdHeader_layer68 = null;
                break;
        }
        return (hfc) TLObject.TLdeserialize("MessageFwdHeader", tL_messageFwdHeader_layer68, inputSerializedData, i, z);
    }
}
