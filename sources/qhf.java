// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qhf implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qhf(nsf nsfVar, e6e e6eVar, long j) {
        ljf ljfVar = ljf.b;
        this.c = nsfVar;
        this.d = e6eVar;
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
                whf whfVar = (whf) obj2;
                y2e y2eVar = (y2e) obj;
                HashMap hashMap = whfVar.j;
                a7f a7fVar = a7f.f;
                if (!hashMap.containsKey(a7fVar)) {
                    lr2 lr2Var = new lr2((byte) 2);
                    hld hldVar = new hld();
                    if (!lr2Var.isEmpty()) {
                        mc8.i();
                        throw null;
                    }
                    hldVar.c = lr2Var;
                    hashMap.put(a7fVar, hldVar);
                }
                hld hldVar2 = (hld) hashMap.get(a7fVar);
                Long valueOf = Long.valueOf(j);
                lr2 lr2Var2 = hldVar2.c;
                Collection collection = (Collection) lr2Var2.get(y2eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        w47.b("New Collection violated the Collection spec");
                        return;
                    } else {
                        hldVar2.d++;
                        lr2Var2.put(y2eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    hldVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (whfVar.c(a7fVar, elapsedRealtime)) {
                    whfVar.i.put(a7fVar, Long.valueOf(elapsedRealtime));
                    kwb.c(1, new y1e(whfVar, (byte) 4));
                    return;
                }
                return;
            default:
                nsf nsfVar = (nsf) obj2;
                ljf ljfVar = ljf.O1;
                e6e e6eVar = (e6e) obj;
                HashMap hashMap2 = nsfVar.j;
                if (!hashMap2.containsKey(ljfVar)) {
                    lr2 lr2Var3 = new lr2((byte) 1);
                    rvf rvfVar = new rvf();
                    if (!lr2Var3.isEmpty()) {
                        mc8.i();
                        throw null;
                    }
                    rvfVar.c = lr2Var3;
                    hashMap2.put(ljfVar, rvfVar);
                }
                rvf rvfVar2 = (rvf) hashMap2.get(ljfVar);
                Long valueOf2 = Long.valueOf(j);
                lr2 lr2Var4 = rvfVar2.c;
                Collection collection2 = (Collection) lr2Var4.get(e6eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        w47.b("New Collection violated the Collection spec");
                        return;
                    }
                    lr2Var4.put(e6eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (nsfVar.d(ljfVar, elapsedRealtime2)) {
                    nsfVar.i.put(ljfVar, Long.valueOf(elapsedRealtime2));
                    kwb.c(1, new y1e(nsfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ qhf(whf whfVar, y2e y2eVar, long j) {
        this.c = whfVar;
        this.d = y2eVar;
        this.b = j;
    }
}
