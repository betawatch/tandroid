// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class cnc extends TLObject {
    public static cnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1955338397:
                tLObject = new knc();
                break;
            case -1198497870:
                tLObject = new jnc();
                break;
            case -463335103:
                tLObject = new onc();
                break;
            case -320241333:
                tLObject = new inc();
                break;
            case -156895185:
                tLObject = new lnc();
                break;
            case -135735141:
                tLObject = new gnc();
                break;
            case -125240806:
                tLObject = new nnc();
                break;
            case -123988:
                tLObject = new hnc();
                break;
            case 558242653:
                tLObject = new enc();
                break;
            case 1103656293:
                mnc mncVar = new mnc();
                mncVar.chats = new ArrayList<>();
                tLObject = mncVar;
                break;
            case 1698855810:
                tLObject = new dnc();
                break;
            case 1796427406:
                fnc fncVar = new fnc();
                fncVar.chats = new ArrayList<>();
                tLObject = fncVar;
                break;
            default:
                tLObject = null;
                break;
        }
        return (cnc) TLObject.TLdeserialize("PrivacyRule", tLObject, inputSerializedData, i, z);
    }
}
