// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class kld extends TLObject {
    public int cache_time;
    public int flags;
    public boolean gallery;
    public String next_offset;
    public long query_id;
    public hzb switch_pm;
    public izb switch_webview;
    public ArrayList<pmb> results = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static kld a(InputSerializedData inputSerializedData, int i, boolean z) {
        kld mldVar;
        if (i == -1803769784) {
            mldVar = new mld();
        } else if (i != -858565059) {
            mldVar = i != -534646026 ? null : new lld();
        } else {
            mldVar = new nld();
            mldVar.users = new ArrayList<>();
        }
        return (kld) TLObject.TLdeserialize("messages.BotResults", mldVar, inputSerializedData, i, z);
    }
}
