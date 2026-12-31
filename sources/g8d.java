// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class g8d extends TLObject {
    public long chat_id;
    public int date;
    public int flags;
    public long from_id;
    public jfc fwd_from;
    public int id;
    public boolean media_unread;
    public boolean mentioned;
    public String message;
    public boolean out;
    public int pts;
    public int pts_count;
    public ihc reply_to;
    public int seq;
    public int seq_start;
    public boolean silent;
    public int ttl_period;
    public a2d update;
    public long user_id;
    public long via_bot_id;
    public ArrayList<a2d> updates = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<fec> entities = new ArrayList<>();

    public static g8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject k8dVar;
        switch (i) {
            case -1877614335:
                k8dVar = new k8d();
                break;
            case -484987010:
                k8dVar = new n8d();
                break;
            case 826001400:
                k8dVar = new j8d();
                break;
            case 1299050149:
                k8dVar = new i8d();
                break;
            case 1918567619:
                k8dVar = new m8d();
                break;
            case 1957577280:
                k8dVar = new l8d();
                break;
            case 2027216577:
                k8dVar = new h8d();
                break;
            default:
                k8dVar = null;
                break;
        }
        return (g8d) TLObject.TLdeserialize("Updates", k8dVar, inputSerializedData, i, z);
    }
}
