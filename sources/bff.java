// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                    br2 br2Var = new br2((byte) 2);
                    tid tidVar = new tid();
                    if (!br2Var.isEmpty()) {
                        yf8.d();
                        throw null;
                    }
                    tidVar.c = br2Var;
                    hashMap.put(l4fVar, tidVar);
                }
                tid tidVar2 = (tid) hashMap.get(l4fVar);
                Long valueOf = Long.valueOf(j);
                br2 br2Var2 = tidVar2.c;
                Collection collection = (Collection) br2Var2.get(k0eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        a37.c("New Collection violated the Collection spec");
                        return;
                    } else {
                        tidVar2.d++;
                        br2Var2.put(k0eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    tidVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (hffVar.c(l4fVar, elapsedRealtime)) {
                    hffVar.i.put(l4fVar, Long.valueOf(elapsedRealtime));
                    ttb.c(1, new znd(hffVar, (byte) 5));
                    return;
                }
                return;
            default:
                zpf zpfVar = (zpf) obj2;
                xgf xgfVar = xgf.O1;
                q3e q3eVar = (q3e) obj;
                HashMap hashMap2 = zpfVar.j;
                if (!hashMap2.containsKey(xgfVar)) {
                    br2 br2Var3 = new br2((byte) 1);
                    ctf ctfVar = new ctf();
                    if (!br2Var3.isEmpty()) {
                        yf8.d();
                        throw null;
                    }
                    ctfVar.c = br2Var3;
                    hashMap2.put(xgfVar, ctfVar);
                }
                ctf ctfVar2 = (ctf) hashMap2.get(xgfVar);
                Long valueOf2 = Long.valueOf(j);
                br2 br2Var4 = ctfVar2.c;
                Collection collection2 = (Collection) br2Var4.get(q3eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        a37.c("New Collection violated the Collection spec");
                        return;
                    }
                    br2Var4.put(q3eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (zpfVar.d(xgfVar, elapsedRealtime2)) {
                    zpfVar.i.put(xgfVar, Long.valueOf(elapsedRealtime2));
                    ttb.c(1, new znd(zpfVar));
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
