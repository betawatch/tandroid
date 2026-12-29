// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class k9c extends TLObject {
    public int flags;
    public g8c monoforum_peer_id;
    public g8c peer;
    public ArrayList<TLRPC.MessageEntity> quote_entities = new ArrayList<>();
    public int quote_offset;
    public ArrayList<TL_iv.RichText> quote_rich;
    public String quote_text;
    public int reply_to_msg_id;
    public g8c reply_to_peer_id;
    public int story_id;

    public static k9c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject q9cVar;
        switch (i) {
            case -2036351472:
                q9cVar = new q9c();
                break;
            case -1334822736:
                q9cVar = new p9c();
                break;
            case 121554949:
                q9cVar = new n9c();
                break;
            case TLRPC.TL_inputReplyToStory_layer173.constructor /* 363917955 */:
                q9cVar = new TLRPC.TL_inputReplyToStory_layer173();
                break;
            case 583071445:
                q9cVar = new o9c();
                break;
            case 1003796418:
                q9cVar = new r9c();
                break;
            case 1092204894:
                q9cVar = new l9c();
                break;
            case t9c.constructor /* 1484862010 */:
                q9cVar = new t9c();
                break;
            case 1775660101:
                q9cVar = new s9c();
                break;
            case 1975627120:
                q9cVar = new m9c();
                break;
            default:
                q9cVar = null;
                break;
        }
        return (k9c) TLObject.TLdeserialize("InputReplyTo", q9cVar, inputSerializedData, i, z);
    }
}
