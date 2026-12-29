// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ntc extends TLObject {
    public ukc peer;

    public static ntc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vtcVar;
        switch (i) {
            case -1779253276:
                vtcVar = new vtc();
                break;
            case -1269320843:
                vtcVar = new rtc();
                break;
            case -670195363:
                vtcVar = new otc();
                break;
            case -382740222:
                vtcVar = new stc();
                break;
            case -110658899:
                vtcVar = new ptc();
                break;
            case 621656824:
                vtcVar = new utc();
                break;
            case 1617438738:
                vtcVar = new qtc();
                break;
            case 2069236235:
                vtcVar = new ttc();
                break;
            default:
                vtcVar = null;
                break;
        }
        return (ntc) TLObject.TLdeserialize("StarsTransactionPeer", vtcVar, inputSerializedData, i, z);
    }
}
