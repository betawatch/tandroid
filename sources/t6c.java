// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class t6c extends TLObject {
    public int flags;
    public p5c monoforum_peer_id;
    public p5c peer;
    public ArrayList<TLRPC.MessageEntity> quote_entities = new ArrayList<>();
    public int quote_offset;
    public ArrayList<TL_iv.RichText> quote_rich;
    public String quote_text;
    public int reply_to_msg_id;
    public p5c reply_to_peer_id;
    public int story_id;

    public static t6c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject z6cVar;
        switch (i) {
            case -2036351472:
                z6cVar = new z6c();
                break;
            case -1334822736:
                z6cVar = new y6c();
                break;
            case 121554949:
                z6cVar = new w6c();
                break;
            case TLRPC.TL_inputReplyToStory_layer173.constructor /* 363917955 */:
                z6cVar = new TLRPC.TL_inputReplyToStory_layer173();
                break;
            case 583071445:
                z6cVar = new x6c();
                break;
            case 1003796418:
                z6cVar = new a7c();
                break;
            case 1092204894:
                z6cVar = new u6c();
                break;
            case c7c.constructor /* 1484862010 */:
                z6cVar = new c7c();
                break;
            case 1775660101:
                z6cVar = new b7c();
                break;
            case 1975627120:
                z6cVar = new v6c();
                break;
            default:
                z6cVar = null;
                break;
        }
        return (t6c) TLObject.TLdeserialize("InputReplyTo", z6cVar, inputSerializedData, i, z);
    }
}
