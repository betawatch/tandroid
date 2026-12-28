// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class kad extends TLObject {
    public int cache_time;
    public int flags;
    public boolean gallery;
    public String next_offset;
    public long query_id;
    public n1c switch_pm;
    public o1c switch_webview;
    public ArrayList<frb> results = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();

    public static kad TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (kad) TLObject.TLdeserialize("messages.BotResults", i != -1803769784 ? i != -858565059 ? i != -534646026 ? null : new lad() : new TLRPC.TL_messages_botResults_layer71() : new mad(), inputSerializedData, i, z);
    }
}
