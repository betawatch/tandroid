// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class und extends TLObject {
    public ArrayList<dsb> animatedEmoji;
    public int count;
    public int flags;
    public int next_rate;
    public int offset_id_offset;
    public int pts;
    public etc search_flood;
    public ArrayList<a9c> messages = new ArrayList<>();
    public ArrayList<jlb> chats = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

    public static und a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1938715001:
                bod bodVar = new bod();
                bodVar.topics = new ArrayList<>();
                tLObject = bodVar;
                break;
            case -948520370:
                vnd vndVar = new vnd();
                vndVar.topics = new ArrayList<>();
                tLObject = vndVar;
                break;
            case 494135274:
                tLObject = new wnd();
                break;
            case 978610270:
                znd zndVar = new znd();
                zndVar.topics = new ArrayList<>();
                tLObject = zndVar;
                break;
            case 1595959062:
                tLObject = new ynd();
                break;
            case 1951620897:
                tLObject = new xnd();
                break;
            case 1982539325:
                aod aodVar = new aod();
                aodVar.topics = new ArrayList<>();
                tLObject = aodVar;
                break;
            default:
                tLObject = null;
                break;
        }
        return (und) TLObject.TLdeserialize("messages.Messages", tLObject, inputSerializedData, i, z);
    }
}
