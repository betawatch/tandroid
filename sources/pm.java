// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ HashSet d;

    public /* synthetic */ pm(sm smVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = smVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        sm smVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new pm(smVar, arrayList, hashSet, (byte) 1));
                break;
            default:
                smVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLRPC.TL_messages_getCustomEmojiDocuments tL_messages_getCustomEmojiDocuments = new TLRPC.TL_messages_getCustomEmojiDocuments();
                    tL_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(smVar.e).sendRequest(tL_messages_getCustomEmojiDocuments, new qm(smVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
