// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getCustomEmojiDocuments;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mm b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ HashSet d;

    public /* synthetic */ jm(mm mmVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = mmVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        mm mmVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new jm(mmVar, arrayList, hashSet, (byte) 1));
                break;
            default:
                mmVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLMethod_messages_getCustomEmojiDocuments tLMethod_messages_getCustomEmojiDocuments = new TLMethod_messages_getCustomEmojiDocuments();
                    tLMethod_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(mmVar.e).sendRequest(tLMethod_messages_getCustomEmojiDocuments, new km(mmVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
