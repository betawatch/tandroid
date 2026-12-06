// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ HashSet d;

    public /* synthetic */ cm(fm fmVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = fmVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        fm fmVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new cm(fmVar, arrayList, hashSet, (byte) 1));
                break;
            default:
                fmVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLRPC.TL_messages_getCustomEmojiDocuments tL_messages_getCustomEmojiDocuments = new TLRPC.TL_messages_getCustomEmojiDocuments();
                    tL_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(fmVar.e).sendRequest(tL_messages_getCustomEmojiDocuments, new dm(fmVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
