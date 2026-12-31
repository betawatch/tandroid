// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class c1d extends TLObject {
    public long access_hash;
    public boolean creator;
    public TLRPC.Document document;
    public String emoticon;
    public boolean for_chat;
    public long id;
    public int installs_count;
    public boolean isDefault;
    public ArrayList<d1d> settings = new ArrayList<>();
    public String slug;
    public String title;

    public static c1d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject g1dVar;
        switch (i) {
            case -1609668650:
                g1dVar = new g1d();
                break;
            case -402474788:
                g1dVar = new k1d();
                break;
            case -136770336:
                g1dVar = new i1d();
                break;
            case 42930452:
                g1dVar = new j1d();
                break;
            case 1211967244:
                g1dVar = new h1d();
                break;
            default:
                g1dVar = null;
                break;
        }
        return (c1d) TLObject.TLdeserialize("Theme", g1dVar, inputSerializedData, i, z);
    }
}
