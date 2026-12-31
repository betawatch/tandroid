// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class h4c extends TLObject {
    public long access_hash;
    public long channel_id;
    public long chat_id;
    public int msg_id;
    public h4c peer;
    public long user_id;

    public static h4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject l4cVar;
        switch (i) {
            case -1667893317:
                l4cVar = new l4c();
                break;
            case -1468331492:
                l4cVar = new s4c();
                break;
            case -1121318848:
                l4cVar = new k4c();
                break;
            case -571955892:
                l4cVar = new r4c();
                break;
            case 396093539:
                l4cVar = new o4c();
                break;
            case 398123750:
                l4cVar = new t4c();
                break;
            case 548253432:
                l4cVar = new m4c();
                break;
            case 666680316:
                l4cVar = new j4c();
                break;
            case 900291769:
                l4cVar = new n4c();
                break;
            case 2072935910:
                l4cVar = new u4c();
                break;
            case 2107670217:
                l4cVar = new q4c();
                break;
            case 2134579434:
                l4cVar = new p4c();
                break;
            default:
                l4cVar = null;
                break;
        }
        return (h4c) TLObject.TLdeserialize("InputPeer", l4cVar, inputSerializedData, i, z);
    }
}
