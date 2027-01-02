// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class k8d extends TLObject {
    public long chat_id;
    public int date;
    public int flags;
    public cec fwd_from;
    public int id;
    public boolean media_unread;
    public boolean mentioned;
    public String message;
    public boolean out;
    public int pts;
    public int pts_count;
    public agc reply_to;
    public int seq;
    public boolean silent;
    public int ttl_period;
    public e2d update;
    public long via_bot_id;
    public ArrayList<e2d> updates = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();
    public ArrayList<jlb> chats = new ArrayList<>();
    public ArrayList<wcc> entities = new ArrayList<>();

    public static k8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject o8dVar;
        switch (i) {
            case -1877614335:
                o8dVar = new o8d();
                break;
            case -484987010:
                o8dVar = new r8d();
                break;
            case 826001400:
                o8dVar = new n8d();
                break;
            case 1299050149:
                o8dVar = new m8d();
                break;
            case 1918567619:
                o8dVar = new q8d();
                break;
            case 1957577280:
                o8dVar = new p8d();
                break;
            case 2027216577:
                o8dVar = new l8d();
                break;
            default:
                o8dVar = null;
                break;
        }
        return (k8d) TLObject.TLdeserialize("Updates", o8dVar, inputSerializedData, i, z);
    }
}
