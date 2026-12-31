// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class pnd extends TLObject {
    public ArrayList<TLRPC.Document> animatedEmoji;
    public int count;
    public int flags;
    public int next_rate;
    public int offset_id_offset;
    public int pts;
    public mtc search_flood;
    public ArrayList<fac> messages = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static pnd a(InputSerializedData inputSerializedData, int i, boolean z) {
        pnd pndVar;
        switch (i) {
            case -1938715001:
                wnd wndVar = new wnd();
                wndVar.topics = new ArrayList<>();
                pndVar = wndVar;
                break;
            case -948520370:
                qnd qndVar = new qnd();
                qndVar.topics = new ArrayList<>();
                pndVar = qndVar;
                break;
            case 494135274:
                pndVar = new rnd();
                break;
            case 978610270:
                und undVar = new und();
                undVar.topics = new ArrayList<>();
                pndVar = undVar;
                break;
            case 1595959062:
                pndVar = new tnd();
                break;
            case 1951620897:
                pndVar = new snd();
                break;
            case 1982539325:
                vnd vndVar = new vnd();
                vndVar.topics = new ArrayList<>();
                pndVar = vndVar;
                break;
            default:
                pndVar = null;
                break;
        }
        return (pnd) TLObject.TLdeserialize("messages.Messages", pndVar, inputSerializedData, i, z);
    }
}
