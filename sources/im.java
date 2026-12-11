// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class im implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ HashSet d;

    public /* synthetic */ im(lm lmVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = lmVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        lm lmVar = this.b;
        switch (b) {
            case 0:
                am.f3(new im(lmVar, arrayList, hashSet, (byte) 1));
                break;
            default:
                lmVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLRPC.TL_messages_getCustomEmojiDocuments tL_messages_getCustomEmojiDocuments = new TLRPC.TL_messages_getCustomEmojiDocuments();
                    tL_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(lmVar.e).sendRequest(tL_messages_getCustomEmojiDocuments, new jm(lmVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
