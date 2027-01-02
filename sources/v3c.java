// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class v3c extends TLObject {
    public int flags;
    public r2c monoforum_peer_id;
    public ArrayList<wcc> quote_entities = new ArrayList<>();
    public int quote_offset;
    public ArrayList<qrc> quote_rich;
    public String quote_text;
    public int reply_to_msg_id;
    public r2c reply_to_peer_id;

    public static v3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject b4cVar;
        switch (i) {
            case -2036351472:
                b4cVar = new b4c();
                break;
            case -1334822736:
                b4cVar = new a4c();
                break;
            case 121554949:
                b4cVar = new y3c();
                break;
            case 363917955:
                b4cVar = new f4c();
                break;
            case 583071445:
                b4cVar = new z3c();
                break;
            case 1003796418:
                b4cVar = new c4c();
                break;
            case 1092204894:
                b4cVar = new w3c();
                break;
            case 1484862010:
                b4cVar = new e4c();
                break;
            case 1775660101:
                b4cVar = new d4c();
                break;
            case 1975627120:
                b4cVar = new x3c();
                break;
            default:
                b4cVar = null;
                break;
        }
        return (v3c) TLObject.TLdeserialize("InputReplyTo", b4cVar, inputSerializedData, i, z);
    }
}
