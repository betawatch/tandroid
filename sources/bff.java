// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class bff implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bff(zpf zpfVar, q3e q3eVar, long j) {
        xgf xgfVar = xgf.b;
        this.c = zpfVar;
        this.d = q3eVar;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                hff hffVar = (hff) obj2;
                k0e k0eVar = (k0e) obj;
                HashMap hashMap = hffVar.j;
                l4f l4fVar = l4f.f;
                if (!hashMap.containsKey(l4fVar)) {
                    cr2 cr2Var = new cr2((byte) 2);
                    tid tidVar = new tid();
                    if (!cr2Var.isEmpty()) {
                        zf8.d();
                        throw null;
                    }
                    tidVar.c = cr2Var;
                    hashMap.put(l4fVar, tidVar);
                }
                tid tidVar2 = (tid) hashMap.get(l4fVar);
                Long valueOf = Long.valueOf(j);
                cr2 cr2Var2 = tidVar2.c;
                Collection collection = (Collection) cr2Var2.get(k0eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        c37.c("New Collection violated the Collection spec");
                        return;
                    } else {
                        tidVar2.d++;
                        cr2Var2.put(k0eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    tidVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (hffVar.c(l4fVar, elapsedRealtime)) {
                    hffVar.i.put(l4fVar, Long.valueOf(elapsedRealtime));
                    zzb.c(1, new znd(hffVar, (byte) 5));
                    return;
                }
                return;
            default:
                zpf zpfVar = (zpf) obj2;
                xgf xgfVar = xgf.O1;
                q3e q3eVar = (q3e) obj;
                HashMap hashMap2 = zpfVar.j;
                if (!hashMap2.containsKey(xgfVar)) {
                    cr2 cr2Var3 = new cr2((byte) 1);
                    ctf ctfVar = new ctf();
                    if (!cr2Var3.isEmpty()) {
                        zf8.d();
                        throw null;
                    }
                    ctfVar.c = cr2Var3;
                    hashMap2.put(xgfVar, ctfVar);
                }
                ctf ctfVar2 = (ctf) hashMap2.get(xgfVar);
                Long valueOf2 = Long.valueOf(j);
                cr2 cr2Var4 = ctfVar2.c;
                Collection collection2 = (Collection) cr2Var4.get(q3eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        c37.c("New Collection violated the Collection spec");
                        return;
                    }
                    cr2Var4.put(q3eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (zpfVar.d(xgfVar, elapsedRealtime2)) {
                    zpfVar.i.put(xgfVar, Long.valueOf(elapsedRealtime2));
                    zzb.c(1, new znd(zpfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ bff(hff hffVar, k0e k0eVar, long j) {
        this.c = hffVar;
        this.d = k0eVar;
        this.b = j;
    }
}
