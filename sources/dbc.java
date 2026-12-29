// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class dbc extends TLObject {
    public static dbc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject ibcVar;
        switch (i) {
            case -1502273946:
                ibcVar = new ibc();
                break;
            case -572715178:
                ibcVar = new mbc();
                break;
            case -106780981:
                ibcVar = new lbc();
                break;
            case -75955309:
                ibcVar = new gbc();
                break;
            case 369444042:
                ibcVar = new hbc();
                break;
            case 494149367:
                ibcVar = new jbc();
                break;
            case 1069645911:
                ibcVar = new ebc();
                break;
            case 1634697192:
                ibcVar = new fbc();
                break;
            case 1964968186:
                ibcVar = new kbc();
                break;
            default:
                ibcVar = null;
                break;
        }
        return (dbc) TLObject.TLdeserialize("InputStorePaymentPurpose", ibcVar, inputSerializedData, i, z);
    }
}
