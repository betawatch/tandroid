// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ kn(ln lnVar, ArrayList arrayList, TLObject tLObject, byte b) {
        this.a = b;
        this.b = lnVar;
        this.c = arrayList;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        ArrayList arrayList = this.c;
        ln lnVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                an.h3(new kn(lnVar, arrayList, tLObject, b2));
                break;
            default:
                int i = lnVar.e;
                HashSet hashSet = new HashSet(arrayList);
                if (tLObject instanceof Vector) {
                    ArrayList arrayList2 = ((Vector) tLObject).objects;
                    ms7.b0(i).a.b(new hn(lnVar, arrayList2, b2));
                    lnVar.d(arrayList2);
                    byte b3 = 0;
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        if (arrayList2.get(i2) instanceof TLRPC.Document) {
                            hashSet.remove(Long.valueOf(((TLRPC.Document) arrayList2.get(i2)).id));
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        ArrayList<Long> arrayList3 = new ArrayList<>(hashSet);
                        m4d m4dVar = new m4d();
                        m4dVar.document_id = arrayList3;
                        ConnectionsManager.getInstance(i).sendRequest(m4dVar, new jn(lnVar, arrayList3, b3));
                        break;
                    }
                }
                break;
        }
    }
}
