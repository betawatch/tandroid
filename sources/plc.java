// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class plc extends TLObject {
    public String slug;

    public static plc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tlcVar;
        switch (i) {
            case -2048646399:
                tlcVar = new tlc();
                break;
            case -1615072777:
                tlcVar = new slc();
                break;
            case -527056480:
                tlcVar = new rlc((byte) 0);
                break;
            case -84416311:
                tlcVar = new qlc();
                break;
            case 1471006352:
                tlcVar = new rlc((byte) 1);
                break;
            default:
                tlcVar = null;
                break;
        }
        return (plc) TLObject.TLdeserialize("PhoneCallDiscardReason", tlcVar, inputSerializedData, i, z);
    }
}
