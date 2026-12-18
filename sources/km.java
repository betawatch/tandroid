// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ HashSet d;

    public /* synthetic */ km(nm nmVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = nmVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        nm nmVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new km(nmVar, arrayList, hashSet, (byte) 1));
                break;
            default:
                nmVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLRPC.TL_messages_getCustomEmojiDocuments tL_messages_getCustomEmojiDocuments = new TLRPC.TL_messages_getCustomEmojiDocuments();
                    tL_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(nmVar.e).sendRequest(tL_messages_getCustomEmojiDocuments, new lm(nmVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
