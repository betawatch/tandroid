// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class sbc extends TLObject {
    public long access_hash;
    public long user_id;

    public static sbc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject ubcVar;
        switch (i) {
            case -1182234929:
                ubcVar = new ubc();
                break;
            case -668391402:
                ubcVar = new ybc();
                break;
            case -233744186:
                ubcVar = new tbc();
                break;
            case -138301121:
                ubcVar = new xbc();
                break;
            case 497305826:
                ubcVar = new vbc();
                break;
            case 756118935:
                ubcVar = new wbc();
                break;
            default:
                ubcVar = null;
                break;
        }
        return (sbc) TLObject.TLdeserialize("InputUser", ubcVar, inputSerializedData, i, z);
    }
}
