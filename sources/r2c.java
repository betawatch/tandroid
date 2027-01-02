// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class r2c extends TLObject {
    public long access_hash;
    public long channel_id;
    public long chat_id;
    public int msg_id;
    public r2c peer;
    public long user_id;

    public static r2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject v2cVar;
        switch (i) {
            case -1667893317:
                v2cVar = new v2c();
                break;
            case -1468331492:
                v2cVar = new c3c();
                break;
            case -1121318848:
                v2cVar = new u2c();
                break;
            case -571955892:
                v2cVar = new b3c();
                break;
            case 396093539:
                v2cVar = new y2c();
                break;
            case 398123750:
                v2cVar = new d3c();
                break;
            case 548253432:
                v2cVar = new w2c();
                break;
            case 666680316:
                v2cVar = new t2c();
                break;
            case 900291769:
                v2cVar = new x2c();
                break;
            case 2072935910:
                v2cVar = new e3c();
                break;
            case 2107670217:
                v2cVar = new a3c();
                break;
            case 2134579434:
                v2cVar = new z2c();
                break;
            default:
                v2cVar = null;
                break;
        }
        return (r2c) TLObject.TLdeserialize("InputPeer", v2cVar, inputSerializedData, i, z);
    }
}
