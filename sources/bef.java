// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class bef implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bef(zof zofVar, q2e q2eVar, long j) {
        xff xffVar = xff.b;
        this.c = zofVar;
        this.d = q2eVar;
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
                hef hefVar = (hef) obj2;
                kzd kzdVar = (kzd) obj;
                HashMap hashMap = hefVar.j;
                n3f n3fVar = n3f.f;
                if (!hashMap.containsKey(n3fVar)) {
                    oq2 oq2Var = new oq2((byte) 2);
                    uhd uhdVar = new uhd();
                    if (!oq2Var.isEmpty()) {
                        ze8.d();
                        throw null;
                    }
                    uhdVar.c = oq2Var;
                    hashMap.put(n3fVar, uhdVar);
                }
                uhd uhdVar2 = (uhd) hashMap.get(n3fVar);
                Long valueOf = Long.valueOf(j);
                oq2 oq2Var2 = uhdVar2.c;
                Collection collection = (Collection) oq2Var2.get(kzdVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        i27.c("New Collection violated the Collection spec");
                        return;
                    } else {
                        uhdVar2.d++;
                        oq2Var2.put(kzdVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    uhdVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (hefVar.c(n3fVar, elapsedRealtime)) {
                    hefVar.i.put(n3fVar, Long.valueOf(elapsedRealtime));
                    nsb.c(1, new zmd(hefVar, (byte) 5));
                    return;
                }
                return;
            default:
                zof zofVar = (zof) obj2;
                xff xffVar = xff.O1;
                q2e q2eVar = (q2e) obj;
                HashMap hashMap2 = zofVar.j;
                if (!hashMap2.containsKey(xffVar)) {
                    oq2 oq2Var3 = new oq2((byte) 1);
                    csf csfVar = new csf();
                    if (!oq2Var3.isEmpty()) {
                        ze8.d();
                        throw null;
                    }
                    csfVar.c = oq2Var3;
                    hashMap2.put(xffVar, csfVar);
                }
                csf csfVar2 = (csf) hashMap2.get(xffVar);
                Long valueOf2 = Long.valueOf(j);
                oq2 oq2Var4 = csfVar2.c;
                Collection collection2 = (Collection) oq2Var4.get(q2eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        i27.c("New Collection violated the Collection spec");
                        return;
                    }
                    oq2Var4.put(q2eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (zofVar.d(xffVar, elapsedRealtime2)) {
                    zofVar.i.put(xffVar, Long.valueOf(elapsedRealtime2));
                    nsb.c(1, new zmd(zofVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ bef(hef hefVar, kzd kzdVar, long j) {
        this.c = hefVar;
        this.d = kzdVar;
        this.b = j;
    }
}
