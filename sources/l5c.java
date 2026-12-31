// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class l5c extends TLObject {
    public int flags;
    public h4c monoforum_peer_id;
    public h4c peer;
    public ArrayList<fec> quote_entities = new ArrayList<>();
    public int quote_offset;
    public ArrayList<urc> quote_rich;
    public String quote_text;
    public int reply_to_msg_id;
    public h4c reply_to_peer_id;
    public int story_id;

    public static l5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject r5cVar;
        switch (i) {
            case -2036351472:
                r5cVar = new r5c();
                break;
            case -1334822736:
                r5cVar = new q5c();
                break;
            case 121554949:
                r5cVar = new o5c();
                break;
            case 363917955:
                r5cVar = new v5c();
                break;
            case 583071445:
                r5cVar = new p5c();
                break;
            case 1003796418:
                r5cVar = new s5c();
                break;
            case 1092204894:
                r5cVar = new m5c();
                break;
            case 1484862010:
                r5cVar = new u5c();
                break;
            case 1775660101:
                r5cVar = new t5c();
                break;
            case 1975627120:
                r5cVar = new n5c();
                break;
            default:
                r5cVar = null;
                break;
        }
        return (l5c) TLObject.TLdeserialize("InputReplyTo", r5cVar, inputSerializedData, i, z);
    }
}
