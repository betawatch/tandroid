// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class old extends TLObject {
    public int cache_time;
    public int flags;
    public boolean gallery;
    public String next_offset;
    public long query_id;
    public zwb switch_pm;
    public axb switch_webview;
    public ArrayList<ghb> results = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

    public static old a(InputSerializedData inputSerializedData, int i, boolean z) {
        old qldVar;
        if (i == -1803769784) {
            qldVar = new qld();
        } else if (i != -858565059) {
            qldVar = i != -534646026 ? null : new pld();
        } else {
            qldVar = new rld();
            qldVar.users = new ArrayList<>();
        }
        return (old) TLObject.TLdeserialize("messages.BotResults", qldVar, inputSerializedData, i, z);
    }
}
