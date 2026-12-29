// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class edd extends TLObject {
    public int cache_time;
    public int flags;
    public boolean gallery;
    public String next_offset;
    public long query_id;
    public e4c switch_pm;
    public f4c switch_webview;
    public ArrayList<ntb> results = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    public static edd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (edd) TLObject.TLdeserialize("messages.BotResults", i != -1803769784 ? i != -858565059 ? i != -534646026 ? null : new fdd() : new TLRPC.TL_messages_botResults_layer71() : new gdd(), inputSerializedData, i, z);
    }
}
