// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ajf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ajf(ytf ytfVar, p7e p7eVar, long j) {
        vkf vkfVar = vkf.b;
        this.c = ytfVar;
        this.d = p7eVar;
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
                gjf gjfVar = (gjf) obj2;
                j4e j4eVar = (j4e) obj;
                HashMap hashMap = gjfVar.j;
                k8f k8fVar = k8f.f;
                if (!hashMap.containsKey(k8fVar)) {
                    wr2 wr2Var = new wr2((byte) 2);
                    tmd tmdVar = new tmd();
                    if (!wr2Var.isEmpty()) {
                        fd8.h();
                        throw null;
                    }
                    tmdVar.c = wr2Var;
                    hashMap.put(k8fVar, tmdVar);
                }
                tmd tmdVar2 = (tmd) hashMap.get(k8fVar);
                Long valueOf = Long.valueOf(j);
                wr2 wr2Var2 = tmdVar2.c;
                Collection collection = (Collection) wr2Var2.get(j4eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        f57.a("New Collection violated the Collection spec");
                        return;
                    } else {
                        tmdVar2.d++;
                        wr2Var2.put(j4eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    tmdVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (gjfVar.c(k8fVar, elapsedRealtime)) {
                    gjfVar.i.put(k8fVar, Long.valueOf(elapsedRealtime));
                    c4c.c(1, new j3e(gjfVar, (byte) 3));
                    return;
                }
                return;
            default:
                ytf ytfVar = (ytf) obj2;
                vkf vkfVar = vkf.O1;
                p7e p7eVar = (p7e) obj;
                HashMap hashMap2 = ytfVar.j;
                if (!hashMap2.containsKey(vkfVar)) {
                    wr2 wr2Var3 = new wr2((byte) 1);
                    bxf bxfVar = new bxf();
                    if (!wr2Var3.isEmpty()) {
                        fd8.h();
                        throw null;
                    }
                    bxfVar.c = wr2Var3;
                    hashMap2.put(vkfVar, bxfVar);
                }
                bxf bxfVar2 = (bxf) hashMap2.get(vkfVar);
                Long valueOf2 = Long.valueOf(j);
                wr2 wr2Var4 = bxfVar2.c;
                Collection collection2 = (Collection) wr2Var4.get(p7eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        f57.a("New Collection violated the Collection spec");
                        return;
                    }
                    wr2Var4.put(p7eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (ytfVar.d(vkfVar, elapsedRealtime2)) {
                    ytfVar.i.put(vkfVar, Long.valueOf(elapsedRealtime2));
                    c4c.c(1, new j3e(ytfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ajf(gjf gjfVar, j4e j4eVar, long j) {
        this.c = gjfVar;
        this.d = j4eVar;
        this.b = j;
    }
}
