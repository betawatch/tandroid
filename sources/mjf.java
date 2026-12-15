// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mjf implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mjf(kuf kufVar, b8e b8eVar, long j) {
        hlf hlfVar = hlf.b;
        this.c = kufVar;
        this.d = b8eVar;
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
                sjf sjfVar = (sjf) obj2;
                v4e v4eVar = (v4e) obj;
                HashMap hashMap = sjfVar.j;
                w8f w8fVar = w8f.f;
                if (!hashMap.containsKey(w8fVar)) {
                    wr2 wr2Var = new wr2((byte) 2);
                    end endVar = new end();
                    if (!wr2Var.isEmpty()) {
                        jd8.h();
                        throw null;
                    }
                    endVar.c = wr2Var;
                    hashMap.put(w8fVar, endVar);
                }
                end endVar2 = (end) hashMap.get(w8fVar);
                Long valueOf = Long.valueOf(j);
                wr2 wr2Var2 = endVar2.c;
                Collection collection = (Collection) wr2Var2.get(v4eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        j57.a("New Collection violated the Collection spec");
                        return;
                    } else {
                        endVar2.d++;
                        wr2Var2.put(v4eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    endVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (sjfVar.c(w8fVar, elapsedRealtime)) {
                    sjfVar.i.put(w8fVar, Long.valueOf(elapsedRealtime));
                    l4c.c(1, new v3e(sjfVar, (byte) 4));
                    return;
                }
                return;
            default:
                kuf kufVar = (kuf) obj2;
                hlf hlfVar = hlf.O1;
                b8e b8eVar = (b8e) obj;
                HashMap hashMap2 = kufVar.j;
                if (!hashMap2.containsKey(hlfVar)) {
                    wr2 wr2Var3 = new wr2((byte) 1);
                    nxf nxfVar = new nxf();
                    if (!wr2Var3.isEmpty()) {
                        jd8.h();
                        throw null;
                    }
                    nxfVar.c = wr2Var3;
                    hashMap2.put(hlfVar, nxfVar);
                }
                nxf nxfVar2 = (nxf) hashMap2.get(hlfVar);
                Long valueOf2 = Long.valueOf(j);
                wr2 wr2Var4 = nxfVar2.c;
                Collection collection2 = (Collection) wr2Var4.get(b8eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        j57.a("New Collection violated the Collection spec");
                        return;
                    }
                    wr2Var4.put(b8eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (kufVar.d(hlfVar, elapsedRealtime2)) {
                    kufVar.i.put(hlfVar, Long.valueOf(elapsedRealtime2));
                    l4c.c(1, new v3e(kufVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ mjf(sjf sjfVar, v4e v4eVar, long j) {
        this.c = sjfVar;
        this.d = v4eVar;
        this.b = j;
    }
}
