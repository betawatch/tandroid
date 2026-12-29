// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class g8c extends TLObject {
    public long access_hash;
    public long channel_id;
    public long chat_id;
    public int msg_id;
    public g8c peer;
    public long user_id;

    public static g8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject k8cVar;
        switch (i) {
            case -1667893317:
                k8cVar = new k8c();
                break;
            case -1468331492:
                k8cVar = new r8c();
                break;
            case -1121318848:
                k8cVar = new j8c();
                break;
            case -571955892:
                k8cVar = new q8c();
                break;
            case 396093539:
                k8cVar = new n8c();
                break;
            case 398123750:
                k8cVar = new s8c();
                break;
            case 548253432:
                k8cVar = new l8c();
                break;
            case 666680316:
                k8cVar = new i8c();
                break;
            case 900291769:
                k8cVar = new m8c();
                break;
            case 2072935910:
                k8cVar = new t8c();
                break;
            case 2107670217:
                k8cVar = new p8c();
                break;
            case 2134579434:
                k8cVar = new o8c();
                break;
            default:
                k8cVar = null;
                break;
        }
        return (g8c) TLObject.TLdeserialize("InputPeer", k8cVar, inputSerializedData, i, z);
    }
}
