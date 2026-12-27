// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ HashSet d;

    public /* synthetic */ in(ln lnVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = lnVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        ln lnVar = this.b;
        switch (b) {
            case 0:
                an.h3(new in(lnVar, arrayList, hashSet, (byte) 1));
                break;
            default:
                lnVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    u5d u5dVar = new u5d();
                    u5dVar.document_id = arrayList2;
                    ConnectionsManager.getInstance(lnVar.e).sendRequest(u5dVar, new jn(lnVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
