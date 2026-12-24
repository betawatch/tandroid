// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getCustomEmojiDocuments;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ HashSet d;

    public /* synthetic */ kn(nn nnVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = nnVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        nn nnVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new kn(nnVar, arrayList, hashSet, (byte) 1));
                break;
            default:
                nnVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLMethod_messages_getCustomEmojiDocuments tLMethod_messages_getCustomEmojiDocuments = new TLMethod_messages_getCustomEmojiDocuments();
                    tLMethod_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(nnVar.e).sendRequest(tLMethod_messages_getCustomEmojiDocuments, new ln(nnVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
