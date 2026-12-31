// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class svb extends TLObject {
    public kzb ai_style;
    public int date;
    public long effect;
    public ArrayList<fec> entities = new ArrayList<>();
    public int flags;
    public String message;
    public boolean no_webpage;
    public l5c reply_to;
    public trc rich_message;
    public b1d suggested_post;

    public static svb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject yvbVar;
        switch (i) {
            case -1763006997:
                yvbVar = new yvb();
                break;
            case tvb.constructor /* -1666067206 */:
                yvbVar = new tvb();
                break;
            case -1169445179:
                yvbVar = new vvb((byte) 1);
                break;
            case TLRPC.TL_draftMessage_layer165.constructor /* -40996577 */:
                yvbVar = new TLRPC.TL_draftMessage_layer165();
                break;
            case 453805082:
                yvbVar = new vvb((byte) 0);
                break;
            case 583289800:
                yvbVar = new uvb();
                break;
            case 761606687:
                yvbVar = new xvb();
                break;
            case 1070397423:
                yvbVar = new wvb();
                break;
            case 1627271828:
                yvbVar = new zvb();
                break;
            default:
                yvbVar = null;
                break;
        }
        return (svb) TLObject.TLdeserialize("DraftMessage", yvbVar, inputSerializedData, i, z);
    }
}
