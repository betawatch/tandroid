// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class d1c extends TLObject {
    public h4c ai_style;
    public int date;
    public long effect;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int flags;
    public String message;
    public boolean no_webpage;
    public k9c reply_to;
    public qoc rich_message;
    public zuc suggested_post;

    public static d1c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject j1cVar;
        switch (i) {
            case -1763006997:
                j1cVar = new j1c();
                break;
            case e1c.constructor /* -1666067206 */:
                j1cVar = new e1c();
                break;
            case -1169445179:
                j1cVar = new g1c((byte) 1);
                break;
            case TLRPC.TL_draftMessage_layer165.constructor /* -40996577 */:
                j1cVar = new TLRPC.TL_draftMessage_layer165();
                break;
            case 453805082:
                j1cVar = new g1c((byte) 0);
                break;
            case 583289800:
                j1cVar = new f1c();
                break;
            case 761606687:
                j1cVar = new i1c();
                break;
            case 1070397423:
                j1cVar = new h1c();
                break;
            case 1627271828:
                j1cVar = new k1c();
                break;
            default:
                j1cVar = null;
                break;
        }
        return (d1c) TLObject.TLdeserialize("DraftMessage", j1cVar, inputSerializedData, i, z);
    }
}
