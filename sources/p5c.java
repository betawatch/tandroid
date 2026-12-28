// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class p5c extends TLObject {
    public long access_hash;
    public long channel_id;
    public long chat_id;
    public int msg_id;
    public p5c peer;
    public long user_id;

    public static p5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject t5cVar;
        switch (i) {
            case -1667893317:
                t5cVar = new t5c();
                break;
            case -1468331492:
                t5cVar = new a6c();
                break;
            case -1121318848:
                t5cVar = new s5c();
                break;
            case -571955892:
                t5cVar = new z5c();
                break;
            case 396093539:
                t5cVar = new w5c();
                break;
            case 398123750:
                t5cVar = new b6c();
                break;
            case 548253432:
                t5cVar = new u5c();
                break;
            case 666680316:
                t5cVar = new r5c();
                break;
            case 900291769:
                t5cVar = new v5c();
                break;
            case 2072935910:
                t5cVar = new c6c();
                break;
            case 2107670217:
                t5cVar = new y5c();
                break;
            case 2134579434:
                t5cVar = new x5c();
                break;
            default:
                t5cVar = null;
                break;
        }
        return (p5c) TLObject.TLdeserialize("InputPeer", t5cVar, inputSerializedData, i, z);
    }
}
